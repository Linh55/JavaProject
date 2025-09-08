package UI;

import entity.*;
import exception.BirthdayException;
import exception.EmailException;
import exception.FullNameException;
import exception.PhoneException;
import service.Manage;
import service.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;


public class UIManager {
    private Manage m = new Manage();

    /*
    @param type
    @return Employee
    type = 0 -> Experience
    type = 1 -> Fresher
    type = 2 -> Intern
     */
    public void insert(int type){
        Employee employee = null;
        if (type == 0) employee = insertExperience();
        if (type == 1) employee = insertFresher();
        if (type == 2) employee = insertIntern();

        try {
            checkData(employee);
        } catch (BirthdayException e) {
            //insert => insert(type)
            insert(type);
        } catch (PhoneException e) {
            insert(type);
        } catch (EmailException e) {
            insert(type);
        } catch (FullNameException e) {
            insert(type);
        }

        this.m.addEmployee(employee);
    }

    private LocalDate inputBirthday(){
        Scanner sc = ScannerFactory.getScanner();
        while(true){
            try {
                System.out.print("Input Birthday (yyyy-mm-dd): ");
                String birthday = sc.nextLine();
                return LocalDate.parse(birthday);
            } catch (Exception e) {
                System.out.print("Invalid birthday!");
            }
        }
    }

    private List<Certificate> inputCertificates(){
        Scanner sc = ScannerFactory.getScanner();
        List<Certificate> certificates = new ArrayList<>();

        System.out.print("Input the number of certifications: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++){
            System.out.println(String.format("%d-th certification:",i+1));
            System.out.print("Input ID: ");
            String id = sc.nextLine();
            System.out.print("Input name: ");
            String name = sc.nextLine();
            System.out.print("Input rank: ");
            String rank = sc.nextLine();
            System.out.print("Input date: ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            Certificate certificate = new Certificate(id, name, rank, date);
            certificates.add(certificate);
        }

        return certificates;
    }
    private Experience insertExperience(){

        Scanner sc = ScannerFactory.getScanner();

        System.out.print("Input ID: ");
        String id = sc.nextLine();
        System.out.print("Input name: ");
        String name = sc.nextLine();
        System.out.print("Input Phone: ");
        String phone = sc.nextLine();
        System.out.print("Input Email: ");
        String email = sc.nextLine();
        System.out.print("Input years of experience: ");
        int expInYear = sc.nextInt();
        System.out.print("Input professional skill: ");
        String proSkill = sc.nextLine();

        LocalDate birthday = inputBirthday();

        List<Certificate> certificates = inputCertificates();

        Experience experience = new Experience(id, name, birthday, phone, email, certificates, expInYear, proSkill);
        return experience;
    }

    private Fresher insertFresher(){

        Scanner sc = ScannerFactory.getScanner();

        System.out.print("Input ID: ");
        String id = sc.nextLine();
        System.out.print("Input name: ");
        String name = sc.nextLine();
        System.out.print("Input Phone: ");
        String phone = sc.nextLine();
        System.out.print("Input Email: ");
        String email = sc.nextLine();
        System.out.print("Input date of graduation: ");
        LocalDate graduationDate = LocalDate.parse(sc.nextLine());
        System.out.print("Input rank of graduation: ");
        String graduationRank = sc.nextLine();
        System.out.print("Input education: ");
        String education = sc.nextLine();

        List<Certificate> certificates = inputCertificates();
        LocalDate birthday = inputBirthday();

        Fresher fresher = new Fresher(id, name, birthday, phone, email, certificates, graduationDate, graduationRank, education);

        return fresher;
    }

    private Intern insertIntern(){

        Scanner sc = ScannerFactory.getScanner();

        System.out.print("Input ID: ");
        String id = sc.nextLine();
        System.out.print("Input name: ");
        String name = sc.nextLine();
        System.out.print("Input Phone: ");
        String phone = sc.nextLine();
        System.out.print("Input Email: ");
        String email = sc.nextLine();
        System.out.print("Input majors: ");
        String majors = sc.nextLine();
        System.out.print("Input semester: ");
        String semester = sc.nextLine();
        System.out.print("Input university: ");
        String university = sc.nextLine();

        List<Certificate> certificates = inputCertificates();
        LocalDate birthday = inputBirthday();

        Intern intern = new Intern(id, name, birthday, phone, email, certificates, majors, semester, university);

        return intern;
    }

    private void checkData(Employee employee) throws BirthdayException, PhoneException, EmailException, FullNameException {
        Validator.birthdayCheck(employee.getBirthday());
        Validator.phoneCheck(employee.getPhone());
        Validator.emailCheck(employee.getEmail());
        Validator.fullNameCheck(employee.getFullName());
    }

    public void update() {
        System.out.print("Input ID to update: ");
        String id = ScannerFactory.getScanner().nextLine();
        Employee employee = this.m.findById(id);

        //TODO
    }

    public void delete() {
        System.out.print("Input ID to deleet: ");
        String id = ScannerFactory.getScanner().nextLine();
        this.m.deleteById(id);
    }

    public void showAllEmployee() {
        this.m.findAll().forEach(Employee::showInfo);
    }

    public Employee findById(String id){
        return this.m.findById(id);
    }
}
