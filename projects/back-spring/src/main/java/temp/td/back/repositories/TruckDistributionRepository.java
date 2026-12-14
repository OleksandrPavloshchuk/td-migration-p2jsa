package temp.td.back.repositories;

import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface TruckDistributionRepository {

    void registerTruck(Truck truck);

    void registerCargo(Cargo cargo);

    void createAssignment(Assignment assignment);

    Optional<Truck> getLightestTruckForWeight(BigDecimal weight);

    Optional<Cargo> getHeaviestCargoForCapacity(BigDecimal capacity);

    List<Cargo> getFreeCargos();

    List<Truck> getFreeTrucks();

    List<Assignment> getAssignments();
}
