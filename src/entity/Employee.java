package entity;

import java.util.List;
import java.time.LocalDate;

abstract public class Employee{
    protected String id;
    protected String fullName;
    protected LocalDate birthday;
    protected String phone;
    protected String email;
    public static int employeeCount = 0;
    protected List<Certificate> certificates;

    public Employee() {}

    public Employee(String id,String fullName,LocalDate birthday,String phone,String email, List<Certificate> certificates){
        this.id = id;
        this.fullName = fullName;
        this.birthday = birthday;
        this.phone = phone;
        this.email = email;
        this.employeeCount = employeeCount;
        this.certificates = certificates;
    }
    public String getId(){
        return id;
    }
    public String getFullName(){
        return fullName;
    }
    public LocalDate getBirthday(){
        return birthday;
    }
    public String getPhone(){
        return phone;
    }
    public String getEmail(){
        return email;
    }
    public List<Certificate> getCertificates(){
        return certificates;
    }
    public abstract String showInfo();
}