# Kịch bản lỗi: LazyInitializationException

## 1. Tình huống xảy ra lỗi
Hệ thống sẽ xảy ra lỗi `LazyInitializationException` khi chúng ta cố gắng truy cập vào một tập hợp (collection) hoặc một đối tượng có chế độ tải chậm (Lazy Loading) sau khi Session của Hibernate đã bị đóng.

**Kịch bản cụ thể trong bài tập này:**
- Thực thể `Prescription` có một danh sách `PrescriptionDetail` được đánh dấu là `fetch = FetchType.LAZY`.
- Trong lớp `Repository` hoặc `Service`, chúng ta mở Session, lấy đối tượng `Prescription`, sau đó đóng Session.
- Tại lớp `Controller` hoặc ngoài tầng `View` (Thymeleaf), chúng ta gọi `prescription.getDetails()` để hiển thị danh sách chi tiết đơn thuốc.
- Vì Session đã đóng, Hibernate không thể thực hiện truy vấn bổ sung để tải dữ liệu chi tiết này, dẫn đến lỗi.

## 2. Cách khắc phục

Có 3 cách phổ biến để khắc phục lỗi này:

### Cách 1: Sử dụng `JOIN FETCH` trong truy vấn HQL (Khuyên dùng)
Thay vì chỉ lấy `Prescription`, chúng ta yêu cầu Hibernate tải luôn các chi tiết liên quan trong cùng một câu lệnh SQL duy nhất.
```java
String hql = "FROM Prescription p JOIN FETCH p.details WHERE p.id = :id";
```

### Cách 2: Truy xuất dữ liệu ngay khi Session còn mở
Trong Service, sau khi lấy đối tượng, ta gọi phương thức kích hoạt tải dữ liệu:
```java
Prescription prescription = session.get(Prescription.class, id);
Hibernate.initialize(prescription.getDetails()); // Kích hoạt tải Lazy
```

### Cách 3: Cấu hình `OpenSessionInViewFilter` (Hoặc Interceptor)
Giữ Session mở cho đến khi View đã render xong. Tuy nhiên, cách này có thể gây ra các vấn đề về hiệu suất và quản lý tài nguyên nếu không cẩn thận.

### Cách 4: Chuyển sang `FetchType.EAGER`
Thay đổi cấu hình trong Entity:
```java
@OneToMany(fetch = FetchType.EAGER)
```
*Lưu ý: Cách này đơn giản nhưng không được khuyến khích cho các danh sách lớn vì sẽ luôn tải dữ liệu ngay cả khi không cần thiết.*
