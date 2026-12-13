<?php

include_once __DIR__ . "/domain/Truck.php";
include_once __DIR__ . "/domain/Cargo.php";
include_once __DIR__ . "/domain/Assignment.php";
include_once __DIR__ . "/events/input/TruckArrived.php";
include_once __DIR__ . "/events/output/TruckWaits.php";
include_once __DIR__ . "/events/input/CargoArrived.php";
include_once __DIR__ . "/events/output/CargoWaits.php";
include_once __DIR__ . "/events/output/AssignmentCreated.php";
include_once __DIR__ . "/Database.php";
include_once __DIR__ . "/Repository.php";

class DispatchService
{
    public function registerTruck(TruckArrived $truckArrived): AssignmentCreated | TruckWaits {
        $repository = new Repository(Database::connect());
        // TODO create unhappy path
        $repository->createTruck($truckArrived);

        $cargo = $repository->getHeaviestCargoForCapacity($truckArrived->truck->capacity);
        if ($cargo !== null) {
            $assignment = new Assignment($truckArrived->truck, $cargo);
            $repository->createAssignment($assignment);
            return new AssignmentCreated($assignment);
        } else {
            return new TruckWaits($truckArrived->truck);
        }
    }

    public function registerCargo(CargoArrived $cargoArrived): AssignmentCreated | CargoWaits {
        $repository = new Repository(Database::connect());
        // TODO create unhappy path
        $repository->createCargo($cargoArrived);

        $truck = $repository->getLightestTruckForWeight($cargoArrived->cargo->weight);
        if ($truck !== null) {
            $assignment = new Assignment($truck, $cargoArrived->cargo);
            $repository->createAssignment($assignment);
            return new AssignmentCreated($assignment);
        } else {
            return new CargoWaits($cargoArrived->cargo);
        }
    }

    public function getAssignments(): array {
        $repository = new Repository(Database::connect());
        return $repository->getAssignments();
    }

    public function getFreeTrucks(): array {
        $repository = new Repository(Database::connect());
        return $repository->getFreeTrucks();
    }

    public function getFreeCargos(): array {
        $repository = new Repository(Database::connect());
        return $repository->getFreeCargos();
    }
}