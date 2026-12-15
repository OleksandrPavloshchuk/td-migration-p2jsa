<?php
require_once __DIR__ . "/utils.php";
$cargos = fetch("http://localhost:8181/td/free/cargos");
?>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Нерозподілені вантажі</title>
</head>
<body>
<a href="index.php">Головна сторінка</a>
<h1>Нерозподілені вантажі</h1>
<hr/>
<table>
    <thead>
    <tr>
        <th>Назва вантажу</th>
        <th>Вага</th>
    </tr>
    </thead>
    <?php foreach ($cargos as $cargo): ?>
        <tr>
            <td><?= h($cargo->name) ?></td>
            <td><?= h($cargo->weight) ?></td>
        </tr>
    <?php endforeach; ?>
</table>
</body>
</html>