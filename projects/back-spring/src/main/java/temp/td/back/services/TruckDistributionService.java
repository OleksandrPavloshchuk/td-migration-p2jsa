package temp.td.back.services;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;
import temp.td.back.events.input.CargoArrived;
import temp.td.back.events.input.TruckArrived;
import temp.td.back.events.output.RegisterCargoResult;
import temp.td.back.events.output.RegisterTruckResult;

public interface TruckDistributionService {
    Mono<RegisterCargoResult> registerCargo(CargoArrived cargoArrived);

    Mono<RegisterTruckResult> registerTruck(TruckArrived truckArrived);

    Flux<Cargo> getFreeCargos();

    Flux<Truck> getFreeTrucks();

    Flux<Assignment> getAssignments();
}
