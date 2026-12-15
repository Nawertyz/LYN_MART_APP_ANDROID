# Phát hiện · LYN Mart Android

**D1 · High**

SQLite báo incomplete input ở bản gốc. Đã sửa cú pháp. onUpgrade vẫn cần cơ chế giữ dữ liệu.

Kết thúc INSERT khuyến mãi cuối bằng dấu chấm phẩy. Bổ sung 4 ca hồi quy, sửa ghi chú DB_VERSION và ignore tệp cấu hình cục bộ. local.properties đã được theo dõi từ trước, ignore không xóa khỏi lịch sử.

Build bị chặn khi wrapper tải Gradle. Kiểm tra Android SDK, tương thích Gradle và plugin, tài khoản mẫu, bảo toàn dữ liệu nâng cấp và mật khẩu trước phát hành.

[Phạm vi thay đổi](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/compare/7ae291b7a2d0297da777fa581fc7e03dd989daf4...34c909d7ddb162b7e0adfbf01f0235703108e646) · [Kiểm tra lại](TEST_REPORT.md)
