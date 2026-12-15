"""Compare the Android v9 schema with the standalone SQL on disposable databases."""
from pathlib import Path
import re
import sqlite3
import unittest

ROOT = Path(__file__).resolve().parents[1]
HELPER = ROOT / "app/src/main/java/com/example/supermarket/data/AppDbHelper.java"


class SchemaTest(unittest.TestCase):
    def setUp(self):
        self.android = sqlite3.connect(":memory:")
        self.seed = sqlite3.connect(":memory:")
        self.addCleanup(self.android.close)
        self.addCleanup(self.seed.close)
        source = HELPER.read_text(encoding="utf-8")
        for statement in re.findall(r'db\.execSQL\("(CREATE TABLE [^"]+)"\)', source):
            self.android.execute(statement)
        self.seed.executescript((ROOT / "database/lynmart_seed.sql").read_text(encoding="utf-8"))

    def test_columns_and_defaults(self):
        for table in ("customers", "products", "promos", "orders", "order_items"):
            with self.subTest(table=table):
                query = f"PRAGMA table_info({table})"
                expected = self.android.execute(query).fetchall()
                self.assertTrue(expected)
                self.assertEqual(expected, self.seed.execute(query).fetchall())

    def test_promo_rules_match_android(self):
        source = HELPER.read_text(encoding="utf-8")
        rules = re.findall(r'insertPromo\(db, "([^"]+)", "[^"]+", (\d+), (\d+), (\d+)\);', source)
        expected = sorted((code, int(percent), int(amount), int(active))
                          for code, percent, amount, active in rules)
        self.assertTrue(expected)
        actual = self.seed.execute(
            "SELECT code, discount_percent, min_order_amount, active FROM promos ORDER BY code"
        ).fetchall()
        self.assertEqual(expected, actual)

    def test_product_stock(self):
        count, minimum = self.seed.execute("SELECT count(*), min(stock) FROM products").fetchone()
        self.assertGreater(count, 0)
        self.assertGreaterEqual(minimum, 0)

    def test_duplicate_phone_rejected(self):
        with self.assertRaisesRegex(sqlite3.IntegrityError, "customers.phone"):
            self.seed.execute("""
                INSERT INTO customers(full_name, phone, password)
                SELECT full_name, phone, password FROM customers LIMIT 1
            """)


if __name__ == "__main__":
    unittest.main()
