
 1. So sánh cốt lõi

| Tiêu chí | `@PathVariable` | `@RequestParam` |
| :--- | :--- | :--- |
| **Vị trí trên URL** | Nằm trực tiếp trong đường dẫn (URI).<br>_Ví dụ:_ `/movies/M001` | Nằm sau dấu `?` (Query String), cách nhau bởi `&`.<br>_Ví dụ:_ `/movies?genre=Sci-Fi` |
| **Mục đích sử dụng** | **Định danh** một tài nguyên (resource) cụ thể và duy nhất. | **Lọc, tìm kiếm**, sắp xếp hoặc phân trang một tập hợp (collection) các tài nguyên. |

 2. Phân tích tình huống

* **Tình huống A (Xem chi tiết phim M001):** Sử dụng **`@PathVariable`**.
* **Tình huống B (Lọc phim theo thể loại Sci-Fi):** Sử dụng **`@RequestParam`**.

 3. Tại sao không thể hoán đổi & Thiết kế chuẩn RESTful?

* **Định danh tài nguyên:** Theo chuẩn RESTful, kiến trúc URL dùng để chỉ đích danh *bản thân tài nguyên đó*. Endpoint `/movies/M001` mang ý nghĩa rõ ràng là "Lấy bộ phim có mã M001". Do đó, `@PathVariable` là lựa chọn tối ưu và chuẩn xác nhất cho định danh.
* **Tránh nhầm lẫn hệ thống:** Nếu bạn dùng `@PathVariable` để lọc (ví dụ: `/movies/Sci-Fi`), hệ thống sẽ bị bối rối và không phân biệt được "Sci-Fi" là ID của bộ phim hay là tên thể loại.
* **Khả năng mở rộng:** Dùng `@RequestParam` cho việc tìm kiếm/lọc giúp API cực kỳ linh hoạt. Hôm nay bạn lọc bằng `?genre=Sci-Fi`, ngày mai bạn có thể dễ dàng thêm các điều kiện mới như `?genre=Sci-Fi&year=2024&rating=8.0` mà không hề làm hỏng hay phải thiết kế lại cấu trúc URL gốc.