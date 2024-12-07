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
-- Table structure for table `detail_table`
--

DROP TABLE IF EXISTS `detail_table`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detail_table` (
  `id_detail` int NOT NULL AUTO_INCREMENT,
  `code_detail` varchar(50) DEFAULT NULL,
  `value_detail` varchar(50) DEFAULT NULL,
  `description_detail` varchar(50) DEFAULT NULL,
  `master_detail` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id_detail`),
  UNIQUE KEY `code_detail` (`code_detail`),
  KEY `master_detail` (`master_detail`),
  CONSTRAINT `detail_table_ibfk_1` FOREIGN KEY (`master_detail`) REFERENCES `master_table` (`code_master`)
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detail_table`
--

LOCK TABLES `detail_table` WRITE;
/*!40000 ALTER TABLE `detail_table` DISABLE KEYS */;
INSERT INTO `detail_table` VALUES (1,'CLIENT_USER','Cliente','Usuario tipo cliente','ROL_USER'),(2,'ADMIN_USER','Administrador','Usuario tipo administrador','ROL_USER'),(3,'ACTIVATED_USER','Activo','Usuario en estado activado','STATUS_USER'),(4,'DEACTIVATED_USER','Inactivo','Usuario en estado desactivado','STATUS_USER'),(5,'PENDING_ORDER','Pendiente','Pedido en estado pediente','STATUS_ORDER'),(6,'PREPARING_ORDER','En preparacion','Pedido en estado de preparacion','STATUS_ORDER'),(7,'IN_PROCESS_ORDER','En proceso','Pedido en estado en proceso','STATUS_ORDER'),(8,'DELIVERED_ORDER','En camino','Pedido en estado en camino','STATUS_ORDER'),(9,'CANCELLED_ORDER','Cancelado','Pedido en estado cancelado','STATUS_ORDER'),(10,'SCHEDULED_APPOINTMENT','Agendada','Cita en estado agendada','STATUS_APPOINTMENT'),(11,'CANCELLED_APPOINTMENT','Cancelada','Cita en estado cancelada','STATUS_APPOINTMENT'),(12,'COMPLETED_APPOINTMENT','Completada','Cita en estado completada','STATUS_APPOINTMENT'),(13,'VACCINATION_APPOINTMENT','Vacunacion','Cita tipo vacunacion','TYPE_APPOINTMENT'),(14,'MEDICAL_APPOINTMENT','Consulta medica','Cita tipo consulta medica','TYPE_APPOINTMENT'),(15,'CAT_ANIMAL_APPOINTMENT','Gato','Cita de animal tipo gato','TYPE_ANIMAL'),(16,'DOG_ANIMAL_APPOINTMENT','Perro','Cita de animal tipo perro','TYPE_ANIMAL'),(17,'ACTIVED_PRODUCT','Activo','Producto en estado activo','STATUS_PRODUCT'),(18,'INACTIVED_PRODUCT','Inactivo','Producto en estado inactivo','STATUS_PRODUCT'),(19,'NOT_IN_STOCK_PRODUCT','Sin existencias','Producto sin existencias','STOCK_PRODUCT'),(20,'IN_STOCK_PRODUCT','Con existencias','Producto con existencias','STOCK_PRODUCT'),(21,'FOOD_PRODUCT','Alimento','Producto tipo alimento','TYPE_PRODUCT'),(22,'PHARMACY_PRODUCT','Medico','Producto tipo medico','TYPE_PRODUCT'),(23,'SUPPLIES_PRODUCT','Accesorio','Producto tipo accesorio','TYPE_PRODUCT'),(24,'COMPLETED_ORDER','Completado','Pedido en estado completado','STATUS_ORDER'),(25,'ACTIVED_ESTABLISHMENT','Activo','Establecimiento en estado activo','STATUS_ESTABLISHMENT'),(26,'INACTIVATED_ESTABLISHMENT','Inactivo','Establecimiento en estado inactivo','STATUS_ESTABLISHMENT');
/*!40000 ALTER TABLE `detail_table` ENABLE KEYS */;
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
