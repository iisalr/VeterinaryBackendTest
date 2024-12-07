CREATE DATABASE  IF NOT EXISTS `veterinaria_test_bd` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `veterinaria_test_bd`;
-- MySQL dump 10.13  Distrib 8.0.32, for Win64 (x86_64)
--
-- Host: localhost    Database: veterinaria_test_bd
-- ------------------------------------------------------
-- Server version	8.0.32

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `establishment_table`
--

DROP TABLE IF EXISTS `establishment_table`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `establishment_table` (
  `id_establishment` int NOT NULL AUTO_INCREMENT,
  `name_establishment` varchar(50) DEFAULT NULL,
  `location_establishment` varchar(400) DEFAULT NULL,
  `phone_establishment` varchar(50) DEFAULT NULL,
  `facebook_establishment` varchar(45) DEFAULT NULL,
  `whatsapp_establishment` varchar(45) DEFAULT NULL,
  `instagram_establishment` varchar(45) DEFAULT NULL,
  `status_establishment` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id_establishment`),
  UNIQUE KEY `idestablishment_table_UNIQUE` (`id_establishment`),
  KEY `establishmentt_table_ibfk_1_idx` (`status_establishment`),
  CONSTRAINT `establishmentt_table_ibfk_1` FOREIGN KEY (`status_establishment`) REFERENCES `detail_table` (`code_detail`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `establishment_table`
--

LOCK TABLES `establishment_table` WRITE;
/*!40000 ALTER TABLE `establishment_table` DISABLE KEYS */;
INSERT INTO `establishment_table` VALUES (1,'Establecimiento 1',NULL,'22223333','https://www.facebook.com','https://web.whatsapp.com','https://www.instagram.com','ACTIVED_ESTABLISHMENT'),(2,'Establecimiento 2',NULL,'33332222','https://www.facebook.com','https://web.whatsapp.com','https://www.instagram.com','ACTIVED_ESTABLISHMENT');
/*!40000 ALTER TABLE `establishment_table` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-12-06 22:35:11
