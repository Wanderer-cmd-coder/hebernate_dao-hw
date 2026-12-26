CREATE TABLE persons (
phone_number VARCHAR(20) NOT NULL,
city_of_living VARCHAR(100) NOT NULL,
name VARCHAR(50) NOT NULL,
surname VARCHAR(50) NOT NULL,
age INT NOT NULL,
PRIMARY KEY (name, surname, age)
);