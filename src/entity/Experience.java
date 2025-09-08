package entity;

import java.util.List;
import java.time.LocalDate;

public class Experience extends Employee {
    int expInYear;
    String proSkill;

    public Experience() {
    }

    public Experience(String id, String fullName, LocalDate birthday, String phone, String email, List<Certificate> certificates, int expInYear, String proSkill){
        super(id,fullName,birthday,phone,email,certificates);
        this.expInYear = expInYear;
        this.proSkill = proSkill;
    }

    @Override
    public String showInfo(){
        return String.format("Fullname: %s - ID: %s\n Birthday: %s\nPhone: %s\nEmail: %s\nType: Experience\nExperience in year: %d\nProfessional skill: %s\n", getFullName(), getId(), getBirthday(), getPhone(), getEmail(), expInYear, proSkill);
    }
}


