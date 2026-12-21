package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.exceptions.BadRequestException;
import cristinacorbetta.ncc_booking.exceptions.NotFoundException;
import cristinacorbetta.ncc_booking.payloads.NewUserDTO;
import cristinacorbetta.ncc_booking.payloads.RoleUpdateDTO;
import cristinacorbetta.ncc_booking.payloads.UpdateUserDTO;
import cristinacorbetta.ncc_booking.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UsersService {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder bcrypt;

    public User save(NewUserDTO body) {
        if (usersRepository.existsByEmail(body.email())) {
            throw new BadRequestException("Email " + body.email() + " is already in use");
        }
        User newUser = new User(body.name(), body.surname(), body.email(),
                bcrypt.encode(body.password()), body.phone());
        return usersRepository.save(newUser);
    }

    public User findById(UUID id) {
        return usersRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public User findByEmail(String email) {
        return usersRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User with email " + email + " not found"));
    }
    public Page<User> findAll(int page, int size, String sortBy) {
        if (size > 50) size = 50;
        return usersRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    public User updateProfile(User currentUser, UpdateUserDTO body) {
        currentUser.setName(body.name());
        currentUser.setSurname(body.surname());
        currentUser.setPhone(body.phone());
        return usersRepository.save(currentUser);
    }

    public User updateRole(UUID userId, RoleUpdateDTO body) {
        User found = findById(userId);
        found.setRole(body.role());
        return usersRepository.save(found);
    }
}
