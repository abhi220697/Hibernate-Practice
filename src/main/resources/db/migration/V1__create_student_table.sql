CREATE TABLE student
(
    id BIGSERIAL PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,

    last_name VARCHAR(100) NOT NULL,

    email VARCHAR(100) NOT NULL UNIQUE,

    age INTEGER NOT NULL,

    phone_number VARCHAR(15) NOT NULL,

    date_of_birth DATE NOT NULL,

);