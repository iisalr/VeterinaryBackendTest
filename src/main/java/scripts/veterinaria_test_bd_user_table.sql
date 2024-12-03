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
-- Table structure for table `user_table`
--

DROP TABLE IF EXISTS `user_table`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_table` (
  `id_user` int NOT NULL AUTO_INCREMENT,
  `name_user` varchar(50) DEFAULT NULL,
  `email_user` varchar(50) DEFAULT NULL,
  `id_document_user` varchar(50) DEFAULT NULL,
  `phone_user` varchar(50) DEFAULT NULL,
  `type_user` varchar(50) DEFAULT 'CLIENT_USER',
  `image_user` varchar(300) DEFAULT NULL,
  `password_user` varchar(300) DEFAULT NULL,
  `status_user` varchar(50) DEFAULT 'ACTIVATED_USER',
  PRIMARY KEY (`id_user`),
  UNIQUE KEY `email_user_UNIQUE` (`email_user`),
  UNIQUE KEY `id_document_user_UNIQUE` (`id_document_user`),
  UNIQUE KEY `phone_user_UNIQUE` (`phone_user`),
  KEY `user_table_ibfk_2` (`status_user`),
  KEY `user_table_ibfk_1` (`type_user`),
  CONSTRAINT `user_table_ibfk_1` FOREIGN KEY (`type_user`) REFERENCES `detail_table` (`code_detail`),
  CONSTRAINT `user_table_ibfk_2` FOREIGN KEY (`status_user`) REFERENCES `detail_table` (`code_detail`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_table`
--

LOCK TABLES `user_table` WRITE;
/*!40000 ALTER TABLE `user_table` DISABLE KEYS */;
INSERT INTO `user_table` VALUES (1,'Usuario Admin','usuario.administrador@correo.com','111111111','88888888','ADMIN_USER','','$2a$10$4oGdtEBlYWOmF0xXgGbCeuez3/PHV9EgVaaW5PUvA9idkDuZQ5J1e','ACTIVATED_USER'),(2,'Usuario Cliente','usuario.cliente@correo.com','222222222','77777777','CLIENT_USER','','$2a$10$4oGdtEBlYWOmF0xXgGbCeuez3/PHV9EgVaaW5PUvA9idkDuZQ5J1e','ACTIVATED_USER');
/*!40000 ALTER TABLE `user_table` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-12-02 22:14:17
