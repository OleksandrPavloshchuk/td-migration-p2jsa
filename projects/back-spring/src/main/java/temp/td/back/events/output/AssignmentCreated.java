package temp.td.back.events.output;

import temp.td.back.dtos.Assignment;

public record AssignmentCreated(Assignment assignment)
        implements RegisterCargoResult, RegisterTruckResult
{
}
