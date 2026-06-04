# Phân tích bảo mật JWT - InsecureTokenService

## 1. Tổng quan vấn đề
Đoạn code InsecureTokenService tồn tại 2 lỗ hổng bảo mật nghiêm trọng:

- Hardcode secret key trong mã nguồn
- Thời gian sống Access Token quá dài (30 ngày)

Điều này làm hệ thống dễ bị tấn công và giả mạo token.

---

## 2. Lỗ hổng 1: HARDCODED_SECRET_KEY

### Vấn đề
```java
private static final String HARDCODED_SECRET_KEY = "ThisIsAVerySecretKeyButItsHardcodedAndTooShort";