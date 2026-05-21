Vi phạm nguyên tắc Single Responsibility Principle (SRP) - Nguyên tắc đơn nhiệm
Định nghĩa: Một lớp hoặc một phương thức chỉ nên giữ một trách nhiệm duy nhất, nghĩa là nó chỉ nên có một lý do duy nhất để thay đổi.
Phân tích hiện trạng: * Hàm processPayment sinh ra với nhiệm vụ cốt lõi (Business Logic) là xử lý thanh toán cho tài khoản ngân hàng.
Tuy nhiên, hiện tại hàm này đang phải gánh thêm trách nhiệm đo đạc và ghi log thời gian hệ thống (Infrastructure Logic).