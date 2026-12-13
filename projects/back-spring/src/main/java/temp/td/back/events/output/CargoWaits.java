package temp.td.back.events.output;

import temp.td.back.dtos.Cargo;

public record CargoWaits(Cargo cargo) implements RegisterCargoResult {
}
