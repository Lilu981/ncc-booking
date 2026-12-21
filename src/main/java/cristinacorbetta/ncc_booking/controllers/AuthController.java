package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.payloads.LoginDTO;
import cristinacorbetta.ncc_booking.payloads.LoginResponseDTO;
import cristinacorbetta.ncc_booking.payloads.NewUserDTO;
import cristinacorbetta.ncc_booking.services.AuthService;
import cristinacorbetta.ncc_booking.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsersService usersService;

    @Autowired
    private AuthService authService;

    // POST /auth/register
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public User register(@RequestBody @Validated NewUserDTO body) {
        return usersService.save(body);
    }

    // POST /auth/login
    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody @Validated LoginDTO body) {
        return new LoginResponseDTO(authService.checkCredentialsAndGenerateToken(body));
    }
}
