
package com.mycompany.bloodbankdbms;

public class Donor {

    String id;
    String name;
    String username;
    String password;
    String age;
    String gender;
    String bloodGroup;
    String countryCode;
    String phone;
    String address;
    String houseRoad;
    String area;
    String city;
    String district;
    String postalCode;
    String country;
    String height;
    String weight;

    public Donor(String id, String name, String age,
                 String gender, String bloodGroup,
                 String phone, String address,
                 String height, String weight) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.address = address;
        this.height = height;
        this.weight = weight;
    }

    public Donor(String id, String name, String username,
                 String password, String age, String gender,
                 String bloodGroup, String countryCode,
                 String phone, String houseRoad, String area,
                 String city, String district, String postalCode,
                 String country, String height, String weight) {

        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.countryCode = countryCode;
        this.phone = phone;
        this.houseRoad = houseRoad;
        this.area = area;
        this.city = city;
        this.district = district;
        this.postalCode = postalCode;
        this.country = country;
        this.height = height;
        this.weight = weight;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getHouseRoad() {
        return houseRoad;
    }

    public String getArea() {
        return area;
    }

    public String getCity() {
        return city;
    }

    public String getDistrict() {
        return district;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    public String getHeight() {
        return height;
    }

    public String getWeight() {
        return weight;
    }
}
