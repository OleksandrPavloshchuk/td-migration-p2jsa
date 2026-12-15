<?php

readonly class CargoArrived
{
    public function __construct(
        public Cargo $cargo
    ) {
        
    }
}