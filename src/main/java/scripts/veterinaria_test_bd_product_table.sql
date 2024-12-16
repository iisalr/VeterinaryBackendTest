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
) ENGINE=InnoDB AUTO_INCREMENT=117 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product_table`
--

LOCK TABLES `product_table` WRITE;
/*!40000 ALTER TABLE `product_table` DISABLE KEYS */;
INSERT INTO `product_table` VALUES (2,'Croquetas Cachorro','Alimento balanceado para perros cachorros',12500.00,3,'IN_STOCK_PRODUCT',3,'Royal Canin','FOOD_PRODUCT','/images/CroquetasCachorro.jpg','ACTIVED_PRODUCT'),(3,'Antibiótico Canino','Tratamiento para infecciones bacterianas en perros',8900.00,2,'IN_STOCK_PRODUCT',2,'Vetmedic','PHARMACY_PRODUCT','/images/AntibióticoCanino.jpg','ACTIVED_PRODUCT'),(4,'Correa Retráctil','Correa extensible para pasear perros',6300.00,4,'IN_STOCK_PRODUCT',4,'Flexi','SUPPLIES_PRODUCT','/images/CorreaRetráctil.jpg','ACTIVED_PRODUCT'),(5,'Arena Sanitaria','Arena absorbente para gatos',5600.00,5,'IN_STOCK_PRODUCT',3,'Cat Best','SUPPLIES_PRODUCT','/images/ArenaSanitaria.jpg','ACTIVED_PRODUCT'),(6,'Pipetas Antipulgas','Tratamiento contra pulgas y garrapatas',7800.00,1,'IN_STOCK_PRODUCT',1,'Frontline','PHARMACY_PRODUCT','/images/PipetasAntipulgas.jpg','ACTIVED_PRODUCT'),(7,'Collar Isabelino','Collar protector para recuperación de mascotas',4500.00,2,'IN_STOCK_PRODUCT',2,'VetCare','SUPPLIES_PRODUCT','/images/CollarIsabelino.jpg','ACTIVED_PRODUCT'),(8,'Croquetas Gato Adulto','Alimento premium para gatos mayores de 1 año',11200.00,3,'IN_STOCK_PRODUCT',3,'Pro Plan','FOOD_PRODUCT','/images/CroquetasGatoAdulto.jpg','ACTIVED_PRODUCT'),(9,'Jeringa Desechable','Jeringa estéril para aplicación de vacunas',350.00,5,'IN_STOCK_PRODUCT',1,'Medix','SUPPLIES_PRODUCT','/images/JeringaDesechable.jpg','ACTIVED_PRODUCT'),(10,'Vacuna Pentavalente','Vacuna para prevención de enfermedades caninas',6700.00,2,'IN_STOCK_PRODUCT',2,'Boehringer','PHARMACY_PRODUCT','/images/VacunaPentavalente.jpg','INACTIVED_PRODUCT'),(11,'Cama para Mascota','Cama suave y ergonómica para perros y gatos',15600.00,4,'IN_STOCK_PRODUCT',4,'PetBed','SUPPLIES_PRODUCT','/images/CamaparaMascota.jpg','ACTIVED_PRODUCT'),(12,'Shampoo Antipulgas','Shampoo para eliminación de pulgas y garrapatas',4800.00,3,'IN_STOCK_PRODUCT',2,'Biovet','PHARMACY_PRODUCT','/images/ShampooAntipulgas.jpg','ACTIVED_PRODUCT'),(13,'Comedero Automático','Dispensador de alimento programable',22500.00,1,'IN_STOCK_PRODUCT',3,'PetFeeder','SUPPLIES_PRODUCT','/images/ComederoAutomático.jpg','ACTIVED_PRODUCT'),(14,'Croquetas Perro Senior','Alimento especial para perros mayores de 7 años',13700.00,5,'IN_STOCK_PRODUCT',3,'Hill\'s','FOOD_PRODUCT','/images/CroquetasPerroSenior.png','ACTIVED_PRODUCT'),(15,'Antiparasitario Interno','Desparasitante para perros y gatos',5200.00,2,'IN_STOCK_PRODUCT',1,'Drontal','PHARMACY_PRODUCT','/images/AntiparasitarioInterno.jpg','ACTIVED_PRODUCT'),(16,'Juguete Mordedor','Juguete resistente para limpieza dental',3600.00,4,'IN_STOCK_PRODUCT',2,'Kong','SUPPLIES_PRODUCT','/images/JugueteMordedor.jpg','ACTIVED_PRODUCT'),(17,'Croquetas Gato Kitten','Alimento especial para gatitos en crecimiento',10500.00,3,'IN_STOCK_PRODUCT',3,'Whiskas','FOOD_PRODUCT','/images/CroquetasGatoKitten.jpg','ACTIVED_PRODUCT'),(18,'Vitaminas Mascotas','Suplemento vitamínico para perros y gatos',6300.00,1,'IN_STOCK_PRODUCT',2,'Nutrivital','PHARMACY_PRODUCT','/images/VitaminasMascotas.jpg','INACTIVED_PRODUCT'),(19,'Transportadora Pequeña','Jaula para transporte de mascotas pequeñas',9800.00,5,'IN_STOCK_PRODUCT',3,'Petmate','SUPPLIES_PRODUCT','/images/TransportadoraPequeña.jpg','ACTIVED_PRODUCT'),(20,'Croquetas Perro Raza Pequeña','Alimento balanceado para perros pequeños',11900.00,2,'IN_STOCK_PRODUCT',3,'Purina','FOOD_PRODUCT','/images/CroquetasPerroRazaPequeña.jpg','ACTIVED_PRODUCT'),(21,'Crema Dermatológica','Tratamiento para problemas de piel',4700.00,4,'IN_STOCK_PRODUCT',2,'Dermil','PHARMACY_PRODUCT','/images/CremaDermatológica.jpg','ACTIVED_PRODUCT'),(22,'Arnés Reflectante','Arnés de seguridad para paseos nocturnos',5500.00,3,'IN_STOCK_PRODUCT',4,'SafePet','SUPPLIES_PRODUCT','/images/ArnesReflectante.jpg','ACTIVED_PRODUCT'),(23,'Croquetas Gato Esterilizado','Alimento para gatos esterilizados',12300.00,1,'IN_STOCK_PRODUCT',3,'Royal Canin','FOOD_PRODUCT','/images/CroquetasGatoEsterilizado.png','ACTIVED_PRODUCT'),(24,'Colageno Articular','Suplemento para salud articular',8200.00,2,'IN_STOCK_PRODUCT',2,'Arthrovet','PHARMACY_PRODUCT','/images/ColagenoArticular.jpg','INACTIVED_PRODUCT'),(25,'Rascador para Gatos','Torre de juego y rascado para gatos',17600.00,5,'IN_STOCK_PRODUCT',5,'CatPlay','SUPPLIES_PRODUCT','/images/RascadorparaGatos.jpg','ACTIVED_PRODUCT'),(26,'Croquetas Perro Adulto Light','Alimento para perros con control de peso',12700.00,3,'IN_STOCK_PRODUCT',3,'Eukanuba','FOOD_PRODUCT','/images/CroquetasPerroAdultoLight.jpg','ACTIVED_PRODUCT'),(27,'Gotas Oftálmicas','Tratamiento para problemas oculares',3900.00,1,'IN_STOCK_PRODUCT',1,'Ocuvet','PHARMACY_PRODUCT','/images/GotasOftálmicas.jpg','ACTIVED_PRODUCT'),(28,'Cepillo para Mascotas','Cepillo de doble cara para pelaje',4200.00,4,'IN_STOCK_PRODUCT',2,'FurRemover','SUPPLIES_PRODUCT','/images/CepilloparaMascotas.jpg','ACTIVED_PRODUCT'),(29,'Croquetas Gato Sensible','Alimento para gatos con sistema digestivo sensible',13500.00,2,'IN_STOCK_PRODUCT',3,'Pro Plan','FOOD_PRODUCT','/images/CroquetasGatoSensible.jpg','ACTIVED_PRODUCT'),(30,'Jarabe para Tos','Tratamiento para problemas respiratorios',5600.00,5,'IN_STOCK_PRODUCT',2,'Respivit','PHARMACY_PRODUCT','/images/JarabeparaTos.jpg','INACTIVED_PRODUCT'),(31,'Pelota Interactiva','Juguete dispensador de premios',6800.00,3,'IN_STOCK_PRODUCT',3,'ChewPlay','SUPPLIES_PRODUCT','/images/PelotaInteractiva.jpg','ACTIVED_PRODUCT'),(32,'Croquetas Perro Hipoalergénico','Alimento para perros con alergias alimentarias',14300.00,1,'IN_STOCK_PRODUCT',3,'Hills','FOOD_PRODUCT','/images/CroquetasPerroHipoalergénico.jpg','ACTIVED_PRODUCT'),(33,'Antibiótico Felino','Medicamento para infecciones en gatos',7500.00,4,'IN_STOCK_PRODUCT',2,'Vetmedic','PHARMACY_PRODUCT','/images/AntibióticoFelino.png','ACTIVED_PRODUCT'),(34,'Bebedero Automático','Dispensador de agua con filtro',11200.00,2,'IN_STOCK_PRODUCT',4,'PetWater','SUPPLIES_PRODUCT','/images/BebederoAutomático.jpg','ACTIVED_PRODUCT'),(35,'Croquetas Gato Urinary','Alimento para salud urinaria',13800.00,5,'IN_STOCK_PRODUCT',3,'Royal Canin','FOOD_PRODUCT','/images/CroquetasGatoUrinary.png','ACTIVED_PRODUCT'),(36,'Tranquilizante Natural','Suplemento calmante para mascotas nerviosas',6100.00,3,'IN_STOCK_PRODUCT',2,'Calmapet','PHARMACY_PRODUCT','/images/Tranquilizante Natural.jpg','ACTIVED_PRODUCT'),(37,'Juguete para Adiestramiento','Silbato y clicker de entrenamiento',3300.00,1,'IN_STOCK_PRODUCT',1,'TrainPet','SUPPLIES_PRODUCT','/images/JugueteparaAdiestramiento.jpg','ACTIVED_PRODUCT'),(38,'Croquetas Perro Activo','Alimento para perros con alta actividad',13200.00,4,'IN_STOCK_PRODUCT',3,'Purina','FOOD_PRODUCT','/images/CroquetasPerroActivo.jpg','ACTIVED_PRODUCT'),(39,'Pomada Cicatrizante','Crema para heridas y cicatrización',4400.00,2,'IN_STOCK_PRODUCT',2,'Vetcicatril','PHARMACY_PRODUCT','/images/PomadaCicatrizante.jpg','ACTIVED_PRODUCT'),(40,'Lazo de Paseo','Correa de nylon resistente',5700.00,5,'IN_STOCK_PRODUCT',3,'WalkDog','SUPPLIES_PRODUCT','/images/LazodePaseo.jpg','ACTIVED_PRODUCT'),(41,'Croquetas Gato Performance','Alimento para gatos deportivos',14500.00,3,'IN_STOCK_PRODUCT',3,'Pro Plan','FOOD_PRODUCT','/images/CroquetasGatoPerformance.jpg','ACTIVED_PRODUCT'),(42,'Antiinflamatorio','Medicamento para reducir inflamación',7800.00,1,'IN_STOCK_PRODUCT',2,'Rimadyl','PHARMACY_PRODUCT','/images/Antiinflamatorio.jpg','INACTIVED_PRODUCT'),(43,'Chaleco Reflectivo','Chaleco de seguridad para mascotas',6600.00,4,'IN_STOCK_PRODUCT',4,'SafePet','SUPPLIES_PRODUCT','/images/ChalecoReflectivo.jpg','ACTIVED_PRODUCT'),(44,'Croquetas Perro Cachorro Raza Grande','Alimento para cachorros de razas grandes',15200.00,2,'IN_STOCK_PRODUCT',3,'Eukanuba','FOOD_PRODUCT','/images/CroquetasPerroCachorroRazaGrande.png','ACTIVED_PRODUCT'),(45,'Glucosamine Canino','Suplemento para salud de articulaciones y movilidad',9800.00,5,'IN_STOCK_PRODUCT',2,'JointCare','PHARMACY_PRODUCT','/images/GlucosamineCanino.jpg','ACTIVED_PRODUCT'),(46,'Torre Scratcher Deluxe','Árbol rascador multinível para gatos con zona de descanso',24500.00,3,'IN_STOCK_PRODUCT',5,'FelineWorld','SUPPLIES_PRODUCT','/images/TorreScratcherDeluxe.png','ACTIVED_PRODUCT'),(47,'Croquetas Línea Professional','Alimento premium para perros de trabajo y alta performance',18700.00,1,'IN_STOCK_PRODUCT',4,'Acana','FOOD_PRODUCT','/images/CroquetasLíneaProfessional.jpg','ACTIVED_PRODUCT'),(48,'Kit de Emergencia Veterinario','Maletín con implementos básicos para primeros auxilios',22300.00,4,'IN_STOCK_PRODUCT',3,'VetSafe','SUPPLIES_PRODUCT','images/KitdeEmergenciaVeterinario.jpg','ACTIVED_PRODUCT'),(49,'Óleo de Cannabis Veterinario','Suplemento natural para manejo del dolor y ansiedad',15600.00,2,'IN_STOCK_PRODUCT',1,'NaturePet','PHARMACY_PRODUCT','images/OleodeCannabisVeterinario.jpg','ACTIVED_PRODUCT'),(50,'Dispensador de Premios Inteligente','Juguete interactivo con dispensador de snacks controlado por APP',27800.00,5,'IN_STOCK_PRODUCT',4,'SmartPet','SUPPLIES_PRODUCT','/images/DispensadordePremiosInteligente.jpg','INACTIVED_PRODUCT');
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

-- Dump completed on 2024-12-16 11:19:50
