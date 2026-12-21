package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.entities.Vehicle;
import cristinacorbetta.ncc_booking.exceptions.BadRequestException;
import cristinacorbetta.ncc_booking.exceptions.NotFoundException;
import cristinacorbetta.ncc_booking.payloads.NewVehicleDTO;
import cristinacorbetta.ncc_booking.repositories.VehiclesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class VehiclesService {

    @Autowired
    private VehiclesRepository vehiclesRepository;

    public Vehicle save(NewVehicleDTO body) {
        if (vehiclesRepository.existsByPlate(body.plate())) {
            throw new BadRequestException("Plate " + body.plate() + " is already registered");
        }
        Vehicle newVehicle = new Vehicle(body.plate(), body.brand(), body.model(), body.category(),
                body.maxPassengers(), body.pricePerKm(), body.pricePerHour());
        return vehiclesRepository.save(newVehicle);
    }

    public Page<Vehicle> findAll(int page, int size, String sortBy) {
        if (size > 50) size = 50;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return vehiclesRepository.findAll(pageable);
    }

    public Vehicle findById(UUID id) {
        return vehiclesRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public Vehicle findByIdAndUpdate(UUID id, NewVehicleDTO body) {
        Vehicle found = findById(id);
        if (!found.getPlate().equals(body.plate()) && vehiclesRepository.existsByPlate(body.plate())) {
            throw new BadRequestException("Plate " + body.plate() + " is already registered");
        }
        found.setPlate(body.plate());
        found.setBrand(body.brand());
        found.setModel(body.model());
        found.setCategory(body.category());
        found.setMaxPassengers(body.maxPassengers());
        found.setPricePerKm(body.pricePerKm());
        found.setPricePerHour(body.pricePerHour());
        return vehiclesRepository.save(found);
    }

    public void findByIdAndDelete(UUID id) {
        Vehicle found = findById(id);
        vehiclesRepository.delete(found);
    }

    public List<Vehicle> findByCapacity(int passengers) {
        return vehiclesRepository.findByMaxPassengersGreaterThanEqualOrderByPricePerKmAsc(passengers);
    }
}