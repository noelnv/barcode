-- Adminer 4.3.1 MySQL dump

SET NAMES utf8;
SET time_zone = '+00:00';
SET foreign_key_checks = 0;
SET sql_mode = 'NO_AUTO_VALUE_ON_ZERO';

SET NAMES utf8mb4;

CREATE DATABASE `barcode` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;
USE `barcode`;

CREATE TABLE `transactions` (
  `_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `transaction_type` varchar(50) NOT NULL,
  `pn` varchar(50) NOT NULL,
  `qty` int(11) NOT NULL,
  `sn` varchar(50) NOT NULL,
  `device_id` varchar(50) NOT NULL,
  `time_stamp` timestamp NOT NULL,
  PRIMARY KEY (`_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `transactions` (`_id`, `transaction_type`, `pn`, `qty`, `sn`, `device_id`, `time_stamp`) VALUES
(1,	'Receiving',	'12345GB',	125,	'DB1234567890',	'01',	'2017-09-27 17:51:53');

-- 2017-09-27 17:52:46