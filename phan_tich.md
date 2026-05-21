## 1. Input / Output

### Input

* `withdraw(double amount, String otp)`

    * `amount`: số tiền cần rút.
    * `otp`: mã OTP xác thực giao dịch.

* `transfer(String toUser, double amount, String otp)`

    * `toUser`: tài khoản nhận tiền.
    * `amount`: số tiền chuyển.
    * `otp`: mã OTP xác thực giao dịch.

### Output

* OTP hợp lệ → thực hiện giao dịch thành công.
* OTP sai, rỗng (`""`) hoặc `null` → ném ngoại lệ và từ chối giao dịch.
* `getBalance()` không yêu cầu OTP nên được thực thi bình thường.

### 2. Tại sao dùng Custom Annotation tối ưu hơn Pointcut theo tên hàm?

#### Nhược điểm của Pointcut theo tên hàm

Ví dụ:

```java
@Before("execution(* *.withdraw(..)) || execution(* *.transfer(..))")
```

* Phụ thuộc vào tên phương thức.
* Nếu đổi tên hàm (`withdrawMoney`, `sendMoney`) phải sửa Aspect.
* Khi có giao dịch mới cần OTP, developer dễ quên cập nhật Pointcut.
* Khó bảo trì khi số lượng phương thức tăng.

#### Ưu điểm của Custom Annotation

Ví dụ:

```java
@RequiresOTP
public String withdraw(...)
```

* Thể hiện rõ nghiệp vụ: phương thức này bắt buộc OTP.
* Không phụ thuộc tên hàm.
* Thêm giao dịch mới chỉ cần gắn `@RequiresOTP`.
* Dễ mở rộng và bảo trì.
* Tách biệt hoàn toàn logic bảo mật khỏi logic nghiệp vụ.