# LYN Mart Android

Ứng dụng Android gốc dùng SQLiteOpenHelper, AppDbHelper v9 và tài nguyên drawable. Schema thử nghiệm gồm customers, products, promos, orders và order_items.

## Kiểm tra kỹ thuật

Chạy `python tests/check_database.py -v` với Python 3.12. Android Studio cần SDK cục bộ. Lệnh build dự kiến là `./gradlew test assembleDebug`. Không chạy seed trên dữ liệu thật.

Build bị chặn khi wrapper tải Gradle. Kiểm tra Android SDK, tương thích Gradle và plugin, tài khoản mẫu, bảo toàn dữ liệu nâng cấp và mật khẩu trước phát hành.

[Hồ sơ nghiệm thu](docs/ACCEPTANCE_REPORT.md) · [Chuyển đổi](docs/MIGRATION_REPORT.md)
