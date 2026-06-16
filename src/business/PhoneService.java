package business;

import exception.InvalidPhoneNumberLengthException;
import model.PhoneReport;
import java.util.ArrayList;

public class PhoneService {

    // Phuong thuc bat buoc theo yeu cau de bai
    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException {
        // 1. Kiem tra khoang trang (giu nguyen chuoi de check xem co khoang trang o giua khong)
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Khong duoc chua khoan trang");
        }

        // 2. Kiem tra do dai (phai dung 10 ky tu)
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Sai do dai (phai dung 10 so)");
        }

        // 3. Kiem tra ky tu khong hop le (chu cai hoac ky tu dac biet)
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new InvalidPhoneNumberLengthException("Chua ky tu khong hop le");
            }
        }
    }

    // Phuong thuc duyet va phan loai danh sach
    public PhoneReport processRawInput(String rawInput) {
        PhoneReport report = new PhoneReport();

        // Tach chuoi bang dau phay
        String[] tokens = rawInput.split(",");

        for (String token : tokens) {
            // Trim() khoang trang o 2 dau tao ra do dau phay (neu co)
            String phone = token.trim();

            try {
                // Goi ham kiem tra logic
                validatePhoneNumber(phone);
                report.addValid(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                // Bat ngoai le va ghi nhan ly do loi
                report.addInvalid(phone, e.getMessage());
            }
        }
        return report;
    }
}