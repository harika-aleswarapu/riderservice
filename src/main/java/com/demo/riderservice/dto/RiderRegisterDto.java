package com.demo.riderservice.dto;

public class RiderRegisterDto {

    private String name;
    private long phone;
    private String mail;
    private String drivingLicenseNumber;

    public RiderRegisterDto() {
        super();
    }

    public RiderRegisterDto(String name, long phone, String mail, String drivingLicenseNumber) {
        super();
        this.name = name;
        this.phone = phone;
        this.mail = mail;
        this.drivingLicenseNumber = drivingLicenseNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getDrivingLicenseNumber() {
        return drivingLicenseNumber;
    }

    public void setDrivingLicenseNumber(String drivingLicenseNumber) {
        this.drivingLicenseNumber = drivingLicenseNumber;
    }
}
