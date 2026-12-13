package temp.td.back.repositories;

import reactor.core.publisher.Mono;
import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;

import java.math.BigDecimal;

public interface TruckDistributionRepository {
    Mono<Void> createTruck(Truck truck);
    Mono<Void> createCargo(Cargo cargo);
    Mono<Void> createAssignment(Assignment assignment);
    Mono<Truck> getLightestTruckForWeight(BigDecimal weight);
    Mono<Cargo> getHeaviestCargoForCapacity(BigDecimal capacity);
}
