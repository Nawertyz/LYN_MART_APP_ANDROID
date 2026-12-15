# LYN Mart cho Android

Ứng dụng mua sắm cho phép khách hàng xem sản phẩm, dùng mã giảm giá, đặt hàng và theo dõi đơn. Người quản trị có màn hình riêng để quản lý sản phẩm, khách hàng và đơn hàng.

## Cài đặt bằng Android Studio

Trên GitHub, mở thư mục gốc của dự án ở nhánh đang xem, chọn **Code → Download ZIP** rồi giải nén. Nếu đã có mã nguồn, bạn có thể bỏ qua bước này.

1. Cài Android Studio. Trong **SDK Manager**, cài **Android SDK Platform 34**.
2. Chọn **File → Open** và mở thư mục chứa `settings.gradle`, `gradlew` và thư mục `app`.
3. Kiểm tra `sdk.dir` trong `local.properties` trỏ tới Android SDK trên máy của bạn. Nếu đường dẫn thuộc máy khác, chỉnh lại cục bộ và không đưa đường dẫn cá nhân lên Git.
4. Chọn **Sync Project with Gradle Files**. Lần đầu cần kết nối mạng để tải Gradle và thư viện.
5. Tạo máy ảo hoặc kết nối điện thoại Android 7.0 (API 24) trở lên có bật gỡ lỗi USB. Chọn cấu hình **app**, chọn thiết bị rồi nhấn **Run ▶**.

Muốn tạo APK thử nghiệm trên Windows, mở PowerShell ở thư mục gốc rồi chạy lệnh dưới đây.

```powershell
.\gradlew.bat assembleDebug
```

Nếu build thành công, tệp nằm tại `app/build/outputs/apk/debug/app-debug.apk`.

## Đặt và theo dõi một đơn hàng

1. Mở ứng dụng, chọn đăng ký nếu chưa có tài khoản. Dùng thông tin thử nghiệm khi chạy trên máy ảo.
2. Đăng nhập, mở một sản phẩm, chọn số lượng và thêm vào giỏ.
3. Vào giỏ hàng, kiểm tra số lượng và nhập mã ưu đãi nếu đơn đủ điều kiện.
4. Tiếp tục đến màn hình thanh toán, kiểm tra tên người nhận, số điện thoại, địa chỉ, phương thức thanh toán và tổng tiền.
5. Sau khi đặt hàng, mở danh sách đơn và chọn đơn vừa tạo để xem chi tiết.

## Dữ liệu được lưu ở đâu?

Ứng dụng dùng SQLite trên thiết bị. Khi mở lần đầu, `AppDbHelper` tạo `lyn_mart.db` và nạp dữ liệu ban đầu. Bạn không cần chạy SQL thủ công. Đơn tạo trên máy ảo không tự xuất hiện trên điện thoại khác hoặc website LYN Mart.

**Lưu ý trước khi nâng cấp.** Phiên bản hiện tại của `onUpgrade` xóa và tạo lại các bảng. Hãy sao lưu dữ liệu cần giữ trước khi thay đổi phiên bản database. Tệp `database/lynmart_seed.sql` cũng xóa bảng cũ, chỉ dùng cho database thử nghiệm trống.
