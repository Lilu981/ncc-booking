package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.entities.DriverProfile;
import cristinacorbetta.ncc_booking.entities.Role;
import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.exceptions.BadRequestException;
import cristinacorbetta.ncc_booking.exceptions.NotFoundException;
import cristinacorbetta.ncc_booking.payloads.NewDriverProfileDTO;
import cristinacorbetta.ncc_booking.repositories.DriverProfilesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DriverProfilesService {

    @Autowired
    private DriverProfilesRepository driverProfilesRepository;

    @Autowired
    private UsersService usersService;

    public DriverProfile create(UUID userId, NewDriverProfileDTO body) {
        User user = usersService.findById(userId);
        if (user.getRole() != Role.DRIVER) {
            throw new BadRequestException("User " + userId + " is not a driver");
        }
        if (driverProfilesRepository.existsByUser(user)) {
            throw new BadRequestException("This driver already has a profile");
        }
        if (driverProfilesRepository.existsByLicenseNumber(body.licenseNumber())) {
            throw new BadRequestException("License number " + body.licenseNumber() + " is already registered");
        }
        DriverProfile profile = new DriverProfile(body.licenseNumber(), body.licenseExpiry(), body.kbNumber(), user);
        return driverProfilesRepository.save(profile);
    }

    public List<DriverProfile> findAll() {
        return driverProfilesRepository.findAll();
    }

    public DriverProfile findByUser(User user) {
        return driverProfilesRepository.findByUser(user)
                .orElseThrow(() -> new NotFoundException("Driver profile not found"));
    }
}