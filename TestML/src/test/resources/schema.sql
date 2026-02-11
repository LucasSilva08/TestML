DROP TABLE IF EXISTS product;

CREATE TABLE product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    image_url VARCHAR(1000),
    description VARCHAR(1000),
    price DOUBLE,
    rating DOUBLE,
    specifications VARCHAR(1000)
);