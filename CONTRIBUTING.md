# Hướng dẫn Đóng góp & Quy trình Làm việc Nhóm (CP2596G07 - Group 02)

Chào mừng các thành viên tham gia phát triển **Qbolo Guru — Supportive Learning**. Để tránh xung đột code và giữ chất lượng repository đồng nhất, vui lòng tuân thủ quy trình dưới đây.

## 1. Thiết lập Git lần đầu sau khi clone

Chạy 2 lệnh sau tại thư mục gốc repository để kích hoạt Git Hooks và mẫu Commit Message chuẩn:

```powershell
git config core.hooksPath .githooks
git config commit.template .gitmessage
```

## 2. Quy tắc phân nhánh (Branching Strategy)

- `main`: Nhánh ổn định, chỉ nhận code qua Pull Request đã pass CI và được review.
- `develop` (hoặc `devolop` theo nhánh hiện có trên remote): Nhánh tích hợp tính năng đang phát triển.
- Nhánh cá nhân tạo từ nhánh tích hợp hoặc `main`:
  - Tính năng mới: `feature/<module>-<mo-ta-ngan>` (ví dụ: `feature/assignment-upload`, `feature/grade-by-roll-number`)
  - Sửa lỗi: `fix/<module>-<mo-ta-ngan>` (ví dụ: `fix/auth-batch-login`)
  - Tài liệu / cấu hình: `docs/<mo-ta>`, `chore/<mo-ta>`

## 3. Quy chuẩn Commit Message (Conventional Commits)

Mỗi commit phải tuân theo định dạng:

```text
<type>(<scope>): <mô tả ngắn gọn>
```

- **Type hợp lệ:** `feat`, `fix`, `docs`, `style`, `refactor`, `perf`, `test`, `build`, `ci`, `chore`, `revert`
- **Scope khuyến nghị:** `auth`, `dashboard`, `user`, `academic`, `assignment`, `submission`, `grade`, `feedback`, `faq`, `shared`, `config`

Ví dụ:
- `feat(submission): allow students to upload assignment files`
- `fix(grade): filter marks by student roll number`

## 4. Quy tắc kiến trúc Package-by-Feature

Dự án dùng mô hình **Modular Monolith (Package-by-Feature)** trong `qbolo-guru/src/main/java/com/aptech/qbolo_guru/`:
- Mỗi tính năng có thư mục riêng gồm `controller/`, `service/`, `repository/`, `entity/`, `dto/`.
- Giao diện Thymeleaf tương ứng đặt trong `qbolo-guru/src/main/resources/templates/<feature>/`.
- Hạn chế sửa trực tiếp vào code thuộc module của thành viên khác nếu không trao đổi trước; thành phần dùng chung đặt trong `shared/`.

## 5. Checklist trước khi tạo Pull Request

- [ ] Đã kéo code mới nhất và xử lý conflict cục bộ.
- [ ] Chạy `.\mvnw.cmd test` trong `qbolo-guru/` thành công (`BUILD SUCCESS`).
- [ ] Không commit file biên dịch (`target/`), file upload thử nghiệm (`upload/`) hay mật khẩu DB cá nhân.
- [ ] Code có comment giải thích rõ ràng (theo tiêu chuẩn Aptech eProject).
