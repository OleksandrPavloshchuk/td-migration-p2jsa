<?php
include_once __DIR__ . "/DispatchService.php";
$assignments = (new DispatchService())->getAssignments();
?>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Розподілені вантажі</title>
</head>
<body>
<a href="index.php">Головна сторінка</a>
<h1>Розподілені вантажі</h1>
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
            <td><?= $assignment->truck->name ?></td>
            <td><?= $assignment->truck->capacity ?></td>
            <td><?= $assignment->cargo->name ?></td>
            <td><?= $assignment->cargo->weight ?></td>
        </tr>
    <?php endforeach; ?>
</table>
</body>
</html>

<!--
/* TODO use it
function h(string $value): string
{
return htmlspecialchars($value, ENT_QUOTES, 'UTF-8');
}
*/
-->