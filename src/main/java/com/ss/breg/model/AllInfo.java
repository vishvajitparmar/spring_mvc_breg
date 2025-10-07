package com.ss.breg.model;

public class AllInfo {
    private String fname, mname, lname, gender;
    private String address, city, state, country, phone;
    private String bname, accnum, ssn;

    public AllInfo() {}

    // All-args constructor
    public AllInfo(String fname, String mname, String lname, String gender,
                   String address, String city, String state, String country,
                   String phone, String bname, String accnum, String ssn) {
        this.fname = fname; this.mname = mname; this.lname = lname;
        this.gender = gender; this.address = address; this.city = city;
        this.state = state; this.country = country; this.phone = phone;
        this.bname = bname; this.accnum = accnum; this.ssn = ssn;
    }

    // Getters and Setters (IDE generate)
    public String getFname() { return fname; }
    public void setFname(String fname) { this.fname = fname; }
    public String getMname() { return mname; }
    public void setMname(String mname) { this.mname = mname; }
    public String getLname() { return lname; }
    public void setLname(String lname) { this.lname = lname; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getBname() { return bname; }
    public void setBname(String bname) { this.bname = bname; }
    public String getAccnum() { return accnum; }
    public void setAccnum(String accnum) { this.accnum = accnum; }
    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }
}
