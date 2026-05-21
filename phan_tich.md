Định nghĩa Input, Output
- **Input**:
  - Các tham số nghiệp vụ.
  - Mã OTP dùng để xác thực.

- **Output**:
  - Trả về kết quả thành công nếu OTP hợp lệ.
  - Trả về lỗi hoặc ném ngoại lệ nếu OTP sai, rỗng hoặc null.



Tại sao dùng Custom Annotation tối ưu hơn Pointcut theo tên hàm?

- **Rõ ràng**:   Chỉ cần nhìn @RequiresOTP là biết hàm cần xác thực OTP.

- **Linh hoạt**:   Không phụ thuộc vào quy tắc đặt tên hàm nên tránh quét nhầm hoặc bỏ sót.

- **Dễ mở rộng**:   Có thể thêm thuộc tính cho annotation trong tương lai.

- **Giảm lặp và sai sót**:   Không cần copy-paste logic kiểm tra OTP ở nhiều nơi.