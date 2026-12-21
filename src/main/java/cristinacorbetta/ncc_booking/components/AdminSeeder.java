package cristinacorbetta.ncc_booking.components;

import cristinacorbetta.ncc_booking.entities.Role;
import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements CommandLineRunner {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder bcrypt;

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (!usersRepository.existsByEmail(adminEmail)) {
            User admin = new User("Admin", "AMA", adminEmail, bcrypt.encode(adminPassword), null);
            admin.setRole(Role.ADMIN);
            usersRepository.save(admin);
            System.out.println("Default admin created: " + adminEmail);
        }
    }
}