BÁO CÁO PHÂN TÍCH VÀ THIẾT KẾ
1. Phân tích Input/Output (I/O)
   Input (Query Parameters):

userId: Định danh người dùng (thường lấy từ Session/Security).

page: Số trang người dùng muốn xem (Bắt đầu từ 0).

status: Trạng thái đơn hàng để lọc (String).

sortBy: Tên thuộc tính cần sắp xếp (ví dụ: createdAt, totalAmount).

direction: Hướng sắp xếp (asc hoặc desc).

Output (Model Data):

orderPage: Đối tượng Page<Order> chứa danh sách 10 đơn hàng và các siêu dữ liệu (tổng trang, trang hiện tại, tổng bản ghi).

2. Đề xuất giải pháp Spring Data JPA
   Sử dụng Pageable: Interface để đóng gói thông tin phân trang và sắp xếp.

Sử dụng PageRequest.of(page, size, sort): Để tạo đối tượng Pageable thực tế.

Sử dụng Page<T>: Kiểu trả về của Repository thay vì List<T> để lấy được thông tin tổng số trang phục vụ hiển thị nút bấm chuyển trang.

3. Thiết kế luồng xử lý (Workflow)
   Browser: Gửi Request URL (VD: ?page=-5&sortBy=random).

Controller: Nhận các tham số thô từ URL.

Service: * Xử lý Bẫy 1: Kiểm tra nếu page < 0 thì gán lại page = 0.

Xử lý Bẫy 2: Dùng khối try-catch hoặc kiểm tra danh sách thuộc tính hợp lệ. Nếu thuộc tính sắp xếp sai, gán mặc định sắp xếp theo createdAt.

Repository: Thực thi findAllByUserIdAndStatus(userId, status, pageable).

Service/Controller: Kiểm tra nếu số trang yêu cầu lớn hơn tổng số trang thực tế (page > totalPages), gọi lại truy vấn cho trang cuối cùng.

View: Hiển thị dữ liệu và các nút bấm 1, 2, 3.