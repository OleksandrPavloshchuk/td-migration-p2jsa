<?php
include_once __DIR__ . "/utils.php";
$assignments = fetch("http://localhost:8181/td/assignments");
?>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Призначені замовлення</title>
</head>
<body>
<a href="index.php">Головна сторінка</a>
<h1>Призначені замовлення</h1>
<hr/>
<table>
    <thead>
    <tr>
        <th>Назва вантажівки</th>
        <th>Вантажопідйомність</th>
        <th>Назва вантажу</th>
        <th>Вага</th>
    </tr>
    </thead>
    <?php foreach ($assignments as $assignment): ?>
        <tr>
            <td><?= h($assignment->truck->name) ?></td>
            <td><?= h($assignment->truck->capacity) ?></td>
            <td><?= h($assignment->cargo->name) ?></td>
            <td><?= h($assignment->cargo->weight) ?></td>
        </tr>
    <?php endforeach; ?>
</table>

</body>
</html>