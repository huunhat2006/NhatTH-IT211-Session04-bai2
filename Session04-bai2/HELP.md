Phần 1 — Lý thuyết
So sánh POST và PUT
1) Mục đích (Purpose)
POST
  Dùng để gửi dữ liệu để thực hiện một hành động lên server hoặc tạo tài nguyên mới trong một collection.
  Thường endpoint nhận dữ liệu từ client (request body) và server tự tạo resource
PUT
  Dùng để cập nhật (update/replace) tài nguyên tại một vị trí/định danh cụ thể.
  PUT thường đi kèm định danh rõ ràng để thay thế trạng thái của resource đó.

2) Idempotent (lặp lại kết quả)
POST
  Không idempotent: gọi nhiều lần có thể tạo ra nhiều tài nguyên trùng nhau .
PUT
  Idempotent: gọi nhiều lần với cùng request  thì kết quả cuối cùng giống nhau

3) Khi nào dùng
POST:
tạo mới tài nguyên mà server có thể sinh ra định danh (ID).
thực hiện một action.
PUT:
cập nhật/ghi đè một tài nguyên đã có định danh.
client có thể gọi lại mà vẫn đảm bảo “kết quả cuối cùng không đổi”.

Ai đúng? Đồng nghiệp nào?
Đồng nghiệp A nói: “Dùng PUT /api/v1/orders vì chúng ta đang đưa dữ liệu lên server.”
Sai. “Đưa dữ liệu lên server” là mô tả quá chung. Về mặt REST:
PUT phù hợp cho update/replace một resource đã định danh .
Đồng nghiệp B nói: “Phải dùng POST /api/v1/orders vì chúng ta đang tạo tài nguyên mới.”
Đúng. Vì yêu cầu bài toán là tạo đơn hàng mới (Order). Server sẽ tự sinh orderId và trả về Order hoàn chỉnh.
Việc này khớp với bản chất của POST .


