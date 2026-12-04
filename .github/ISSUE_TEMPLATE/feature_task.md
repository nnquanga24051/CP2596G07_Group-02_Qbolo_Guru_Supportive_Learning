---
name: Feature Task
about: Đề xuất hoặc phân công phát triển chức năng theo từng module Package-by-Feature
title: "[FEAT] <Tên module>: <Mô tả chức năng>"
labels: enhancement
assignees: ''
---

## Module phụ trách
Chọn đúng 1 feature module chính:
- [ ] `auth` (Đăng nhập, điều hướng vai trò)
- [ ] `dashboard` (Menu & trang chủ theo vai trò)
- [ ] `user` (Tài khoản Batch/Year/Semester, Staff, Roll Number)
- [ ] `academic` (Khóa học, Batch, Semester, Syllabus/Schedule)
- [ ] `assignment` (Quản lý & đăng tải bài tập)
- [ ] `submission` (Nộp & tải bài tập theo Roll Number)
- [ ] `grade` (Chấm điểm & tra cứu điểm)
- [ ] `feedback` (Gửi & trả lời Feedback/Query)
- [ ] `faq` (Quản lý & hiển thị FAQs)
- [ ] `shared` / `config`

## Tham chiếu đặc tả (`Supportive Learning.doc`)
Mô tả yêu cầu nghiệp vụ tương ứng và đối tượng sử dụng (`Admin` / `Staff` / `Student`).

## Tiêu chí hoàn thành (Acceptance Criteria)
- [ ] Thiết kế Entity / DTO / Repository / Service / Controller đúng package module
- [ ] Giao diện Thymeleaf tương ứng trong `templates/<feature>/`
- [ ] Kiểm tra phân quyền truy cập hợp lệ
- [ ] Đã viết và chạy pass unit/integration test (`.\mvnw.cmd test`)
