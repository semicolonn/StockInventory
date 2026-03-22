
package utils;

import java.sql.Blob;
import java.sql.Date;

public class employee_ {
    int empID;
    String Firstname;
    String Lastname;
    String email_address;
    String phone;
    String address;
    String tazkiraID;
    Double Salary;
    byte[] photo;
    String reponsibility;
    String department_id;

    public employee_(int empID, String Firstname, String Lastname, 
            String email_address, String phone, String address, 
            String tazkiraID, Double salary ,byte[] photo, String reponsibility, String department_id) {
        this.empID = empID;
        this.Firstname = Firstname;
        this.Lastname = Lastname;
        this.email_address = email_address;
        this.phone = phone;
        this.address = address;
        this.tazkiraID = tazkiraID;
        this.photo = photo;
        this.reponsibility = reponsibility;
        this.department_id = department_id;
    }

    employee_(int aInt, String string, Date date, int aInt0, double aDouble) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setSalary(Double Salary) {
        this.Salary = Salary;
    }

    public Double getSalary() {
        return Salary;
    }

    public void setEmpID(int empID) {
        this.empID = empID;
    }

    public void setFirstname(String Firstname) {
        this.Firstname = Firstname;
    }

    public void setLastname(String Lastname) {
        this.Lastname = Lastname;
    }

    public void setEmail_address(String email_address) {
        this.email_address = email_address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setTazkiraID(String tazkiraID) {
        this.tazkiraID = tazkiraID;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public void setReponsibility(String reponsibility) {
        this.reponsibility = reponsibility;
    }

    public void setDepartment_id(String department_id) {
        this.department_id = department_id;
    }

    public int getEmpID() {
        return empID;
    }

    public String getFirstname() {
        return Firstname;
    }

    public String getLastname() {
        return Lastname;
    }

    public String getEmail_address() {
        return email_address;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getTazkiraID() {
        return tazkiraID;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public String getReponsibility() {
        return reponsibility;
    }

    public String getDepartment_id() {
        return department_id;
    }




}
