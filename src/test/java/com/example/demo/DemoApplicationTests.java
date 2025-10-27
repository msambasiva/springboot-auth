package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

    @Autowired
    PasswordEncoder encoder;

    @PostConstruct
    public void testBCrypt() {
        String hash = "$2a$10$GkDQeb9sdSViS0RV0js8v.UbPlPhn31z0vvViY32k6YesL0o7TJ6C";
        System.out.println("Matches? " + encoder.matches("Samba", hash));
    }

}
