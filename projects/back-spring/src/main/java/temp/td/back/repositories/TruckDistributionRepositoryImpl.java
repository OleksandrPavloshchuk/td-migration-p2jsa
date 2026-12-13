package temp.td.back.repositories;

import io.r2dbc.spi.Connection;
import io.r2dbc.spi.Row;
import org.reactivestreams.Publisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;

import java.math.BigDecimal;
import java.util.function.Function;

@Repository
public class TruckDistributionRepositoryImpl implements TruckDistributionRepository {

    private final DatabaseClient databaseClient;

    @Autowired
    public TruckDistributionRepositoryImpl(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    @Override
    public Mono<Void> registerTruck(Truck truck) {
        return executeInTransaction(connection -> connection
                .createStatement("INSERT INTO trucks(name, capacity) VALUES (:name, :capacity)")
                .bind("name", truck.name())
                .bind("capacity", truck.capacity())
                .execute());
    }

    @Override
    public Mono<Void> registerCargo(Cargo cargo) {
        return executeInTransaction(connection -> connection
                .createStatement("INSERT INTO cargos(name, weight) VALUES (:name, :weight)")
                .bind("name", cargo.name())
                .bind("weight", cargo.weight())
                .execute());
    }

    @Override
    public Mono<Assignment> createAssignment(Assignment assignment) {
        return executeInTransaction(connection -> connection
                .createStatement("INSERT INTO assignments(truck_name, cargo_name) VALUES (:truck, :cargo)")
                .bind("truck", assignment.truck().name())
                .bind("cargo", assignment.cargo().name())
                .execute())
                .then(Mono.just(assignment));
    }

    @Override
    public Mono<Truck> getLightestTruckForWeight(BigDecimal weight) {
        return databaseClient
                .sql(
                        " SELECT t.name AS name, t.capacity AS capacity FROM trucks AS t " +
                                " WHERE t.capacity >= :weight " +
                                " AND t.name NOT IN (SELECT a.truck_name FROM assignments AS a) " +
                                " ORDER BY t.capacity " +
                                " LIMIT 1 "
                )
                .bind("weight", weight)
                .map((row, _) -> createTruckFromRow(row))
                .first();
    }

    @Override
    public Mono<Cargo> getHeaviestCargoForCapacity(BigDecimal capacity) {
        return databaseClient
                .sql(
                        " SELECT c.name AS name, c.weight AS weight FROM cargos AS c " +
                                " WHERE c.weight <= :capacity " +
                                " AND c.name NOT IN (SELECT a.cargo_name FROM assignments AS a) " +
                                " ORDER BY c.weight DESC " +
                                " LIMIT 1 "
                )
                .bind("capacity", capacity)
                .map((row, _) -> createCargoFromRow(row))
                .first();
    }

/*
    @Override
    public Flux<Truck> getUnassignedTrucks() {
        return databaseClient.sql(
                        "select name, capacity from trucks where name not in (select truck_name from assignments)"
                )
                .map((row, metadata) -> createTruckFromRow(row))
                .all();
    }

 */

    private Mono<Void> executeInTransaction(
            Function<Connection, Publisher<?>> operation
    ) {
        return databaseClient
                .inConnection(connection -> executeInTransaction(connection, operation))
                .then();
    }

    private static Mono<Void> executeInTransaction(
            Connection connection,
            Function<Connection, Publisher<?>> operation
    ) {
        return Mono.from(connection.beginTransaction())
                .thenMany(operation.apply(connection))
                .then(Mono.from(connection.commitTransaction()))
                .onErrorResume(err ->
                        Mono.from(connection.rollbackTransaction()).then(Mono.error(err)));
    }

    private static Truck createTruckFromRow(Row row) {
        return new Truck(
                row.get("name", String.class),
                row.get("capacity", BigDecimal.class)
        );
    }

    private static Cargo createCargoFromRow(Row row) {
        return new Cargo(
                row.get("name", String.class),
                row.get("weight", BigDecimal.class)
        );
    }

}
