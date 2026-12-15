# Kết quả kiểm tra · LYN Mart Android

**LYN Mart Android · 15/12/2026 · qa/cloudflare-readiness**

[Nguồn master](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/commit/7ae291b7a2d0297da777fa581fc7e03dd989daf4) `7ae291b7a2d0297da777fa581fc7e03dd989daf4`
[Mã được kiểm tra](https://github.com/Nawertyz/LYN_MART_APP_ANDROID/commit/34c909d7ddb162b7e0adfbf01f0235703108e646) `34c909d7ddb162b7e0adfbf01f0235703108e646`

Chưa xác minh CI cho bản này.

Linux x64. Công cụ áp dụng theo dự án gồm Node 24.24.0, Python 3.12.16, .NET 8, PostgreSQL 17.12 và Miniflare 5.20261208.1. Mẫu riêng, không truy cập dữ liệu production.

5 nhóm kiểm tra có mã, 4 PASS, 0 FAIL, 1 BLOCKED. Tỷ lệ đạt trong nhóm đã chạy 100.0%. Tỷ lệ thực thi nhóm 80.0%. Không dùng các tỷ lệ này để suy ra độ bao phủ hệ thống.

## Chiến lược

Chạy `python tests/check_database.py -v` với Python 3.12. Android Studio cần SDK cục bộ. Lệnh build dự kiến là `./gradlew test assembleDebug`. Không chạy seed trên dữ liệu thật.

Ưu tiên các ca trong [ma trận](TRACEABILITY_MATRIX.md). Chặn phát hành nếu còn ca bắt buộc chưa đạt hoặc thiếu bằng chứng thực tế. Chưa có mutation score hay phép đo p95 production. Coverage chỉ áp dụng khi log có ghi.

## Trích log đã lọc

```text
test_columns_and_defaults (__main__.SchemaTest.test_columns_and_defaults) ... ok
test_duplicate_phone_rejected (__main__.SchemaTest.test_duplicate_phone_rejected) ... ok
test_product_stock (__main__.SchemaTest.test_product_stock) ... ok
test_promo_rules_match_android (__main__.SchemaTest.test_promo_rules_match_android) ... ok

----------------------------------------------------------------------
Ran 4 tests in 0.006s

OK
Downloading https://services.gradle.org/distributions/gradle-9.0-milestone-1-bin.zip
Exception in thread "main" java.net.SocketException: Network is unreachable
```

Build bị chặn khi wrapper tải Gradle. Kiểm tra Android SDK, tương thích Gradle và plugin, tài khoản mẫu, bảo toàn dữ liệu nâng cấp và mật khẩu trước phát hành.
