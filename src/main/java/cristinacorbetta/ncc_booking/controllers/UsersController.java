package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.payloads.RoleUpdateDTO;
import cristinacorbetta.ncc_booking.payloads.UpdateUserDTO;
import cristinacorbetta.ncc_booking.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UsersService usersService;

    // ----- Logged user (any role) -----

    // GET /users/me
    @GetMapping("/me")
    public User getMyProfile(@AuthenticationPrincipal User currentUser) {
        return currentUser;
    }

    // PUT /users/me
    @PutMapping("/me")
    public User updateMyProfile(@AuthenticationPrincipal User currentUser,
                                @RequestBody @Validated UpdateUserDTO body) {
        return usersService.updateProfile(currentUser, body);
    }

    // PATCH /users/me/avatar  (form-data, key: "avatar")
    @PatchMapping("/me/avatar")
    public User uploadAvatar(@AuthenticationPrincipal User currentUser,
                             @RequestParam("avatar") MultipartFile file) {
        return usersService.uploadAvatar(currentUser, file);
    }

    // ----- Admin only -----

    // GET /users?page=0&size=10&sortBy=surname
    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public Page<User> getAll(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(defaultValue = "surname") String sortBy) {
        return usersService.findAll(page, size, sortBy);
    }

    // GET /users/{userId}
    @GetMapping("/{userId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public User getById(@PathVariable UUID userId) {
        return usersService.findById(userId);
    }

    // PATCH /users/{userId}/role
    @PatchMapping("/{userId}/role")
    @PreAuthorize("hasAuthority('ADMIN')")
    public User updateRole(@PathVariable UUID userId, @RequestBody @Validated RoleUpdateDTO body) {
        return usersService.updateRole(userId, body);
    }
}