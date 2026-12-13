package temp.td.back.repositories;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;

import java.math.BigDecimal;

public interface TruckDistributionRepository {
    Mono<Void> registerTruck(Truck truck);

    Mono<Void> registerCargo(Cargo cargo);

    Mono<Assignment> createAssignment(Assignment assignment);

    Mono<Truck> getLightestTruckForWeight(BigDecimal weight);

    Mono<Cargo> getHeaviestCargoForCapacity(BigDecimal capacity);

    Flux<Cargo> getFreeCargos();

    Flux<Truck> getFreeTrucks();

    Flux<Assignment> getAssignments();
}
