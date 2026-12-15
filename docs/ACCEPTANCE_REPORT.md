# Nghiệm thu kỹ thuật · LYN Mart Android

**REJECTED — chưa đủ điều kiện phát hành.** Không có release SHA hoặc phê duyệt chuyển production.

**LYN Mart Android · 15/12/2026 · qa/cloudflare-readiness**

[Nguồn master](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/commit/7ae291b7a2d0297da777fa581fc7e03dd989daf4) `7ae291b7a2d0297da777fa581fc7e03dd989daf4`
[Mã được kiểm tra](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/commit/34c909d7ddb162b7e0adfbf01f0235703108e646) `34c909d7ddb162b7e0adfbf01f0235703108e646`

Chưa xác minh CI cho bản này.

## Hiện trạng và thay đổi

Ứng dụng Android gốc dùng SQLiteOpenHelper, AppDbHelper v9 và tài nguyên drawable. Schema thử nghiệm gồm customers, products, promos, orders và order_items.

Kết thúc INSERT khuyến mãi cuối bằng dấu chấm phẩy. Bổ sung 4 ca hồi quy, sửa ghi chú DB_VERSION và ignore tệp cấu hình cục bộ. local.properties đã được theo dõi từ trước, ignore không xóa khỏi lịch sử.

[Danh sách diff theo tệp](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/compare/7ae291b7a2d0297da777fa581fc7e03dd989daf4...34c909d7ddb162b7e0adfbf01f0235703108e646)

- `tests/check_database.py`
- `database/lynmart_seed.sql`
- `database/README_SQL_SYNC.txt`
- `.gitignore`

## Kiểm tra và dữ liệu

5 nhóm kiểm tra có mã, 4 PASS, 0 FAIL, 1 BLOCKED. Tỷ lệ đạt trong nhóm đã chạy 100.0%. Tỷ lệ thực thi nhóm 80.0%. Không dùng các tỷ lệ này để suy ra độ bao phủ hệ thống.

| Phạm vi | Kết quả | Trạng thái |
| --- | --- | --- |
| Schema | Khớp | PASS |
| Tồn kho | Đạt | PASS |
| Khách | IntegrityError | PASS |
| Ưu đãi | 3 mã khớp | PASS |
| APK | Network is unreachable | BLOCKED |

SQLite báo incomplete input ở bản gốc. Đã sửa cú pháp. onUpgrade vẫn cần cơ chế giữ dữ liệu.

Build bị chặn khi wrapper tải Gradle. Kiểm tra Android SDK, tương thích Gradle và plugin, tài khoản mẫu, bảo toàn dữ liệu nâng cấp và mật khẩu trước phát hành.

Không có kết luận an toàn toàn hệ thống hoặc hiệu năng production. Không ngừng dịch vụ cũ.

[Kiểm thử](TEST_REPORT.md) · [Truy vết](TRACEABILITY_MATRIX.md) · [Lỗi](DEFECT_REPORT.md) · [Migration](MIGRATION_REPORT.md) · [Đối soát](DATA_RECONCILIATION.md) · [Rollback](ROLLBACK_GUIDE.md)
