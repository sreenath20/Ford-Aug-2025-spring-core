package com.demo.spring_core.xml_based;

public class Address {
    private Integer doorNo;
    private String City;

    public Address() {
    }

    public Address(Integer doorNo, String city) {
        this.doorNo = doorNo;
        City = city;
    }

    public Integer getDoorNo() {
        return doorNo;
    }

    public void setDoorNo(Integer doorNo) {
        this.doorNo = doorNo;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    @Override
    public String toString() {
        return "Address{" +
                "doorNo=" + doorNo +
                ", City='" + City + '\'' +
                '}';
    }
}
