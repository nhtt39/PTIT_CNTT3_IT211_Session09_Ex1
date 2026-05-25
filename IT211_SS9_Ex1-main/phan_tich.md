# Phân tích: 3 lý do tuyệt đối không dùng System.out.println() trên Production

1. **Không thể lưu trữ và truy vết (Mất dữ liệu):** `System.out.println()` và `e.printStackTrace()` chỉ in kết quả ra màn hình console (Standard Output). Khi server khởi động lại hoặc crash, toàn bộ màn hình console sẽ bị xóa sạch, biến hệ thống thành "hộp đen" vì không còn bất kỳ dấu vết nào để Dev điều tra nguyên nhân gây lỗi.

2. **Không có phân cấp mức độ nghiêm trọng (Log Levels):** Sử dụng `System.out` không thể phân biệt được đâu là thông tin bình thường (INFO), đâu là dữ liệu gỡ lỗi (DEBUG), và đâu là lỗi nghiêm trọng (ERROR). Điều này khiến việc lọc và tìm kiếm lỗi trong hàng ngàn dòng log trở nên bất khả thi. Các thư viện như SLF4J hỗ trợ phân cấp rõ ràng giúp quản lý log hiệu quả hơn.

3. **Gây suy giảm hiệu năng hệ thống (Performance Issue):** Phương thức `System.out.println()` hoạt động theo cơ chế đồng bộ (synchronized). Khi hệ thống có lượng truy cập lớn (như tính năng Flash Sale), nhiều thread cùng gọi lệnh in này sẽ phải chờ nhau (blocking), gây nghẽn cổ chai và làm chậm tốc độ phản hồi của toàn bộ hệ thống.