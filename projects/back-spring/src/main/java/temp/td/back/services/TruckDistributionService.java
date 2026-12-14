package temp.td.back.services;

import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;
import temp.td.back.events.input.CargoArrived;
import temp.td.back.events.input.TruckArrived;
import temp.td.back.events.output.RegisterCargoResult;
import temp.td.back.events.output.RegisterTruckResult;

import java.util.List;

public interface TruckDistributionService {

    RegisterCargoResult registerCargo(CargoArrived cargoArrived);

    RegisterTruckResult registerTruck(TruckArrived truckArrived);

    List<Cargo> getFreeCargos();

    List<Truck> getFreeTrucks();

    List<Assignment> getAssignments();
}
