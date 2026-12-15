<?php

readonly class Assignment
{
    public function __construct(
        public Truck $truck,
        public Cargo $cargo)
    {
    }
}