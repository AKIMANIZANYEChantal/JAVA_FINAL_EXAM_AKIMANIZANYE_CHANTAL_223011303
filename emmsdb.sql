-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3308
-- Generation Time: Dec 18, 2025 at 07:54 AM
-- Server version: 8.3.0
-- PHP Version: 8.2.18

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `emmsdb`
--

-- --------------------------------------------------------

--
-- Table structure for table `event`
--

DROP TABLE IF EXISTS `event`;
CREATE TABLE IF NOT EXISTS `event` (
  `EventID` int NOT NULL AUTO_INCREMENT,
  `OrganizerID` int NOT NULL,
  `VenueID` int NOT NULL,
  `Title` varchar(150) NOT NULL,
  `Description` text,
  `EventDate` datetime NOT NULL,
  `Status` varchar(30) NOT NULL,
  `CreatedAt` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`EventID`),
  KEY `OrganizerID` (`OrganizerID`),
  KEY `VenueID` (`VenueID`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `event`
--

INSERT INTO `event` (`EventID`, `OrganizerID`, `VenueID`, `Title`, `Description`, `EventDate`, `Status`, `CreatedAt`) VALUES
(1, 2, 1, 'Music Fiesta 2025', 'Annual live music concert', '2025-08-20 18:00:00', 'Planned', '2025-12-18 07:35:39'),
(2, 2, 2, 'Comedy Night', 'Stand-up comedy show', '2025-09-10 19:00:00', 'Planned', '2025-12-18 07:35:39');

-- --------------------------------------------------------

--
-- Table structure for table `review`
--

DROP TABLE IF EXISTS `review`;
CREATE TABLE IF NOT EXISTS `review` (
  `ReviewID` int NOT NULL AUTO_INCREMENT,
  `EventID` int NOT NULL,
  `UserID` int NOT NULL,
  `Rating` int DEFAULT NULL,
  `Comment` text,
  `CreatedAt` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`ReviewID`),
  KEY `EventID` (`EventID`),
  KEY `UserID` (`UserID`)
) ;

--
-- Dumping data for table `review`
--

INSERT INTO `review` (`ReviewID`, `EventID`, `UserID`, `Rating`, `Comment`, `CreatedAt`) VALUES
(1, 1, 4, 5, 'Amazing event, great sound and lighting!', '2025-12-18 07:36:28'),
(2, 1, 5, 4, 'Very enjoyable, but seats were limited.', '2025-12-18 07:36:28'),
(3, 2, 4, 4, 'Funny comedians, good organization.', '2025-12-18 07:36:28');

-- --------------------------------------------------------

--
-- Table structure for table `sponsor`
--

DROP TABLE IF EXISTS `sponsor`;
CREATE TABLE IF NOT EXISTS `sponsor` (
  `SponsorID` int NOT NULL AUTO_INCREMENT,
  `SponsorName` varchar(100) NOT NULL,
  `CompanyType` varchar(50) DEFAULT NULL,
  `ContactEmail` varchar(100) DEFAULT NULL,
  `ContactPhone` varchar(20) DEFAULT NULL,
  `CreatedAt` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`SponsorID`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `sponsor`
--

INSERT INTO `sponsor` (`SponsorID`, `SponsorName`, `CompanyType`, `ContactEmail`, `ContactPhone`, `CreatedAt`) VALUES
(1, 'MTN Rwanda', 'Telecommunications', 'info@mtn.co.rw', '+250788123456', '2025-12-18 07:36:02'),
(2, 'Brasserie SKOL', 'Beverage Company', 'contact@skol.rw', '+250788654321', '2025-12-18 07:36:02');

-- --------------------------------------------------------

--
-- Table structure for table `ticket`
--

DROP TABLE IF EXISTS `ticket`;
CREATE TABLE IF NOT EXISTS `ticket` (
  `TicketID` int NOT NULL AUTO_INCREMENT,
  `EventID` int NOT NULL,
  `UserID` int NOT NULL,
  `TicketType` varchar(50) DEFAULT NULL,
  `Price` decimal(10,2) NOT NULL,
  `PurchaseDate` datetime DEFAULT CURRENT_TIMESTAMP,
  `TicketStatus` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`TicketID`),
  KEY `EventID` (`EventID`),
  KEY `UserID` (`UserID`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `ticket`
--

INSERT INTO `ticket` (`TicketID`, `EventID`, `UserID`, `TicketType`, `Price`, `PurchaseDate`, `TicketStatus`) VALUES
(1, 1, 4, 'VIP', 50000.00, '2025-12-18 07:35:51', 'Confirmed'),
(2, 1, 5, 'Regular', 20000.00, '2025-12-18 07:35:51', 'Confirmed'),
(3, 2, 4, 'Regular', 15000.00, '2025-12-18 07:35:51', 'Confirmed');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
CREATE TABLE IF NOT EXISTS `user` (
  `UserID` int NOT NULL AUTO_INCREMENT,
  `Username` varchar(50) NOT NULL,
  `PasswordHash` varchar(255) NOT NULL,
  `Email` varchar(100) NOT NULL,
  `FullName` varchar(100) NOT NULL,
  `Role` varchar(30) NOT NULL,
  `CreatedAt` datetime DEFAULT CURRENT_TIMESTAMP,
  `LastLogin` datetime DEFAULT NULL,
  PRIMARY KEY (`UserID`),
  UNIQUE KEY `Username` (`Username`),
  UNIQUE KEY `Email` (`Email`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`UserID`, `Username`, `PasswordHash`, `Email`, `FullName`, `Role`, `CreatedAt`, `LastLogin`) VALUES
(1, 'admin', 'hash_admin', 'admin@emms.com', 'System Administrator', 'Admin', '2025-12-18 07:35:09', NULL),
(2, 'user1', 'hash_user1', 'user1@emms.com', 'Normal User', 'Customer', '2025-12-18 07:35:09', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `venue`
--

DROP TABLE IF EXISTS `venue`;
CREATE TABLE IF NOT EXISTS `venue` (
  `VenueID` int NOT NULL AUTO_INCREMENT,
  `Name` varchar(100) NOT NULL,
  `Address` varchar(200) NOT NULL,
  `Capacity` int NOT NULL,
  `ManagerID` int DEFAULT NULL,
  `ContactPhone` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`VenueID`),
  KEY `ManagerID` (`ManagerID`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `venue`
--

INSERT INTO `venue` (`VenueID`, `Name`, `Address`, `Capacity`, `ManagerID`, `ContactPhone`) VALUES
(1, 'Kigali Convention Centre', 'Kigali, Rwanda', 5000, 3, '+250788000111'),
(2, 'Huye Stadium', 'Huye District, Rwanda', 10000, 3, '+250788000222');

-- --------------------------------------------------------

--
-- Table structure for table `venuesponsor`
--

DROP TABLE IF EXISTS `venuesponsor`;
CREATE TABLE IF NOT EXISTS `venuesponsor` (
  `VenueID` int NOT NULL,
  `SponsorID` int NOT NULL,
  `SponsorshipAmount` decimal(12,2) DEFAULT NULL,
  `ContractStartDate` date DEFAULT NULL,
  `ContractEndDate` date DEFAULT NULL,
  PRIMARY KEY (`VenueID`,`SponsorID`),
  KEY `SponsorID` (`SponsorID`)
) ENGINE=MyISAM DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `venuesponsor`
--

INSERT INTO `venuesponsor` (`VenueID`, `SponsorID`, `SponsorshipAmount`, `ContractStartDate`, `ContractEndDate`) VALUES
(1, 1, 10000000.00, '2025-01-01', '2025-12-31'),
(2, 2, 7000000.00, '2025-02-01', '2025-11-30');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
