<?php

use PDO;

class Database
{
    public static function connect(): PDO {
        return new PDO(
            'mysql:host=127.0.0.1;port=3316;dbname=td;charset=utf8mb4',
            'root',
            'tdpasswd',
            [
                PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION,
                PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC,
                PDO::ATTR_EMULATE_PREPARES => false
            ]
        );
    }
}