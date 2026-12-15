<?php

readonly class Cargo
{
    public function __construct(
        public string $name,
        public float $weight)
    {
    }
}