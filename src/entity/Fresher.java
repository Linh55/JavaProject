package entity;

import java.util.List;
import java.time.LocalDate;

public class Fresher extends Employee {
    LocalDate graduationDate;
    String graduationRank;
    String education;

    public Fresher(){}

    public Fresher(String id, String fullName, LocalDate birthday, String phone, String email, List<Certificate> certificates, LocalDate graduationDate, String graduationRank, String education){
        super(id,fullName,birthday,phone,email, certificates);
        this.graduationDate = graduationDate;
        this.graduationRank = graduationRank;
        this.education = education;
    }

    @Override
    public String showInfo(){
        return String.format("Fullname: %s - ID: %s\n Birthday: %s\nPhone: %s\nEmail: %s\nType: Fresher\nGraduation_date: %s\nGraduation_rank: %s\nEducation: %s\n", getFullName(), getId(), getBirthday(), getPhone(), getEmail(), graduationDate, graduationRank, education);
    }
}
