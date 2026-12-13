package temp.td.back.repositories;

import io.r2dbc.spi.Connection;
import org.jspecify.annotations.NonNull;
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
    public Mono<Void> createTruck(Truck truck) {
        final Function<Connection, Publisher<?>> insert = connection -> connection
                .createStatement("INSERT INTO trucks(name, capacity) VALUES (:name, :capacity)")
                .bind("name", truck.name())
                .bind("capacity", truck.capacity())
                .execute();
        return databaseClient
                .inConnection(connection -> doInTransaction(connection, insert))
                .then();
    }

    @Override
    public Mono<Void> createCargo(Cargo cargo) {
        final Function<Connection, Publisher<?>> insert = connection -> connection
                .createStatement("INSERT INTO cargos(name, weight) VALUES (:name, :weight)")
                .bind("name", cargo.name())
                .bind("weight", cargo.weight())
                .execute();
        return databaseClient
                .inConnection(connection -> doInTransaction(connection, insert))
                .then();
    }

    @Override
    public Mono<Void> createAssignment(Assignment assignment) {
        return null;
    }

    @Override
    public Mono<Truck> getLightestTruckForWeight(BigDecimal weight) {
        return null;
    }

    @Override
    public Mono<Cargo> getHeaviestCargoForCapacity(BigDecimal capacity) {
        return null;
    }

    private static Mono<Void> doInTransaction(
            Connection connection,
            Function<Connection, Publisher<?>> operation
    ) {
        return Mono.from(connection.beginTransaction())
                .thenMany(operation.apply(connection))
                .then(Mono.from(connection.commitTransaction()))
                .onErrorResume(err ->
                        Mono.from(connection.rollbackTransaction()).then(Mono.error(err)));
    }
}
