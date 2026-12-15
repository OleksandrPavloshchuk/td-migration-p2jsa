<?php
require_once __DIR__ . "/utils.php";
$trucks = fetch("http://localhost:8181/td/free/trucks");
?>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Нерозподілені вантажівки</title>
</head>
<body>
<a href="index.php">Головна сторінка</a>
<h1>Нерозподілені вантажівки</h1>
<hr/>
<table>
    <thead>
    <tr>
        <th>Назва вантажівки</th>
        <th>Вантажопідйомність</th>
    </tr>
    </thead>
    <?php foreach ($trucks as $truck): ?>
        <tr>
            <td><?= h($truck->name) ?></td>
            <td><?= h($truck->capacity) ?></td>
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