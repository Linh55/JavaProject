package entity;

import java.util.List;
import java.time.LocalDate;

public class Intern extends Employee{
    String major;
    String semester;
    String university;

    public Intern(){}

    public Intern(String id, String fullName, LocalDate birthday, String phone, String email, List<Certificate> certificates, String major, String semester, String university) {
        super(id, fullName, birthday, phone, email, certificates);
        this.major = major;
        this.semester = semester;
        this.university = university;
    }

    @Override
    public String showInfo(){
        return String.format("Fullname: %s - ID: %s\n Birthday: %s\nPhone: %s\nEmail: %s\nType: Intern\nMajor: %s\nSemester: $s\nUniversity: %s\n",getFullName(), getId(), getBirthday(), getPhone(), getEmail(), major, semester, university);
    }
}

