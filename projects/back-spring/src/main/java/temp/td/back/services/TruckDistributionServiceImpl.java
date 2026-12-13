package temp.td.back.services;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;
import temp.td.back.events.input.CargoArrived;
import temp.td.back.events.input.TruckArrived;
import temp.td.back.events.output.CargoWaits;
import temp.td.back.events.output.RegisterCargoResult;
import temp.td.back.events.output.RegisterTruckResult;
import temp.td.back.events.output.TruckWaits;

@Service
public class TruckDistributionServiceImpl implements TruckDistributionService {

    // TODO use repository

    @Override
    public Mono<RegisterCargoResult> registerCargo(CargoArrived cargoArrived) {
        final Cargo cargo = cargoArrived.cargo();
        // TODO
        final CargoWaits cargoWaits = new CargoWaits(cargo);
        return Mono.just(cargoWaits);
    }

    @Override
    public Mono<RegisterTruckResult> registerTruck(TruckArrived truckArrived) {
        final Truck truck = truckArrived.truck();
        // TODO
        final TruckWaits truckWaits = new TruckWaits(truck);
        return Mono.just(truckWaits);
    }
}
