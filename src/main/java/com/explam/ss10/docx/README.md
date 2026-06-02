# BÁO CÁO BÀI TẬP: THIẾT KẾ REST API HỆ THỐNG BỆNH VIỆN

---

## ## Bài tập 1: Thiết kế tài nguyên theo Naming Convention

Theo chuẩn RESTful API, URL chỉ đóng vai trò định danh tài nguyên (dùng danh từ số nhiều), còn hành động tác động lên tài nguyên đó sẽ được quyết định bởi HTTP Method.

### Bản thiết kế danh sách API cho tài nguyên "Bác sĩ" (`doctors`)

| HTTP Method | URL Endpoint | Chức năng | Mô tả chi tiết |
| :--- | :--- | :--- | :--- |
| **`GET`** | `/doctors` | Lấy danh sách toàn bộ bác sĩ | Có thể kết hợp query params để phân trang/lọc (Ví dụ: `?page=1&size=10`) |
| **`GET`** | `/doctors/{id}` | Lấy thông tin chi tiết một bác sĩ | `{id}` là biến đường dẫn (Path Variable), ví dụ: `/doctors/10` |
| **`POST`** | `/doctors` | Thêm mới một bác sĩ | Dữ liệu bác sĩ được gửi ngầm trong Request Body dưới dạng JSON |
| **`PUT`** | `/doctors/{id}` | Cập nhật thông tin bác sĩ | Thay thế toàn bộ hoặc cập nhật lớn thông tin của bác sĩ có ID tương ứng |
| **`DELETE`** | `/doctors/{id}` | Xóa bác sĩ khỏi hệ thống | Đánh dấu xóa hoặc xóa vật lý bác sĩ có ID chỉ định |

> ⚠️ **Lưu ý quan trọng:** Tuyệt đối không chứa động từ trên URL (ví dụ sai: `/doctors/create`, `/doctors/delete/5`, `/getAllDoctors`).

---

## ## Bài tập 2: Chuẩn hóa mã lỗi HTTP (HTTP Status Codes)

Việc chọn đúng mã lỗi giúp Client (Frontend/Mobile) hiểu ngay lập tức bản chất vấn đề mà không cần bóc tách kỹ message.

* **TH1: Bỏ trống tên bệnh nhân khi đặt lịch khám**
    * **Mã lỗi:** `400 Bad Request`
    * **Giải thích:** Đây là lỗi từ phía Client (Client Error). Do Request gửi lên không vượt qua được bước kiểm tra dữ liệu đầu vào (Validation Validation) - thiếu trường bắt buộc (`required field`).
* **TH2: Tìm hồ sơ bệnh án với ID 999 không tồn tại**
    * **Mã lỗi:** `404 Not Found`
    * **Giải thích:** Server đã tiếp nhận và xử lý yêu cầu một cách hợp lệ, nhưng tài nguyên cụ thể được định danh bởi ID `999` không tồn tại trong hệ cơ sở dữ liệu.
* **TH3: Database MySQL bị sập, không thể truy vấn**
    * **Mã lỗi:** `500 Internal Server Error`
    * **Giải thích:** Đây là lỗi hoàn toàn từ phía Server (Server Error). Request của client không sai, nhưng server gặp sự cố kỹ thuật không lường trước được ở hạ tầng (mất kết nối DB) khiến không thể hoàn thành tác vụ.
* **TH4: Người dùng nhập tuổi bệnh nhân là -5**
    * **Mã lỗi:** `400 Bad Request` *(hoặc cụ thể hơn là `422 Unprocessable Entity`)*
    * **Giải thích:** Cú pháp Request có thể đúng, nhưng dữ liệu vi phạm quy tắc logic nghiệp vụ (Business Logic Constraint). Trong phạm vi bài học cơ bản, `400 Bad Request` là lựa chọn chuẩn xác để báo hiệu dữ liệu không hợp lệ.

---

## ## Bài tập 3: Xử lý tài nguyên phức tạp (Complex Resources)

Khi thiết kế hệ thống có quan hệ phụ thuộc Parent - Child, cấu trúc URL cần phản ánh chính xác phân cấp: `/cha/{id_cha}/con/{id_con}`.

### 1. Lấy tất cả lịch hẹn của một bác sĩ cụ thể
* **Endpoint:** `GET /doctors/{doctorId}/appointments`
* **Ý nghĩa:** Truy cập vào tài nguyên `appointments` (lịch hẹn) nằm trong ngữ cảnh của một `doctor` cụ thể.

### 2. Lấy một đơn thuốc cụ thể của một bệnh nhân cụ thể
* **Endpoint:** `GET /patients/{patientId}/prescriptions/{prescriptionId}`
* **Ý nghĩa:** Định vị chính xác đơn thuốc có mã `prescriptionId` thuộc quyền sở hữu của bệnh nhân `patientId`.

### 3. Thêm một đơn thuốc mới cho bệnh nhân
* **Endpoint:** `POST /patients/{patientId}/prescriptions`
* **Ý nghĩa:** Tạo mới một bản ghi đơn thuốc gắn trực tiếp vào bệnh nhân được chỉ định. Thông tin chi tiết của đơn thuốc nằm trong Request Body.