<?php
$is_action = $_SERVER['REQUEST_METHOD'] === 'POST';
$title = $is_action ? 'Вантажівку зареєстровано' : 'Прибула вантажівка';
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
    $capacity = $_POST["capacity"];

    include_once __DIR__ . "/DispatchService.php";

    $truck = new Truck($name, floatval($capacity));
    $truckArrived = new TruckArrived($truck);
    $registration_result = (new DispatchService())->registerTruck($truckArrived);

    function truckWaitsMessage(Truck $truck): string
    {
        $name = $truck->name;
        $capacity = $truck->capacity;
        return "Вантажівка \"$name\" вантажопідоймністю $capacity очікує призначення.";
    }

    function assignmentCreatedMessage(Assignment $assignment): string
    {
        $truck_name = $assignment->truck->name;
        $capacity = $assignment->truck->capacity;
        $cargo_name = $assignment->cargo->name;
        $weight = $assignment->cargo->weight;

        return "Вантаж \"$cargo_name\" вагою $weight призначено на вантажівку \"$truck_name\" вантажопідоймністю $capacity.";
    }

    function message(AssignmentCreated|TruckWaits $registration_result): string
    {
        return ($registration_result instanceof TruckWaits)
                ? truckWaitsMessage($registration_result->truck)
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
            Вантажопідйомність:
            <input type="number" name="capacity"/>
        </label>
        <input type="submit" value="Зареєструвати вантажівку"/>
    </form>
<?php } ?>

</body>
</html>


