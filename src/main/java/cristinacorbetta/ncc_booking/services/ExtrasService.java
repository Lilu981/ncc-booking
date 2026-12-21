package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.entities.Extra;
import cristinacorbetta.ncc_booking.exceptions.BadRequestException;
import cristinacorbetta.ncc_booking.exceptions.NotFoundException;
import cristinacorbetta.ncc_booking.payloads.NewExtraDTO;
import cristinacorbetta.ncc_booking.repositories.ExtrasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ExtrasService {

    @Autowired
    private ExtrasRepository extrasRepository;

    public Extra save(NewExtraDTO body) {
        if (extrasRepository.existsByName(body.name())) {
            throw new BadRequestException("Extra " + body.name() + " already exists");
        }
        return extrasRepository.save(new Extra(body.name(), body.price()));
    }

    public List<Extra> findAll() {
        return extrasRepository.findAll();
    }

    public Extra findById(UUID id) {
        return extrasRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public Extra findByIdAndUpdate(UUID id, NewExtraDTO body) {
        Extra found = findById(id);
        if (!found.getName().equals(body.name()) && extrasRepository.existsByName(body.name())) {
            throw new BadRequestException("Extra " + body.name() + " already exists");
        }
        found.setName(body.name());
        found.setPrice(body.price());
        return extrasRepository.save(found);
    }

    public void findByIdAndDelete(UUID id) {
        extrasRepository.delete(findById(id));
    }
}
