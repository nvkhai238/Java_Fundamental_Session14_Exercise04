package model;

import java.util.ArrayList;

public class PhoneReport {
    private final ArrayList<String> validPhones;
    private final ArrayList<String> invalidPhones; // Luu chuoi dang: "SDT : Ly do loi"

    public PhoneReport() {
        this.validPhones = new ArrayList<>();
        this.invalidPhones = new ArrayList<>();
    }

    public ArrayList<String> getValidPhones() {
        return validPhones;
    }

    public ArrayList<String> getInvalidPhones() {
        return invalidPhones;
    }

    public void addValid(String phone) {
        this.validPhones.add(phone);
    }

    public void addInvalid(String phone, String reason) {
        this.invalidPhones.add(phone + " : " + reason);
    }
}