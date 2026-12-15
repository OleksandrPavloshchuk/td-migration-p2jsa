<?php

readonly class Truck
{
    public function __construct(
        public string $name,
        public float $capacity)
    {
    }
}