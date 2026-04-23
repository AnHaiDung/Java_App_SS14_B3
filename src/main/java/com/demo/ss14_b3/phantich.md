1. I/O
 - Input Đầu vào: productId: 
   + Định danh sản phẩm iPhone 15. 
   + purchaseQty: Số lượng khách đặt mua (thường là 1). 
   + stock: Số lượng tồn kho hiện tại (đọc từ Database). 
 - Output (Kết quả mong đợi):
   + Trường hợp đủ hàng: Giảm stock, tạo đơn hàng thành công, phản hồi "Đặt hàng thành công". 
   + Trường hợp thiếu hàng/tranh chấp: Không thay đổi dữ liệu, thông báo "Hết hàng" hoặc "Hệ thống bận".
2. Đề xuất giải pháp: Pessimistic Write Lock
   - Nguyên lý: Khi một khách hàng bắt đầu kiểm tra kho, hệ thống sẽ khóa (lock) dòng dữ liệu của sản phẩm đó lại.
3. Flowchart
   - Bắt đầu giao dịch (Transaction): Mở một đơn vị công việc mới. 
   - Truy vấn & Khóa (Select for Update): Tìm sản phẩm iPhone 15 trong DB kèm theo lệnh khóa dòng (PESSIMISTIC_WRITE). 
   - Kiểm tra điều kiện: * Nếu stock >= purchaseQty: Tiếp tục bước 4. 
     + Nếu stock < purchaseQty: Báo lỗi "Hết hàng", nhảy đến bước 6. 
   - Cập nhật dữ liệu:
     + Trừ số lượng tồn kho trong bảng Product. 
     + Tạo bản ghi mới trong bảng Order. 
   - Xác nhận (Commit): Lưu mọi thay đổi vào DB và giải phóng khóa cho người tiếp theo. 
   - Xử lý lỗi (Rollback): Nếu có lỗi phát sinh giữa chừng, hủy bỏ toàn bộ thao tác để bảo toàn dữ liệu kho.