package presentation;

import business.PhoneService;
import model.PhoneReport;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PhoneService service = new PhoneService();

        System.out.println("Nhap chuoi cac so dien thoai (cach nhau bang dau phay):");
        String input = scanner.nextLine();

        // Xu ly du lieu qua tang Business
        PhoneReport report = service.processRawInput(input);

        // In ket qua ra man hinh
        System.out.println("\nSo dien thoai hop le:");
        for (String valid : report.getValidPhones()) {
            System.out.println("- " + valid);
        }

        System.out.println("\nSo dien thoai khong hop le:");
        for (String invalid : report.getInvalidPhones()) {
            System.out.println("- " + invalid);
        }

        scanner.close();
    }
}