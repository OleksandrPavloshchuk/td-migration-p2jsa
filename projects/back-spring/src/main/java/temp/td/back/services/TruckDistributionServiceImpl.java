package temp.td.back.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;
import temp.td.back.events.input.CargoArrived;
import temp.td.back.events.input.TruckArrived;
import temp.td.back.events.output.*;
import temp.td.back.repositories.TruckDistributionRepository;

@Service
public class TruckDistributionServiceImpl implements TruckDistributionService {

    private final TruckDistributionRepository repository;

    @Autowired
    public TruckDistributionServiceImpl(TruckDistributionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<RegisterCargoResult> registerCargo(CargoArrived cargoArrived) {
        final Cargo cargo = cargoArrived.cargo();

        return repository
                .registerCargo(cargo)
                .then(repository.getLightestTruckForWeight(cargo.weight()))
                .flatMap(truck -> repository.createAssignment(new Assignment(truck, cargo)))
                .<RegisterCargoResult>map(AssignmentCreated::new)
                .switchIfEmpty(Mono.just(new CargoWaits(cargo)));
    }

    @Override
    public Mono<RegisterTruckResult> registerTruck(TruckArrived truckArrived) {
        final Truck truck = truckArrived.truck();

        return repository
                .registerTruck(truck)
                .then(repository.getHeaviestCargoForCapacity(truck.capacity()))
                .flatMap(cargo -> repository.createAssignment(new Assignment(truck, cargo)))
                .<RegisterTruckResult>map(AssignmentCreated::new)
                .switchIfEmpty(Mono.just(new TruckWaits(truck)));
    }

    @Override
    public Flux<Cargo> getFreeCargos() {
        return repository.getFreeCargos();
    }

    @Override
    public Flux<Truck> getFreeTrucks() {
        return repository.getFreeTrucks();
    }

    @Override
    public Flux<Assignment> getAssignments() {
        return repository.getAssignments();
    }
}