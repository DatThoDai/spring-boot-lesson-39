# 🔐 Spring Security & JWT - Bài tập thực hành

## ✅ Bài 1: Cấu hình Spring Security với User trong MySQL (Không JWT)

### 📌 API Endpoints:

**POST** `/api/auth/register` - Đăng ký tài khoản


**GET** `/hello` - Kiểm tra xác thực (Basic Auth)


---

## ✅ Bài 2: JWT Basic - Đăng ký, Đăng nhập, Tạo JWT

### 📌 API Endpoints:

**POST** `/api/auth/register` - Đăng ký tài khoản


**POST** `/api/auth/login` - Đăng nhập và nhận JWT


**GET** `/api/user/profile` - Lấy thông tin user (cần JWT)


---

## ✅ Bài 3: Phân quyền theo Role (User, Admin)

### 📌 API Endpoints:

**POST** `/api/auth/register` - Đăng ký tài khoản


**POST** `/api/auth/login` - Đăng nhập và nhận JWT


**GET** `/api/user` - Truy cập cho USER và ADMIN


**GET** `/api/admin` - Chỉ ADMIN được truy cập


---

## ✅ Bài 4: Refresh Token – Làm mới JWT

### 📌 API Endpoints:

**POST** `/api/auth/register` - Đăng ký tài khoản


**POST** `/api/auth/login` - Đăng nhập (trả về Access Token + Refresh Token)


**POST** `/api/auth/refresh` - Làm mới Access Token


---

## ✅ Bài 5: Xây dựng hệ thống Auth API hoàn chỉnh (chuẩn production)

### 📌 Auth API:

**POST** `/api/auth/register` - Đăng ký tài khoản


**POST** `/api/auth/login` - Đăng nhập


**POST** `/api/auth/refresh` - Làm mới token


**POST** `/api/auth/logout` - Đăng xuất


**GET** `/api/auth/me` - Lấy thông tin user hiện tại


**PUT** `/api/auth/change-password` - Đổi mật khẩu


### 📌 Admin API (ROLE_ADMIN):

**GET** `/api/admin/users` - Danh sách users


**GET** `/api/admin/users/{id}` - Chi tiết user


**POST** `/api/admin/users` - Tạo user mới


**PUT** `/api/admin/users/{id}` - Cập nhật user


**DELETE** `/api/admin/users/{id}` - Xóa user


**PUT** `/api/admin/users/{id}/roles` - Gán roles cho user


