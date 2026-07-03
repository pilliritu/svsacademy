package com.svsacademy.config;

import com.svsacademy.model.Admin;
import com.svsacademy.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.seed-email}")
    private String seedEmail;

    @Value("${app.admin.seed-password}")
    private String seedPassword;

    public DataSeeder(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (adminRepository.count() == 0) {
            Admin admin = new Admin();
            admin.setEmail(seedEmail);
            admin.setPassword(passwordEncoder.encode(seedPassword));
            admin.setName("Admin");
            adminRepository.save(admin);
            System.out.println("============================================================");
            System.out.println(" Seeded default admin account:");
            System.out.println("   email:    " + seedEmail);
            System.out.println("   password: " + seedPassword);
            System.out.println(" CHANGE THIS PASSWORD after first login.");
            System.out.println("============================================================");
        }
    }
}
