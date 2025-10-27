package com.example.demo;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class EncodePasswords {
    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println("Samba -> " + encoder.encode("Samba"));
        System.out.println("Alice -> " + encoder.encode("Alice"));
        System.out.println("Bob -> " + encoder.encode("Bob"));
    }
}
