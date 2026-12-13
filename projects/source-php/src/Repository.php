<?php

class Repository
{
    public function __construct(
        private readonly PDO $connection
    )
    {
    }

    public function createTruck(TruckArrived $truckArrived): void
    {
        $stmt = $this->connection->prepare(
            "INSERT INTO trucks(name, capacity) VALUES (:name, :capacity)"
        );
        $stmt->execute([
            'name' => $truckArrived->truck->name,
            'capacity' => $truckArrived->truck->capacity
        ]);
    }

    public function createCargo(CargoArrived $cargoArrived): void
    {
        $stmt = $this->connection->prepare(
            "INSERT INTO cargos(name, weight) VALUES (:name, :weight)"
        );
        $stmt->execute([
            'name' => $cargoArrived->cargo->name,
            'weight' => $cargoArrived->cargo->weight
        ]);
    }

    public function createAssignment(Assignment $assignment): void
    {
        $stmt = $this->connection->prepare(
            "INSERT INTO assignments(truck_name, cargo_name) VALUES (:truck_name, :cargo_name)"
        );
        $stmt->execute([
            'truck_name' => $assignment->truck->name,
            'cargo_name' => $assignment->cargo->name
        ]);
    }

    public function getLightestTruckForWeight(float $weight): ?Truck
    {
        $stmt = $this->connection->prepare(
            " SELECT t.name AS name, t.capacity AS capacity FROM trucks AS t " .
            " WHERE t.capacity >= :weight " .
            " AND t.name NOT IN (SELECT a.truck_name FROM assignments AS a) " .
            " ORDER BY t.capacity " .
            " LIMIT 1 "
        );

        $stmt->execute([
            'weight' => $weight
        ]);

        $result = null;
        while ($row = $stmt->fetch()) {
            $result = new Truck($row['name'], $row['capacity']);
        }
        return $result;
    }

    public function getHeaviestCargoForCapacity(float $capacity): ?Cargo
    {
        $stmt = $this->connection->prepare(
            " SELECT c.name AS name, c.weight AS weight FROM cargos AS c " .
            " WHERE c.weight <= :capacity " .
            " AND c.name NOT IN (SELECT a.cargo_name FROM assignments AS a) " .
            " ORDER BY c.weight DESC " .
            " LIMIT 1 "
        );

        $stmt->execute([
            'capacity' => $capacity
        ]);

        $result = null;
        while ($row = $stmt->fetch()) {
            $result = new Cargo($row['name'], $row['weight']);
        }
        return $result;
    }

    public function getAssignments(): array
    {
        $stmt = $this->connection->prepare(
            " SELECT " .
            " a.truck_name AS truck_name, t.capacity AS capacity, " .
            " a.cargo_name AS cargo_name, c.weight AS weight " .
            " FROM assignments AS a " .
            " LEFT OUTER JOIN trucks AS t ON t.name=a.truck_name " .
            " LEFT OUTER JOIN cargos AS c ON c.name=a.cargo_name " .
            " ORDER BY a.truck_name, a.cargo_name "
        );
        $stmt->execute();
        $result = [];
        while ($row = $stmt->fetch()) {
            $assignment = new Assignment(
                new Truck($row['truck_name'], $row['capacity']),
                new Cargo($row['cargo_name'], $row['weight'])
            );
            $result[] = $assignment;
        }
        return $result;
    }

    public function getFreeTrucks(): array
    {
        $stmt = $this->connection->prepare(
            " SELECT " .
            " t.name AS name, t.capacity AS capacity " .
            " FROM trucks AS t " .
            " WHERE t.name NOT IN (SELECT a.truck_name FROM assignments AS a) " .
            " ORDER BY t.name "
        );
        $stmt->execute();
        $result = [];
        while ($row = $stmt->fetch()) {
            $truck = new Truck($row['name'], $row['capacity']);
            $result[] = $truck;
        }
        return $result;
    }

    public function getFreeCargos(): array
    {
        $stmt = $this->connection->prepare(
            " SELECT " .
            " c.name AS name, c.weight AS weight " .
            " FROM cargos AS c " .
            " WHERE c.name NOT IN (SELECT a.cargo_name FROM assignments AS a) " .
            " ORDER BY c.name "
        );
        $stmt->execute();
        $result = [];
        while ($row = $stmt->fetch()) {
            $cargo = new Cargo($row['name'], $row['weight']);
            $result[] = $cargo;
        }
        return $result;
    }

}