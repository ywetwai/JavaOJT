package com.bib.ojt;

import com.bib.ojt.system.persistence.dao.role.RoleRepository;
import com.bib.ojt.system.persistence.dao.user.UserRepository;
import com.bib.ojt.system.persistence.entity.Role;
import com.bib.ojt.system.persistence.entity.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Set;

@SpringBootApplication
public class OjtApplication {

    public static void main(String[] args) {
        SpringApplication.run(OjtApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               RoleRepository roleRepository,
                               BCryptPasswordEncoder encoder) {
        return args -> {
            if (roleRepository.findAll().isEmpty()) {
                Role adminRole = roleRepository.save(new Role("ADMIN"));
                Role userRole = roleRepository.save(new Role("USER"));

                userRepository.save(new User("admin", encoder.encode("admin123"), Set.of(adminRole)));
                userRepository.save(new User("user", encoder.encode("user123"), Set.of(userRole)));


            }
        };
    }
}
