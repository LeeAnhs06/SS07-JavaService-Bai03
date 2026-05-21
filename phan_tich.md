
Input / Output
- withdraw(amount, otp): cần amount và otp
- transfer(toUser, amount, otp): cần toUser, amount và otp
- getBalance(): không cần OTP

Kết quả
- OTP hợp lệ: xử lý giao dịch thành công
- OTP null/rỗng/blank: trả lỗi
- getBalance() vẫn chạy bình thường

Vì sao dùng @RequiresOTP
- Đánh dấu rõ method nào cần OTP
- Không phụ thuộc tên hàm
- Dễ mở rộng, dễ bảo trì
- Tránh lặp code kiểm tra OTP trong từng service

