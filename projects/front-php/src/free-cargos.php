<?php
include_once __DIR__ . "/DispatchService.php";
$cargos = (new DispatchService())->getFreeCargos();
?>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Нерозподілені вантажівки</title>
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
            <td><?= $cargo->name ?></td>
            <td><?= $cargo->weight ?></td>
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