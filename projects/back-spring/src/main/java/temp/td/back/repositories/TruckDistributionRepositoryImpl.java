package temp.td.back.repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import temp.td.back.dtos.Assignment;
import temp.td.back.dtos.Cargo;
import temp.td.back.dtos.Truck;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class TruckDistributionRepositoryImpl implements TruckDistributionRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public TruckDistributionRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void registerTruck(Truck truck) {
        jdbcTemplate.update(
                "INSERT INTO trucks(name, capacity) VALUES (?, ?)",
                truck.name(),
                truck.capacity()
        );
    }

    @Override
    public void registerCargo(Cargo cargo) {
        jdbcTemplate.update(
                "INSERT INTO cargos(name, weight) VALUES (?, ?)",
                cargo.name(),
                cargo.weight()
        );
    }

    @Override
    public void createAssignment(Assignment assignment) {
        jdbcTemplate.update(
                "INSERT INTO assignments(truck_name, cargo_name) VALUES (?, ?)",
                assignment.truck().name(),
                assignment.cargo().name()
        );
    }

    @Override
    public Optional<Truck> getLightestTruckForWeight(BigDecimal weight) {
        final List<Truck> list = jdbcTemplate.query(" SELECT t.name AS name, t.capacity AS capacity FROM trucks AS t " +
                        " WHERE t.capacity >= ? " +
                        " AND t.name NOT IN (SELECT a.truck_name FROM assignments AS a) " +
                        " ORDER BY t.capacity " +
                        " LIMIT 1 ",
                (rs, _) -> createTruckFromRow(rs),
                weight
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.getFirst());
    }

    @Override
    public Optional<Cargo> getHeaviestCargoForCapacity(BigDecimal capacity) {
        final List<Cargo> list = jdbcTemplate.query(" SELECT c.name AS name, c.weight AS weight FROM cargos AS c " +
                        " WHERE c.weight <= ? " +
                        " AND c.name NOT IN (SELECT a.cargo_name FROM assignments AS a) " +
                        " ORDER BY c.weight DESC " +
                        " LIMIT 1 ",
                (rs, _) -> createCargoFromRow(rs),
                capacity
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.getFirst());
    }

    @Override
    public List<Cargo> getFreeCargos() {
        return jdbcTemplate.query(" SELECT name, weight FROM cargos " +
                        " WHERE name NOT IN (SELECT cargo_name FROM assignments) " +
                        " ORDER BY name",
                (rs, _) -> createCargoFromRow(rs)
        );
    }

    @Override
    public List<Truck> getFreeTrucks() {
        return jdbcTemplate.query(" SELECT name, capacity FROM trucks " +
                        " WHERE name NOT IN (SELECT truck_name FROM assignments) " +
                        " ORDER BY name",
                (rs, _) -> createTruckFromRow(rs)
        );
    }

    @Override
    public List<Assignment> getAssignments() {
        return jdbcTemplate.query(" SELECT " +
                        " a.truck_name AS truck_name, t.capacity AS capacity, " +
                        " a.cargo_name AS cargo_name, c.weight AS weight " +
                        " FROM assignments AS a " +
                        " LEFT OUTER JOIN trucks AS t ON t.name=a.truck_name " +
                        " LEFT OUTER JOIN cargos AS c ON c.name=a.cargo_name " +
                        " ORDER BY a.truck_name, a.cargo_name ",
                (rs, _) -> new Assignment(
                        new Truck(
                                rs.getString("truck_name"),
                                rs.getBigDecimal("capacity")),
                        new Cargo(
                                rs.getString("cargo_name"),
                                rs.getBigDecimal("weight"))
                )
        );
    }

    private static Truck createTruckFromRow(ResultSet row) throws SQLException {
        return new Truck(
                row.getString("name"),
                row.getBigDecimal("capacity")
        );
    }

    private static Cargo createCargoFromRow(ResultSet row) throws SQLException {
        return new Cargo(
                row.getString("name"),
                row.getBigDecimal("weight")
        );
    }
}
