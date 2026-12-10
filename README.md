# URL Shortener (JavaFX + MySQL)

Desktop application built with JavaFX and MySQL (JDBC) for creating, storing, and managing unique short URL aliases.

## Features
- Add full URLs with custom short aliases
- Instant validation preventing duplicate short names
- Persistent storage in a MySQL database
- Clean dark-themed desktop interface built with FXML and CSS

## Tech Stack
- Java 22 & JavaFX
- MySQL (JDBC)
- Maven

## Database Setup
Run the following SQL script in MySQL before launching the application:

`sql
CREATE DATABASE IF NOT EXISTS `itproger_url_shortener`
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE `itproger_url_shortener`;

CREATE TABLE IF NOT EXISTS `links` (
  `id` INT UNSIGNED NOT NULL AUTO_INCREMENT,
  `full_url` VARCHAR(512) NOT NULL,
  `short_name` VARCHAR(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_short_name` (`short_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
