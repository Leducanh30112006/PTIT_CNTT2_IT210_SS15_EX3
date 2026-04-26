1. Phân tích I/O (Input/Output)
   Input (Query Parameters):

status (String): Trạng thái đơn hàng cần lọc (mặc định là tất cả).

page (int): Chỉ số trang hiện tại (mặc định là 0).

size (int): Số lượng đơn hàng mỗi trang (mặc định là 10).

sortBy (String): Tên trường dùng để sắp xếp (mặc định là createdAt).

direction (String): Hướng sắp xếp (asc hoặc desc).

Output (Model attributes):

orderPage: Đối tượng Page<Order> chứa danh sách đơn hàng và thông tin phân trang (tổng trang, trang hiện tại).

currentStatus: Trạng thái đang lọc để hiển thị lại trên <select>.

 Đề xuất giải pháp
   Pageable & PageRequest: Dùng để đóng gói thông tin số trang và kích thước trang.

Sort: Dùng để xử lý logic sắp xếp.

Page<T>: Interface trả về từ Repository, chứa dữ liệu thực thể kèm theo metadata để giao diện hiển thị các nút chuyển trang.

OrderRepository: Sử dụng phương thức theo chuẩn findBy... nhận tham số Pageable.

3. Thiết kế luồng xử lý
   Trình duyệt: Gửi Request kèm các tham số lên Controller.

Controller: Tiếp nhận tham số, thực hiện kiểm tra sơ bộ (Validation).

Service:

Xử lý Bẫy 1: Kiểm tra nếu page < 0 thì gán về 0. Nếu page quá lớn, JPA sẽ trả về list rỗng (an toàn) hoặc ta có thể gán về trang cuối.

Xử lý Bẫy 2: Kiểm tra sortBy có khớp với các field trong Entity không. Nếu không, gán giá trị mặc định.

Gọi Repository để lấy dữ liệu.

Repository: Thực thi câu lệnh SELECT ... LIMIT ... OFFSET ....

View (Thymeleaf): Duyệt orderPage.content để hiển thị bảng và dùng orderPage.totalPages để vẽ thanh điều hướng.