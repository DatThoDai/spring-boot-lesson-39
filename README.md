# 🔐 Spring Security & JWT - Bài tập thực hành

## ✅ Bài 1: Cấu hình Spring Security với User trong MySQL (Không JWT)

### 📌 API Endpoints:

**POST** `/api/auth/register` - Đăng ký tài khoản
<img width="1332" height="524" alt="image" src="https://github.com/user-attachments/assets/d9d6dc5a-bd21-41c2-822c-c822b4482ebc" />

**GET** `/hello` - Kiểm tra xác thực (Basic Auth)
<img width="1328" height="510" alt="image" src="https://github.com/user-attachments/assets/d854f97a-2c08-428a-8b19-4575cb2361b7" />

---

## ✅ Bài 2: JWT Basic - Đăng ký, Đăng nhập, Tạo JWT

### 📌 API Endpoints:

**POST** `/api/auth/register` - Đăng ký tài khoản
<img width="1321" height="539" alt="image" src="https://github.com/user-attachments/assets/2845752e-9dac-4df6-a5a6-7244826af12d" />

**POST** `/api/auth/login` - Đăng nhập và nhận JWT
<img width="1336" height="542" alt="image" src="https://github.com/user-attachments/assets/e858d558-677f-4969-bf87-e5bf9294bac1" />

**GET** `/api/user/profile` - Lấy thông tin user (cần JWT)
<img width="1319" height="714" alt="image" src="https://github.com/user-attachments/assets/45745610-e0b9-4eeb-ac71-5720ceeff0aa" />

---

## ✅ Bài 3: Phân quyền theo Role (User, Admin)

### 📌 API Endpoints:

**GET** `/api/user` - Truy cập cho USER và ADMIN
<img width="1324" height="647" alt="image" src="https://github.com/user-attachments/assets/d6935fa8-6032-4b00-9db8-c511159a6183" />
<img width="1315" height="607" alt="image" src="https://github.com/user-attachments/assets/7ae5c921-4c68-4a37-b405-277ac94e9875" />


**GET** `/api/admin` - Chỉ ADMIN được truy cập
<img width="1316" height="633" alt="image" src="https://github.com/user-attachments/assets/9e5fa7f8-bc2a-43b0-8171-16be697671bb" />
<img width="1315" height="606" alt="image" src="https://github.com/user-attachments/assets/0ce9ea9c-555a-4bc6-b927-54d9169d84f1" />


---

## ✅ Bài 4: Refresh Token – Làm mới JWT

### 📌 API Endpoints:
**POST** `/api/auth/sign-in` - Đăng nhập (trả về Access Token + Refresh Token)
<img width="1318" height="749" alt="image" src="https://github.com/user-attachments/assets/22792a1d-ae47-4a5c-aac1-f68124e7089a" />

**POST** `/api/auth/refresh` - Làm mới Access Token
<img width="1317" height="738" alt="image" src="https://github.com/user-attachments/assets/31b4b7ba-5f3b-4700-a912-950168874702" />

---

## ✅ Bài 5: Xây dựng hệ thống Auth API hoàn chỉnh (chuẩn production)

### 📌 Auth API:

**POST** `/api/auth/register` - Đăng ký tài khoản
<img width="1309" height="630" alt="image" src="https://github.com/user-attachments/assets/3f1bf3a9-9df4-46a0-97e7-ad923ad9e30c" />

**POST** `/api/auth/login` - Đăng nhập
<img width="1313" height="791" alt="image" src="https://github.com/user-attachments/assets/eb3afc8b-af5f-43f8-b659-f37ad47f4e44" />

**POST** `/api/auth/refresh` - Làm mới token
<img width="1316" height="787" alt="image" src="https://github.com/user-attachments/assets/4e8a269e-3afa-4fc0-8c6e-917a71d5b130" />

**POST** `/api/auth/logout` - Đăng xuất
<img width="1345" height="627" alt="image" src="https://github.com/user-attachments/assets/9ca7b68e-24d2-4d95-acb2-c6d08db3eb3f" />

**GET** `/api/auth/me` - Lấy thông tin user hiện tại
<img width="1323" height="840" alt="image" src="https://github.com/user-attachments/assets/55963f52-184f-44dc-b429-7d4a1b085a15" />

**PUT** `/api/auth/change-password` - Đổi mật khẩu
<img width="1328" height="654" alt="image" src="https://github.com/user-attachments/assets/abd78a08-3a74-474a-aa7c-fbdee7bfaac8" />

### 📌 Admin API (ROLE_ADMIN):

**GET** `/api/admin/users` - Danh sách users
<img width="1325" height="877" alt="image" src="https://github.com/user-attachments/assets/c5922074-253c-4e19-8df2-5d6b1f348e78" />

**GET** `/api/admin/users/{id}` - Chi tiết user
<img width="1332" height="789" alt="image" src="https://github.com/user-attachments/assets/0a1c7ae1-b408-4ef7-b0da-406a25bd7958" />

**POST** `/api/admin/users` - Tạo user mới
<img width="1311" height="871" alt="image" src="https://github.com/user-attachments/assets/161de4d5-8f10-45db-977d-c5c2e9ff0681" />

**PUT** `/api/admin/users/{id}` - Cập nhật user
<img width="1332" height="821" alt="image" src="https://github.com/user-attachments/assets/f1a913b3-cb87-4862-9865-7b325d089596" />

**DELETE** `/api/admin/users/{id}` - Xóa user
<img width="1335" height="608" alt="image" src="https://github.com/user-attachments/assets/cc55a614-155a-4e54-ac70-5487570e5576" />

**PUT** `/api/admin/users/{id}/roles` - Gán roles cho user
<img width="1335" height="845" alt="image" src="https://github.com/user-attachments/assets/7c636083-b930-4df6-b7dc-d4623a69fcc0" />

## ✅	Viết test cho AuthService
<img width="1906" height="1021" alt="image" src="https://github.com/user-attachments/assets/cc473e87-319f-4dbc-afb7-40d4ad9f9b13" />


