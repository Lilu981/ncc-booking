package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.exceptions.NotFoundException;
import cristinacorbetta.ncc_booking.exceptions.UnauthorizedException;
import cristinacorbetta.ncc_booking.payloads.LoginDTO;
import cristinacorbetta.ncc_booking.tools.JWTTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UsersService usersService;

    @Autowired
    private JWTTools jwtTools;

    @Autowired
    private PasswordEncoder bcrypt;

    public String checkCredentialsAndGenerateToken(LoginDTO body) {
        User found;
        try {
            found = usersService.findByEmail(body.email());
        } catch (NotFoundException ex) {
            throw new UnauthorizedException("Invalid credentials");
        }
        if (!bcrypt.matches(body.password(), found.getPassword())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        return jwtTools.createToken(found);
    }
}