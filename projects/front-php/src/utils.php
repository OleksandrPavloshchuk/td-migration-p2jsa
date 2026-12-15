<?php

include_once __DIR__ . "/domain/Truck.php";
include_once __DIR__ . "/domain/Cargo.php";
include_once __DIR__ . "/domain/Assignment.php";
include_once __DIR__ . "/events/input/TruckArrived.php";
include_once __DIR__ . "/events/output/TruckWaits.php";
include_once __DIR__ . "/events/input/CargoArrived.php";
include_once __DIR__ . "/events/output/CargoWaits.php";
include_once __DIR__ . "/events/output/AssignmentCreated.php";

function h(string $value): string {
    return htmlspecialchars($value, ENT_QUOTES, 'UTF-8');
}

function fetch(string $url) {
    $ch = curl_init($url);
    curl_setopt_array($ch, [
        CURLOPT_POST => false,
        CURLOPT_HTTPHEADER => [
            'Content-Type: application/json',
            'Accept: application/json'
        ],
        CURLOPT_RETURNTRANSFER => true,
        CURLOPT_VERBOSE => true
    ]);
    $response = curl_exec($ch);
    if ($response === false ) {
        curl_close($ch);
        throw new RuntimeException(curl_error($ch));
    }
    $statusCode = curl_getinfo($ch, CURLINFO_HTTP_CODE);
    curl_close($ch);
    if ($statusCode !=200 ) {
        throw new RuntimeException("Backend returned HTTP $statusCode: $response");
    }
    return json_decode($response, false);
}

function post(string $url, $data) {
    $json = json_encode($data, JSON_THROW_ON_ERROR);

    $ch = curl_init($url);

    curl_setopt_array($ch, [
        CURLOPT_POST => true,
        CURLOPT_POSTFIELDS => $json,
        CURLOPT_HTTPHEADER => [
            'Content-Type: application/json',
            'Accept: application/json'
        ],
        CURLOPT_RETURNTRANSFER => true,

        CURLOPT_CONNECTTIMEOUT => 3,
        CURLOPT_TIMEOUT => 10,

        CURLOPT_VERBOSE => true
    ]);

    $response = curl_exec($ch);

    if ($response === false) {
        $error = curl_error($ch);
        curl_close($ch);
        throw new RuntimeException($error);
    }

    $statusCode = curl_getinfo($ch, CURLINFO_HTTP_CODE);
    $totalTime = curl_getinfo($ch, CURLINFO_TOTAL_TIME);

    curl_close($ch);

    error_log("Backend HTTP status: $statusCode, time: $totalTime");

    if ($statusCode !== 200) {
        throw new RuntimeException(
            "Backend returned HTTP $statusCode: $response"
        );
    }

    return json_decode($response, true, 512, JSON_THROW_ON_ERROR);
}