package temp.td.back.services;

import reactor.core.publisher.Mono;
import temp.td.back.events.input.CargoArrived;
import temp.td.back.events.input.TruckArrived;
import temp.td.back.events.output.RegisterCargoResult;
import temp.td.back.events.output.RegisterTruckResult;

public interface TruckDistributionService {
    Mono<RegisterCargoResult> registerCargo(CargoArrived cargoArrived);
    Mono<RegisterTruckResult> registerTruck(TruckArrived truckArrived);
}
