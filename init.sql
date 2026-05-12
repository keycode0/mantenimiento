CREATE TABLE mantenimientos (
    id          NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    marca               VARCHAR2(100)  NOT NULL,
    tipo_mantenimiento  VARCHAR2(100)  NOT NULL,
    descripcion         VARCHAR2(500)
);
