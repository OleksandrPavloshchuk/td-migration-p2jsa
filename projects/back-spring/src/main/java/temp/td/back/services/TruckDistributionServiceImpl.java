package temp.td.back.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;
import temp.td.back.events.input.CargoArrived;
import temp.td.back.events.input.TruckArrived;
import temp.td.back.events.output.*;
import temp.td.back.repositories.TruckDistributionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TruckDistributionServiceImpl implements TruckDistributionService {

    private final TruckDistributionRepository repository;

    @Autowired
    public TruckDistributionServiceImpl(TruckDistributionRepository repository) {
        this.repository = repository;
    }

    @Override
    public RegisterCargoResult registerCargo(CargoArrived cargoArrived) {
        final Cargo cargo = cargoArrived.cargo();
        repository.registerCargo(cargo);
        final Optional<Truck> truckOpt = repository.getLightestTruckForWeight(cargo.weight());
        if (truckOpt.isPresent()) {
            final Assignment assignment = new Assignment(truckOpt.get(), cargo);
            repository.createAssignment(assignment);
            return new AssignmentCreated(assignment);
        } else {
            return new CargoWaits(cargo);
        }
    }

    @Override
    public RegisterTruckResult registerTruck(TruckArrived truckArrived) {
        final Truck truck = truckArrived.truck();
        repository.registerTruck(truck);
        final Optional<Cargo> cargoOpt = repository.getHeaviestCargoForCapacity(truck.capacity());
        if (cargoOpt.isPresent()) {
            final Assignment assignment = new Assignment(truck, cargoOpt.get());
            repository.createAssignment(assignment);
            return new AssignmentCreated(assignment);
        } else {
            return new TruckWaits(truck);
        }
    }

    @Override
    public List<Cargo> getFreeCargos() {
        return repository.getFreeCargos();
    }

    @Override
    public List<Truck> getFreeTrucks() {
        return repository.getFreeTrucks();
    }

    @Override
    public List<Assignment> getAssignments() {
        return repository.getAssignments();
    }
}