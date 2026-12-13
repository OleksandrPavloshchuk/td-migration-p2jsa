package temp.td.back.events.output;

import temp.td.back.dtos.Truck;

public record TruckWaits(Truck truck) implements RegisterTruckResult {
}
