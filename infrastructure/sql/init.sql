USE td;

CREATE TABLE IF NOT EXISTS trucks
(
    name     NVARCHAR(128) PRIMARY KEY,
    capacity NUMERIC(5, 3) CHECK ( capacity > 0 )
);

CREATE TABLE IF NOT EXISTS cargos
(
    name     NVARCHAR(128) PRIMARY KEY,
    weight NUMERIC(5, 3) CHECK ( weight > 0 )
);

CREATE TABLE IF NOT EXISTS assignments
(
    truck_name NVARCHAR(128) NOT NULL UNIQUE,
    cargo_name NVARCHAR(128) NOT NULL UNIQUE,
    PRIMARY KEY (truck_name, cargo_name),
    FOREIGN KEY (truck_name) REFERENCES trucks(name),
    FOREIGN KEY (cargo_name) REFERENCES cargos(name)
);