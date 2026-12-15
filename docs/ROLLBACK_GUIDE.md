# Phục hồi · LYN Mart Android

Không chuyển production trong đợt này. Giữ [mốc gốc](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/commit/7ae291b7a2d0297da777fa581fc7e03dd989daf4) để dựng lại bản so sánh ở môi trường biệt lập. Nếu cần rút bản QA, ngừng phát hành và tạo revert theo từng commit trên nhánh riêng. Không ghi đè nhánh gốc hoặc khôi phục secret đã lộ.

Build bị chặn khi wrapper tải Gradle. Kiểm tra Android SDK, tương thích Gradle và plugin, tài khoản mẫu, bảo toàn dữ liệu nâng cấp và mật khẩu trước phát hành.

Trước khi đổi hệ thống, lưu cấu hình riêng, bản dữ liệu, tài nguyên và phiên bản ứng dụng. Thử phục hồi ở môi trường cách ly rồi chạy [các ca đối chiếu](TRACEABILITY_MATRIX.md). Nếu có ghi mới sau chuyển đổi, tạm khóa ghi có phê duyệt, xuất chênh lệch, đối chiếu khóa và lịch sử, nhập có kiểm soát rồi xác nhận kết quả trước khi chuyển lưu lượng về. Chưa diễn tập rollback production.
