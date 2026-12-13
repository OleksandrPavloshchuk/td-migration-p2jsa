package temp.td.back.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import temp.td.back.events.input.CargoArrived;
import temp.td.back.events.input.TruckArrived;
import temp.td.back.events.output.RegisterCargoResult;
import temp.td.back.events.output.RegisterTruckResult;
import temp.td.back.services.TruckDistributionService;

@RestController
@RequestMapping("/td")
public class TrucksDistributionController {

    private final TruckDistributionService truckDistributionService;

    @Autowired
    public TrucksDistributionController(TruckDistributionService truckDistributionService) {
        this.truckDistributionService = truckDistributionService;
    }

    // TODO unhappy path
    @PostMapping("/register/truck")
    public Mono<RegisterTruckResult> registerTruckResult(@RequestBody TruckArrived truckArrived) {
        return truckDistributionService.registerTruck(truckArrived);
    }

    // TODO unhappy path
    @PostMapping("/register/cargo")
    public Mono<RegisterCargoResult> registerCargoResult(@RequestBody CargoArrived cargoArrived) {
        return truckDistributionService.registerCargo(cargoArrived);
    }

}
