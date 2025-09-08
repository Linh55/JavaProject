package service;

import exception.BirthdayException;
import exception.PhoneException;
import exception.EmailException;
import exception.FullNameException;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class Validator {
    public static void birthdayCheck(LocalDate birthday) throws BirthdayException{
        if (!Pattern.matches("^[0-9]{4}-[0-9]{2}-[0-9]{2}-$", birthday.toString())) {
            throw new BirthdayException("Invalid Birthday!");
        }
    }
    public static void phoneCheck(String phone) throws PhoneException{
        if (!Pattern.matches("^0\\d{9}$", phone)) {
            throw new PhoneException("Invalid Phone! Must be 10 digits starting with 0.");
        }
    }
    public static void emailCheck(String email) throws EmailException{
        if (!Pattern.matches("^[A-Za-z0-9]+@[A-Za-z0-9.-]+$", email)) {
            throw new EmailException("Invalid Email!");
        }
    }
    public static void fullNameCheck(String fullName) throws FullNameException{
        if (!Pattern.matches("^[A-Z][a-z]+(\\s[A-Z][a-z]+)+$", fullName)) {
            throw new FullNameException("Invalid Fullname! Must have at least 2 words with capitalized first letters.");
        }
    }
}

