AppDbHelper là nguồn schema SQLite của ứng dụng, phiên bản 9 tại thời điểm kiểm tra.
lynmart_seed.sql chỉ dành cho database thử nghiệm trống. Script xóa và tạo lại
năm bảng. Không chạy trên bản sao duy nhất của dữ liệu người dùng.

Chạy python tests/check_database.py từ thư mục gốc để so sánh tên cột,
kiểu dữ liệu, giá trị mặc định và quy tắc khuyến mãi. Kiểm tra này dùng
SQLite trong bộ nhớ. Cần kiểm tra riêng trên Android với tài nguyên R.drawable.
image_res_id bằng 0 trong SQL không thay thế ID tài nguyên sinh khi build APK.

Không tăng DB_VERSION trước khi có migration bảo toàn dữ liệu và kiểm thử
phục hồi. onUpgrade hiện xóa bảng và nạp lại dữ liệu.
