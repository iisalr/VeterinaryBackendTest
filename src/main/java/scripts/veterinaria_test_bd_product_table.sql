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
-- Table structure for table `product_table`
--

DROP TABLE IF EXISTS `product_table`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `product_table` (
  `id_product` int NOT NULL AUTO_INCREMENT,
  `name_product` varchar(50) DEFAULT NULL,
  `description_product` varchar(100) DEFAULT NULL,
  `price_product` decimal(10,2) DEFAULT NULL,
  `stock_product` int DEFAULT NULL,
  `stock_status_product` varchar(50) DEFAULT 'IN_STOCK_PRODUCT',
  `size_product` int DEFAULT '0',
  `brand_product` varchar(50) DEFAULT NULL,
  `type_product` varchar(50) DEFAULT NULL,
  `image_product` varchar(300) DEFAULT NULL,
  `status_product` varchar(50) DEFAULT 'ACTIVED_PRODUCT',
  PRIMARY KEY (`id_product`),
  KEY `type_product` (`type_product`),
  KEY `product_table_ibfk_3_idx` (`stock_status_product`),
  KEY `product_table_ibfk_2` (`status_product`),
  CONSTRAINT `product_table_ibfk_1` FOREIGN KEY (`type_product`) REFERENCES `detail_table` (`code_detail`),
  CONSTRAINT `product_table_ibfk_2` FOREIGN KEY (`status_product`) REFERENCES `detail_table` (`code_detail`),
  CONSTRAINT `product_table_ibfk_3` FOREIGN KEY (`stock_status_product`) REFERENCES `detail_table` (`code_detail`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product_table`
--

LOCK TABLES `product_table` WRITE;
/*!40000 ALTER TABLE `product_table` DISABLE KEYS */;
INSERT INTO `product_table` VALUES (1,'Comida de perro','Una comida de perro hecha con los mejores ingredientes, super saludable',15000.00,25,'IN_STOCK_PRODUCT',3,'Beneful','FOOD_PRODUCT','/images/1733197485526_comida.png','ACTIVED_PRODUCT'),(2,'Comida de perro - Cachorro','Comida saludable para que tu cachorro crezca sano y fuerte',20000.00,25,'IN_STOCK_PRODUCT',3,'Beneful','FOOD_PRODUCT','/images/1733197535732_comida2.jpeg','ACTIVED_PRODUCT');
/*!40000 ALTER TABLE `product_table` ENABLE KEYS */;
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
