# LYN MART Android

Ứng dụng đặt hàng siêu thị trên Android. Mở thư mục gốc bằng Android Studio để xem mã ứng dụng gốc.

## Hồ sơ QA

Thư mục [qa](qa/com/lynmart/core) tách các quy tắc tính tiền và chuyển trạng thái đơn của bản 2.0 để kiểm thử bằng Java. Các ca này chạy độc lập với ứng dụng Android và không dùng tài khoản khách hàng.

Chạy từ thư mục gốc bằng JDK 17 trở lên.

```bash
javac -encoding UTF-8 -d build/qa qa/com/lynmart/core/*.java
java -cp build/qa com.lynmart.core.CheckRules
```

Kiểm tra 9 điều kiện gồm định dạng tiền, số âm, làm tròn, giới hạn giảm giá và luồng chuyển trạng thái. Không được khôi phục đơn đã hủy hoặc bỏ qua bước giao hàng.

Bộ đầy đủ trong gói bàn giao 2.0 có 22 bài kiểm thử lõi. Nhánh này chỉ chứa ví dụ QA độc lập. Chưa kiểm thử giao diện trên điện thoại thực.
