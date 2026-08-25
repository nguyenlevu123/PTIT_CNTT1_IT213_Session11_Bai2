# BÀI 2: QUY TRÌNH TÍNH CHI PHÍ LLM (BIGDECIMAL) & METADATA TAGGING

## 📌 1. Bài Phân Tích Kỹ Thuật: Tại Sao Phải Dùng `BigDecimal` Thay Vì `double`/`float` Trong Ngân Hàng?

### Hạn chế chết người của kiểu `double`/`float` (IEEE 754 Standard):
- Kiểu dữ liệu `double` và `float` trong Java sử dụng hệ thống số thực dấu phẩy động nhị phân (Binary Floating-Point Format).
- Do máy tính biểu diễn số thực dưới dạng lũy thừa của 2, các số thập phân như `0.1` hay `0.2` **không thể được biểu diễn chính xác tuyệt đối trong hệ nhị phân**.
- Ví dụ kinh điển trong Java:
  ```java
  double a = 0.1;
  double b = 0.2;
  System.out.println(a + b); // Kết quả: 0.30000000000000004
  ```

---

### Hậu quả trong tính toán chi phí API LLM quy mô tài chính:
1. **Thất thoát & Lệch sổ sách kế toán**: Khi hệ thống RikkeiPay xử lý 10,000,000 lượt gọi AI Agent mỗi ngày, sai số rác ở hàng thập phân thứ 16 (`0.00000000000000004`) khi tích lũy liên tục sẽ dẫn đến sai lệch hàng ngàn USD tiền thanh toán hóa đơn với OpenAI/Langfuse.
2. **Giải pháp với `BigDecimal`**:
   - `BigDecimal` lưu trữ số thập phân dưới dạng số nguyên không giới hạn độ dài (`unscaledValue`) kèm theo tỉ lệ (`scale`).
   - Luôn sử dụng String Constructor (`new BigDecimal("0.00015000")`) kết hợp `RoundingMode.HALF_UP` để đảm bảo độ chính xác tuyệt đối 100% không có sai số nhị phân.
