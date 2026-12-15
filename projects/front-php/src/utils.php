<?php

function h(string $value): string
{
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
        CURLOPT_RETURNTRANSFER => true
    ]);
    $response = curl_exec($ch);
    if ($response === false ) {
        throw new RuntimeException(curl_error($ch));
    }
    $statusCode = curl_getinfo($ch, CURLINFO_HTTP_CODE);
    if ($statusCode !=200 ) {
        throw new RuntimeException("Backend returned HTTP $statusCode: $response");
    }
    return json_decode($response, false);
}

/*
 * $data = [
    'companyId' => 12345,
    'period' => '2026-11',
    'reportType' => 'TAX'
];

$json = json_encode($data);

$ch = curl_init('https://backend.example.com/api/reports');

curl_setopt_array($ch, [
    CURLOPT_POST => true,
    CURLOPT_POSTFIELDS => $json,
    CURLOPT_HTTPHEADER => [
        'Content-Type: application/json',
        'Accept: application/json'
    ],
    CURLOPT_RETURNTRANSFER => true
]);

$response = curl_exec($ch);

if ($response === false) {
    throw new RuntimeException(curl_error($ch));
}

$statusCode = curl_getinfo($ch, CURLINFO_HTTP_CODE);

curl_close($ch);

if ($statusCode < 200 || $statusCode >= 300) {
    throw new RuntimeException("Backend returned HTTP $statusCode: $response");
}

$result = json_decode($response, true);
 */
