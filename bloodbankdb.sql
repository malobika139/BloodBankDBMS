-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 10, 2026 at 07:35 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bloodbankdb`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `Admin_ID` int(11) NOT NULL,
  `Admin_Name` varchar(100) NOT NULL,
  `Username` varchar(50) NOT NULL,
  `Password` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`Admin_ID`, `Admin_Name`, `Username`, `Password`) VALUES
(1, 'Blood Bank Admin', 'admin', 'Admin123');

-- --------------------------------------------------------

--
-- Table structure for table `bloodrequest`
--

CREATE TABLE `bloodrequest` (
  `Request_ID` int(11) NOT NULL,
  `User_ID` int(11) NOT NULL,
  `Patient_Name` varchar(100) NOT NULL,
  `Blood_Group` varchar(5) NOT NULL,
  `Units` int(11) NOT NULL,
  `Required_Date` date DEFAULT NULL,
  `Hospital_Name` varchar(150) DEFAULT NULL,
  `Contact_Number` varchar(15) DEFAULT NULL,
  `Status` varchar(20) DEFAULT 'Pending',
  `Blood_Source` varchar(20) DEFAULT 'Stock'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bloodrequest`
--

INSERT INTO `bloodrequest` (`Request_ID`, `User_ID`, `Patient_Name`, `Blood_Group`, `Units`, `Required_Date`, `Hospital_Name`, `Contact_Number`, `Status`, `Blood_Source`) VALUES
(1, 1, 'sawda', 'B+', 2, '2026-11-23', 'queens hospital', '0130000000', 'Completed', 'Stock'),
(2, 1, 'hasina', 'O-', 1, '2026-12-05', 'Queens Hospital', '0131000000', 'Approved', 'Stock'),
(3, 1, 'rashi', 'AB+', 1, '2026-12-10', 'khan hospital', '0121311111', 'Completed', 'Donor'),
(4, 1, 'ashik', 'B-', 1, '2026-12-06', 'Queens', '0135677899', 'Pending', 'Donor'),
(5, 3, 'tripty', 'O-', 1, '2026-12-11', 'Test Hospital', '01313131313', 'Completed', 'Stock'),
(6, 3, 'prapty', 'B+', 1, '2026-12-11', 'test hospital', '0170000101', 'Completed', 'Donor');

-- --------------------------------------------------------

--
-- Table structure for table `bloodstock`
--

CREATE TABLE `bloodstock` (
  `Stock_ID` int(11) NOT NULL,
  `Blood_Group` varchar(5) NOT NULL,
  `Units_Available` int(11) NOT NULL DEFAULT 0,
  `Last_Updated` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ;

--
-- Dumping data for table `bloodstock`
--

INSERT INTO `bloodstock` (`Stock_ID`, `Blood_Group`, `Units_Available`, `Last_Updated`) VALUES
(1, 'A+', 2, '2026-12-10 18:14:55'),
(2, 'A-', 0, '2026-11-21 16:18:46'),
(3, 'B+', 0, '2026-11-21 16:18:46'),
(4, 'B-', 0, '2026-11-21 16:18:46'),
(5, 'AB+', 0, '2026-11-21 16:18:46'),
(6, 'AB-', 0, '2026-11-21 16:18:46'),
(7, 'O+', 20, '2026-12-10 18:15:08'),
(8, 'O-', 1, '2026-12-10 16:43:33');

-- --------------------------------------------------------

--
-- Table structure for table `donationhistory`
--

CREATE TABLE `donationhistory` (
  `Donation_ID` int(11) NOT NULL,
  `Donor_ID` int(11) NOT NULL,
  `Donation_Date` date NOT NULL,
  `Units` int(11) DEFAULT 1,
  `Hospital_Name` varchar(150) DEFAULT NULL,
  `Status` varchar(20) NOT NULL DEFAULT 'Pending'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `donationhistory`
--

INSERT INTO `donationhistory` (`Donation_ID`, `Donor_ID`, `Donation_Date`, `Units`, `Hospital_Name`, `Status`) VALUES
(1, 1, '2026-12-04', 1, 'queens hospital', 'Completed'),
(2, 2, '2026-12-04', 1, 'queens hospital', 'Completed'),
(3, 3, '2026-12-10', 1, 'khan hospital', 'Completed'),
(4, 2, '2026-12-10', 1, 'test hospital', 'Completed');

-- --------------------------------------------------------

--
-- Table structure for table `donor`
--

CREATE TABLE `donor` (
  `Donor_ID` int(11) NOT NULL,
  `Name` varchar(100) NOT NULL,
  `Username` varchar(50) NOT NULL,
  `Password` varchar(100) NOT NULL,
  `Blood_Group` varchar(5) NOT NULL,
  `Age` int(11) NOT NULL,
  `Gender` varchar(10) DEFAULT NULL,
  `Phone` varchar(15) DEFAULT NULL,
  `Address` varchar(255) DEFAULT NULL,
  `Height` decimal(4,2) DEFAULT NULL,
  `Weight` decimal(5,2) DEFAULT NULL,
  `Availability` tinyint(1) DEFAULT 1,
  `Country_Code` varchar(6) DEFAULT NULL,
  `House_Road` varchar(100) DEFAULT NULL,
  `Area` varchar(100) DEFAULT NULL,
  `City` varchar(100) DEFAULT NULL,
  `District` varchar(100) DEFAULT NULL,
  `Postal_Code` varchar(20) DEFAULT NULL,
  `Country` varchar(50) DEFAULT NULL,
  `Next_Eligible_Date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `donor`
--

INSERT INTO `donor` (`Donor_ID`, `Name`, `Username`, `Password`, `Blood_Group`, `Age`, `Gender`, `Phone`, `Address`, `Height`, `Weight`, `Availability`, `Country_Code`, `House_Road`, `Area`, `City`, `District`, `Postal_Code`, `Country`, `Next_Eligible_Date`) VALUES
(1, 'malobika', 'malo', '123', 'O+', 22, 'Female', '1312560000', '12, sylhet, sylhet, sylhet, 3117, bangladesh', 5.50, 55.00, 1, '+880', '12', 'sylhet', 'sylhet', 'sylhet', '3117', 'bangladesh', NULL),
(2, 'Rituporna Das', 'rituporna148', '251115148', 'B+', 22, 'Female', '1700000000', 'face 12/a, amborkhana, sylhet, sylhet, 3100, Bangladesh', 5.40, 65.00, 0, '+880', 'face 12/a', 'amborkhana', 'sylhet', 'sylhet', '3100', 'Bangladesh', '2027-04-09'),
(3, 'rashi', 'rashi', 'rashi', 'AB+', 19, 'Female', '0121300000', '12, sylhet, sylhet, sylhet, 3100, Bangladesh', 5.60, 65.00, 0, '+880', '12', 'sylhet', 'sylhet', 'sylhet', '3100', 'Bangladesh', '2027-04-09'),
(4, 'Riki', 'riki12', 'riki12', 'B+', 20, 'Female', '1216560183', 'noagaon, Shahporan, Sylhet, Sylhet, 3103, Bangladesh', 5.50, 65.00, 1, '+880', 'noagaon', 'Shahporan', 'Sylhet', 'Sylhet', '3103', 'Bangladesh', NULL),
(5, 'shapla', 'shapla@12', 'shapla@12', 'AB+', 33, 'Female', '1717000000', '12/13, noagaon, sylhet, sylhet, 3100, Bangladesh', 5.40, 60.00, 1, '+880', '12/13', 'noagaon', 'sylhet', 'sylhet', '3100', 'Bangladesh', NULL),
(6, 'sudeshna das', 'su1234', 'su1234', 'B-', 44, 'Female', '1734567890', '13/4, raynagar, sylhet, sylhet, 3100, Bangladesh', 5.30, 73.00, 1, '+880', '13/4', 'raynagar', 'sylhet', 'sylhet', '3100', 'Bangladesh', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `requestdonor`
--

CREATE TABLE `requestdonor` (
  `Assignment_ID` int(11) NOT NULL,
  `Request_ID` int(11) DEFAULT NULL,
  `Donor_ID` int(11) DEFAULT NULL,
  `Units_Assigned` int(11) DEFAULT 1,
  `Assignment_Status` varchar(20) DEFAULT 'Assigned'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `requestdonor`
--

INSERT INTO `requestdonor` (`Assignment_ID`, `Request_ID`, `Donor_ID`, `Units_Assigned`, `Assignment_Status`) VALUES
(1, 1, 1, 1, 'Completed'),
(2, 1, 2, 1, 'Completed'),
(3, 3, 3, 1, 'Completed'),
(4, 6, 2, 1, 'Completed');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `User_ID` int(11) NOT NULL,
  `Name` varchar(100) NOT NULL,
  `Username` varchar(50) NOT NULL,
  `Password` varchar(100) NOT NULL,
  `Email` varchar(100) DEFAULT NULL,
  `Phone` varchar(15) DEFAULT NULL,
  `Country_Code` varchar(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`User_ID`, `Name`, `Username`, `Password`, `Email`, `Phone`, `Country_Code`) VALUES
(1, 'debopriyo', 'deb12', '11111111', 'deb@gmail.com', '171717171', '+880'),
(3, 'shubham', 'shubham12', 'shubham1234', 'shubham@gmail.com', '1700000001', '+880');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`Admin_ID`),
  ADD UNIQUE KEY `Username` (`Username`);

--
-- Indexes for table `bloodrequest`
--
ALTER TABLE `bloodrequest`
  ADD PRIMARY KEY (`Request_ID`),
  ADD KEY `User_ID` (`User_ID`);

--
-- Indexes for table `bloodstock`
--
ALTER TABLE `bloodstock`
  ADD PRIMARY KEY (`Stock_ID`),
  ADD UNIQUE KEY `Blood_Group` (`Blood_Group`);

--
-- Indexes for table `donationhistory`
--
ALTER TABLE `donationhistory`
  ADD PRIMARY KEY (`Donation_ID`),
  ADD KEY `Donor_ID` (`Donor_ID`);

--
-- Indexes for table `donor`
--
ALTER TABLE `donor`
  ADD PRIMARY KEY (`Donor_ID`),
  ADD UNIQUE KEY `Username` (`Username`),
  ADD UNIQUE KEY `Unique_Phone` (`Country_Code`,`Phone`);

--
-- Indexes for table `requestdonor`
--
ALTER TABLE `requestdonor`
  ADD PRIMARY KEY (`Assignment_ID`),
  ADD KEY `Request_ID` (`Request_ID`),
  ADD KEY `Donor_ID` (`Donor_ID`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`User_ID`),
  ADD UNIQUE KEY `Username` (`Username`),
  ADD UNIQUE KEY `Email` (`Email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admin`
--
ALTER TABLE `admin`
  MODIFY `Admin_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `bloodrequest`
--
ALTER TABLE `bloodrequest`
  MODIFY `Request_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `bloodstock`
--
ALTER TABLE `bloodstock`
  MODIFY `Stock_ID` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `donationhistory`
--
ALTER TABLE `donationhistory`
  MODIFY `Donation_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `donor`
--
ALTER TABLE `donor`
  MODIFY `Donor_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `requestdonor`
--
ALTER TABLE `requestdonor`
  MODIFY `Assignment_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `User_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `bloodrequest`
--
ALTER TABLE `bloodrequest`
  ADD CONSTRAINT `bloodrequest_ibfk_1` FOREIGN KEY (`User_ID`) REFERENCES `user` (`User_ID`);

--
-- Constraints for table `donationhistory`
--
ALTER TABLE `donationhistory`
  ADD CONSTRAINT `donationhistory_ibfk_1` FOREIGN KEY (`Donor_ID`) REFERENCES `donor` (`Donor_ID`);

--
-- Constraints for table `requestdonor`
--
ALTER TABLE `requestdonor`
  ADD CONSTRAINT `requestdonor_ibfk_1` FOREIGN KEY (`Request_ID`) REFERENCES `bloodrequest` (`Request_ID`),
  ADD CONSTRAINT `requestdonor_ibfk_2` FOREIGN KEY (`Donor_ID`) REFERENCES `donor` (`Donor_ID`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
