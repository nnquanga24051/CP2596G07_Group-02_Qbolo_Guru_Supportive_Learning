# CP2596G07_Group-02_Qbolo_Guru_Supportive_Learning

Hệ thống **Qbolo Guru — Supportive Learning** là cổng thông tin hỗ trợ học tập trực tuyến dành cho *Royal Educational Academy* (Aptech eProject), xây dựng trên nền tảng **Java 21**, **Spring Boot 4.2.0**, **Thymeleaf**, **Spring Security** và **Spring Data JPA (MySQL / MariaDB)** theo kiến trúc **Package-by-Feature (Modular Monolith)**.

## Cấu trúc Repository

```text
CP2596G07_Group-02_Qbolo_Guru_Supportive_Learning/
├── .github/                  # GitHub Actions CI, Issue & Pull Request templates
├── .githooks/                # Git hooks kiểm tra commit message & file trước khi commit
├── CONTRIBUTING.md           # Quy trình làm việc nhóm, nhánh Git & chuẩn commit
└── qbolo-guru/               # Mã nguồn ứng dụng Spring Boot
    ├── docs/                 # Tài liệu đặc tả dự án (Supportive Learning.doc)
    ├── pom.xml               # Cấu hình thư viện Maven
    └── src/
        ├── main/java/com/aptech/qbolo_guru/
        │   ├── auth/         # Đăng nhập & điều hướng theo vai trò
        │   ├── dashboard/    # Tổng quan theo vai trò sau đăng nhập
        │   ├── user/         # Quản trị tài khoản Batch/Year/Semester & Roll Number
        │   ├── academic/     # Khóa học, Batch, học kỳ, lịch học & giáo trình
        │   ├── assignment/   # Quản lý & giao bài tập
        │   ├── submission/   # Nộp bài & tải xuống bài nộp theo Roll Number
        │   ├── grade/        # Chấm điểm & tra cứu điểm
        │   ├── feedback/     # Gửi & giải đáp Feedback / Query
        │   ├── faq/          # Trang hỏi đáp FAQs
        │   ├── shared/       # Thành phần dùng chung (BaseEntity, Storage, Exception)
        │   └── config/       # Cấu hình Security & ứng dụng
        └── main/resources/
            ├── application.properties
            ├── static/
            └── templates/
```

## Yêu cầu môi trường

- **Java JDK 21** (LTS)
- **MySQL 8+** hoặc **MariaDB 10.4+** (khuyến nghị XAMPP, cổng `3306`, user `root`, mật khẩu trống)
- **Maven Wrapper** có sẵn trong dự án (`qbolo-guru/mvnw.cmd` trên Windows hoặc `./mvnw` trên Linux/macOS)

## Chạy thử nhanh (Quick Start)

1. Khởi động dịch vụ **MySQL** trên XAMPP (cổng `3306`). Database `qbolo_db` sẽ được tự động tạo khi ứng dụng khởi chạy.
2. Di chuyển vào thư mục dự án và chạy kiểm thử:
   ```powershell
   cd qbolo-guru
   .\mvnw.cmd test
   ```
3. Khởi động ứng dụng:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```
4. Truy cập trình duyệt tại `http://localhost:8081/`.

## Làm việc nhóm & Đóng góp

Xem chi tiết quy trình tạo nhánh, cấu hình hooks và chuẩn commit tại [CONTRIBUTING.md](CONTRIBUTING.md).
