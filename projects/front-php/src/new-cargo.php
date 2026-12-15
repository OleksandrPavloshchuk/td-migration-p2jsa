<?php
$is_action = $_SERVER['REQUEST_METHOD'] === 'POST';
$title = $is_action ? 'Вантаж зареєстровано' : 'Прибув вантаж';
?>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title><?= $title ?></title>
</head>
<body>
<a href="index.php">Головна сторінка</a>
<h1><?= $title ?></h1>
<hr/>

<?php if ($is_action) {
    $name = $_POST["name"];
    $weight = $_POST["weight"];

    include_once __DIR__ . "/DispatchService.php";

    $cargo = new Cargo($name, floatval($weight));
    $cargoArrived = new CargoArrived($cargo);
    $registration_result = (new DispatchService())->registerCargo($cargoArrived);

    function cargoWaitsMessage(Cargo $cargo): string
    {
        $name = $cargo->name;
        $weight = $cargo->weight;
        return "Вантаж \"$name\" вагою $weight очікує призначення.";
    }

    function assignmentCreatedMessage(Assignment $assignment): string
    {
        $truck_name = $assignment->truck->name;
        $capacity = $assignment->truck->capacity;
        $cargo_name = $assignment->cargo->name;
        $weight = $assignment->cargo->weight;

        return "Вантаж \"$cargo_name\" вагою $weight призначено на вантажівку \"$truck_name\" вантажопідоймністю $capacity.";
    }

    function message(AssignmentCreated|CargoWaits $registration_result): string
    {
        return ($registration_result instanceof CargoWaits)
                ? cargoWaitsMessage($registration_result->cargo)
                : assignmentCreatedMessage($registration_result->assignment);
    }

    ?>
    <?= message($registration_result) ?>
<?php } else { ?>
    <form method="post" action="">
        <label>
            Назва:
            <input type="text" name="name"/>
        </label>
        <label>
            Вага:
            <input type="number" name="weight"/>
        </label>
        <input type="submit" value="Зареєструвати вантаж"/>
    </form>
<?php } ?>

</body>
</html>


