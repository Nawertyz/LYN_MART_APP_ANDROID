# Đánh giá chuyển đổi · LYN Mart Android

**LYN Mart Android · 15/12/2026 · qa/cloudflare-readiness**

[Nguồn master](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/commit/7ae291b7a2d0297da777fa581fc7e03dd989daf4) `7ae291b7a2d0297da777fa581fc7e03dd989daf4`
[Mã được kiểm tra](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/commit/34c909d7ddb162b7e0adfbf01f0235703108e646) `34c909d7ddb162b7e0adfbf01f0235703108e646`

Chưa xác minh CI cho bản này.

## Kiến trúc

Ứng dụng Android gốc dùng SQLiteOpenHelper, AppDbHelper v9 và tài nguyên drawable. Schema thử nghiệm gồm customers, products, promos, orders và order_items.

## Phạm vi thử nghiệm

Không thay SQLite trên máy bằng D1 khi chưa có thiết kế đồng bộ và chế độ offline được phê duyệt. Chưa tác động dữ liệu máy người dùng.

Chạy `python tests/check_database.py -v` với Python 3.12. Android Studio cần SDK cục bộ. Lệnh build dự kiến là `./gradlew test assembleDebug`. Không chạy seed trên dữ liệu thật.

## Điều kiện còn thiếu

Build bị chặn khi wrapper tải Gradle. Kiểm tra Android SDK, tương thích Gradle và plugin, tài khoản mẫu, bảo toàn dữ liệu nâng cấp và mật khẩu trước phát hành.

Chưa chuyển production. Xem [đối soát](DATA_RECONCILIATION.md) và [phục hồi](ROLLBACK_GUIDE.md).
