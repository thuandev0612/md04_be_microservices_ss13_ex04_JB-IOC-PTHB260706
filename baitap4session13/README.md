# Bài 4 Session 13 – Định tuyến qua API Gateway

[Gateway Service](gateway-service/src/main/resources/application.yml) nhận request ở cổng 8888 và chuyển tới Identity Service ở cổng 8080. Với đường dẫn bắt đầu bằng `/identity/`, bộ lọc `StripPrefix=1` bỏ đoạn `/identity` trước khi chuyển tiếp.

| Request gửi đến Gateway | Đường dẫn tại Identity Service |
| --- | --- |
| `POST /identity/api/auth/register` | `/api/auth/register` |
| `POST /identity/api/auth/login` | `/api/auth/login` |
| `GET /identity/api/products` | `/api/products` |
| `GET /api/products` | `/api/products` |

[ProductController](identity-service/src/main/java/com/example/identity/controller/ProductController.java) mô phỏng Product Service ngay trong Identity Service. Route cuối cho phép xem sản phẩm trực tiếp qua Gateway. [Gateway](gateway-service/build.gradle) dùng WebFlux và Netty. Thư viện `spring-boot-starter-web` chỉ nằm trong [Identity Service](identity-service/build.gradle).

## Cách chạy

1. Tại thư mục bài, chạy `.\start-local.ps1` để mở PostgreSQL đã thiết lập ở bài 1. Nếu dùng máy khác, tạo database `identity_db` và cấu hình `DB_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET` trong Run Configuration của Identity Service. Khóa JWT là chuỗi Base64 của 32 byte ngẫu nhiên.
2. Mở project Gradle bằng JDK 21. Chạy `IdentityApplication` (8080), sau đó chạy `GatewayApplication` (8888). [schema.sql](identity-service/src/main/resources/schema.sql) tự tạo bảng `users`, `demo_products` và thêm hai sản phẩm mẫu.
3. Mở [danh sách sản phẩm qua Gateway](http://localhost:8888/identity/api/products) và so sánh với [API trực tiếp](http://localhost:8080/api/products). Hai địa chỉ trả về cùng dữ liệu.
4. Import [bộ request Postman](Identity.postman_collection.json) và chạy cả collection theo thứ tự. Kết quả chạy thử gồm 6 request và 16 kiểm tra đều đạt.
