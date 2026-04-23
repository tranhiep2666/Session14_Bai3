Input
productId (ID iPhone 15)
userId
Số lượng mua (ở đây = 1)

Output
Thành công -> Tạo Order, giảm Stock
Thất bại ->
    “Hết hàng”
    hoặc “Hệ thống đang bận, vui lòng thử lại sau”

sử dụng @Version để xử lý đồng thời

BEGIN TRANSACTION
Load Product (kèm version)
Check stock
    Nếu <= 0 → throw OutOfStock
Giảm stock
Save product
Tạo Order
Commit
IF OptimisticLockException:
→ rollback
→ retry hoặc báo lỗi
END