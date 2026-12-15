# Test cases và truy vết · LYN Mart Android

Các mục là tiêu chí kỹ thuật suy ra từ mã và phạm vi kiểm tra. Mã yêu cầu chỉ dùng trong hồ sơ này. Minh chứng tại [Test Report](TEST_REPORT.md).

| ID | Chức năng | Nguồn | Ca | Thao tác | Kỳ vọng | Thực tế | Trạng thái | Lỗi |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| R6-1 | Schema | tests/check_database.py | T6-1 | Đối chiếu cột | 5 bảng khớp | Khớp | PASS | — |
| R6-2 | Tồn kho | database/lynmart_seed.sql | T6-2 | Kiểm tra số dòng và tồn thấp nhất | Có sản phẩm, tồn không âm | Đạt | PASS | — |
| R6-3 | Khách | tests/check_database.py | T6-3 | Lặp số điện thoại thử | Từ chối | IntegrityError | PASS | — |
| R6-4 | Ưu đãi | tests/check_database.py | T6-4 | Đối chiếu mã và điều kiện | Đúng quy tắc Java | 3 mã khớp | PASS | — |
| R6-5 | APK | gradlew | T6-5 | test assembleDebug | APK test | Network is unreachable | BLOCKED | — |
