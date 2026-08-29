CREATE DATABASE  IF NOT EXISTS `ProjekatV1` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;
USE `ProjekatV1`;
-- MySQL dump 10.13  Distrib 8.0.36, for Linux (x86_64)
--
-- Host: localhost    Database: ProjekatV1
-- ------------------------------------------------------
-- Server version	5.5.5-10.6.22-MariaDB-0ubuntu0.22.04.1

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
-- Table structure for table `artikal`
--

DROP TABLE IF EXISTS `artikal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `artikal` (
  `idA` int(11) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(45) NOT NULL,
  `opis` varchar(45) NOT NULL,
  `cijena` double NOT NULL,
  `popust` double NOT NULL,
  `idKatFK` int(11) NOT NULL,
  `IdKorFK` int(11) NOT NULL,
  PRIMARY KEY (`idA`),
  KEY `IdKat_idx` (`idKatFK`),
  KEY `idK_idx` (`IdKorFK`),
  CONSTRAINT `fk_artikal_kategorija` FOREIGN KEY (`idKatFK`) REFERENCES `kategorija` (`IdKat`) ON DELETE NO ACTION ON UPDATE CASCADE,
  CONSTRAINT `fk_artikal_korisnik` FOREIGN KEY (`IdKorFK`) REFERENCES `korisnik` (`idKor`) ON DELETE NO ACTION ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `artikal`
--

LOCK TABLES `artikal` WRITE;
/*!40000 ALTER TABLE `artikal` DISABLE KEYS */;
INSERT INTO `artikal` VALUES (1,'Telefon X','128GB, crni',65000,0.1,3,1),(2,'Slusalice Pro','bezicne',9000,0.05,4,1),(3,'Lopta','fudbalska',2500,0,2,2),(4,'Pametni sat','sport',14000,0.15,1,3);
/*!40000 ALTER TABLE `artikal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `grad`
--

DROP TABLE IF EXISTS `grad`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `grad` (
  `idG` int(11) NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(45) NOT NULL,
  PRIMARY KEY (`idG`),
  UNIQUE KEY `Naziv_UNIQUE` (`Naziv`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `grad`
--

LOCK TABLES `grad` WRITE;
/*!40000 ALTER TABLE `grad` DISABLE KEYS */;
INSERT INTO `grad` VALUES (1,'Beograd'),(3,'Niš'),(2,'Novi Sad');
/*!40000 ALTER TABLE `grad` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `internetKorpa`
--

DROP TABLE IF EXISTS `internetKorpa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `internetKorpa` (
  `idIntKor` int(11) NOT NULL AUTO_INCREMENT,
  `cijena` double NOT NULL,
  `idKorFK` int(11) NOT NULL,
  PRIMARY KEY (`idIntKor`),
  KEY `fk_internetKorpa_korisnik_idx` (`idKorFK`),
  CONSTRAINT `fk_internetKorpa_korisnik` FOREIGN KEY (`idKorFK`) REFERENCES `korisnik` (`idKor`) ON DELETE NO ACTION ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `internetKorpa`
--

LOCK TABLES `internetKorpa` WRITE;
/*!40000 ALTER TABLE `internetKorpa` DISABLE KEYS */;
INSERT INTO `internetKorpa` VALUES (1,0,1),(2,13550,2),(3,58500,3);
/*!40000 ALTER TABLE `internetKorpa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kategorija`
--

DROP TABLE IF EXISTS `kategorija`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `kategorija` (
  `IdKat` int(11) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(45) NOT NULL,
  `idKatPar` int(11) DEFAULT NULL,
  PRIMARY KEY (`IdKat`),
  KEY `IdKatPar_idx` (`idKatPar`),
  CONSTRAINT `fk_kategorija_kategorija` FOREIGN KEY (`idKatPar`) REFERENCES `kategorija` (`IdKat`) ON DELETE NO ACTION ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kategorija`
--

LOCK TABLES `kategorija` WRITE;
/*!40000 ALTER TABLE `kategorija` DISABLE KEYS */;
INSERT INTO `kategorija` VALUES (1,'Elektronika',NULL),(2,'Sport',NULL),(3,'Telefoni',1),(4,'Dodaci',1);
/*!40000 ALTER TABLE `kategorija` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `korisnik`
--

DROP TABLE IF EXISTS `korisnik`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `korisnik` (
  `idKor` int(11) NOT NULL AUTO_INCREMENT,
  `korisnickoIme` varchar(45) NOT NULL,
  `sifra` varchar(45) NOT NULL,
  `ime` varchar(45) NOT NULL,
  `prezime` varchar(45) NOT NULL,
  `adresa` varchar(45) NOT NULL,
  `stanjeNovca` double NOT NULL,
  `idGFK` int(11) NOT NULL,
  PRIMARY KEY (`idKor`),
  UNIQUE KEY `korisnickoIme_UNIQUE` (`korisnickoIme`),
  KEY `fk_korisnik_grad_idx` (`idGFK`),
  CONSTRAINT `fk_korisnik_grad` FOREIGN KEY (`idGFK`) REFERENCES `grad` (`idG`) ON DELETE NO ACTION ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `korisnik`
--

LOCK TABLES `korisnik` WRITE;
/*!40000 ALTER TABLE `korisnik` DISABLE KEYS */;
INSERT INTO `korisnik` VALUES (1,'luka','pass123','Luka','Mijovic','Bulevar 1',25000,1),(2,'ana','ana123','Ana','Jovic','Dunavska 5',12000.5,2),(3,'marko','mk123','Marko','Ilic','Niska 10',8000,3);
/*!40000 ALTER TABLE `korisnik` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `korisnik_uloga`
--

DROP TABLE IF EXISTS `korisnik_uloga`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `korisnik_uloga` (
  `idKorFK` int(11) NOT NULL,
  `idUFK` int(11) NOT NULL,
  PRIMARY KEY (`idKorFK`,`idUFK`),
  KEY `fk_ku_uloga` (`idUFK`),
  CONSTRAINT `fk_ku_korisnik` FOREIGN KEY (`idKorFK`) REFERENCES `korisnik` (`idKor`) ON DELETE CASCADE,
  CONSTRAINT `fk_ku_uloga` FOREIGN KEY (`idUFK`) REFERENCES `uloga` (`idU`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `korisnik_uloga`
--

LOCK TABLES `korisnik_uloga` WRITE;
/*!40000 ALTER TABLE `korisnik_uloga` DISABLE KEYS */;
INSERT INTO `korisnik_uloga` VALUES (1,1),(1,2),(2,2),(3,2);
/*!40000 ALTER TABLE `korisnik_uloga` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `korpaStavka`
--

DROP TABLE IF EXISTS `korpaStavka`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `korpaStavka` (
  `idIntKorFK` int(11) NOT NULL,
  `idAFK` int(11) NOT NULL,
  `kolicina` int(11) NOT NULL,
  `idKorSta` int(11) NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`idKorSta`),
  KEY `fk_korpaStavka_artikal_idx` (`idAFK`),
  CONSTRAINT `fk_korpaStavka_artikal` FOREIGN KEY (`idAFK`) REFERENCES `artikal` (`idA`) ON DELETE NO ACTION ON UPDATE CASCADE,
  CONSTRAINT `fk_korpaStavka_internetKorpa` FOREIGN KEY (`idIntKorFK`) REFERENCES `internetKorpa` (`idIntKor`) ON DELETE NO ACTION ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `korpaStavka`
--

LOCK TABLES `korpaStavka` WRITE;
/*!40000 ALTER TABLE `korpaStavka` DISABLE KEYS */;
INSERT INTO `korpaStavka` VALUES (2,2,1,1),(2,3,2,2),(3,1,1,3);
/*!40000 ALTER TABLE `korpaStavka` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `listaZelja`
--

DROP TABLE IF EXISTS `listaZelja`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `listaZelja` (
  `idLZ` int(11) NOT NULL AUTO_INCREMENT,
  `datumKreiranja` date NOT NULL,
  `idKorFK` int(11) NOT NULL,
  PRIMARY KEY (`idLZ`),
  KEY `fk_listaZelja_korisnik_idx` (`idKorFK`),
  CONSTRAINT `fk_listaZelja_korisnik` FOREIGN KEY (`idKorFK`) REFERENCES `korisnik` (`idKor`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `listaZelja`
--

LOCK TABLES `listaZelja` WRITE;
/*!40000 ALTER TABLE `listaZelja` DISABLE KEYS */;
INSERT INTO `listaZelja` VALUES (1,'2026-02-20',1),(2,'2026-02-21',2);
/*!40000 ALTER TABLE `listaZelja` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `listaZeljaStavka`
--

DROP TABLE IF EXISTS `listaZeljaStavka`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `listaZeljaStavka` (
  `idLZSta` int(11) NOT NULL AUTO_INCREMENT,
  `vrijemeKreiranja` datetime NOT NULL,
  `idAFK` int(11) NOT NULL,
  `idLZFK` int(11) NOT NULL,
  PRIMARY KEY (`idLZSta`),
  KEY `fk_listaZeljaStavka_artikal_idx` (`idAFK`),
  KEY `fk_listaZeljaStavka_listaZelja_idx` (`idLZFK`),
  CONSTRAINT `fk_listaZeljaStavka_artikal` FOREIGN KEY (`idAFK`) REFERENCES `artikal` (`idA`) ON DELETE NO ACTION ON UPDATE CASCADE,
  CONSTRAINT `fk_listaZeljaStavka_listaZelja` FOREIGN KEY (`idLZFK`) REFERENCES `listaZelja` (`idLZ`) ON DELETE NO ACTION ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `listaZeljaStavka`
--

LOCK TABLES `listaZeljaStavka` WRITE;
/*!40000 ALTER TABLE `listaZeljaStavka` DISABLE KEYS */;
INSERT INTO `listaZeljaStavka` VALUES (1,'2026-02-20 12:30:00',4,1),(2,'2026-02-21 18:10:00',1,2);
/*!40000 ALTER TABLE `listaZeljaStavka` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `narudzbina`
--

DROP TABLE IF EXISTS `narudzbina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `narudzbina` (
  `idN` int(11) NOT NULL AUTO_INCREMENT,
  `cijena` double NOT NULL,
  `vrijeme` datetime NOT NULL,
  `adresa` varchar(45) NOT NULL,
  `idKorFK` int(11) NOT NULL,
  `idGFK` int(11) NOT NULL,
  PRIMARY KEY (`idN`),
  KEY `fk_narudzbina_korisnik_idx` (`idKorFK`),
  KEY `fk_narudzbina_grad_idx` (`idGFK`),
  CONSTRAINT `fk_narudzbina_grad` FOREIGN KEY (`idGFK`) REFERENCES `grad` (`idG`) ON DELETE NO ACTION ON UPDATE CASCADE,
  CONSTRAINT `fk_narudzbina_korisnik` FOREIGN KEY (`idKorFK`) REFERENCES `korisnik` (`idKor`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `narudzbina`
--

LOCK TABLES `narudzbina` WRITE;
/*!40000 ALTER TABLE `narudzbina` DISABLE KEYS */;
INSERT INTO `narudzbina` VALUES (1,14000,'2026-02-22 14:05:00','Bulevar 1',1,1),(2,11500,'2026-02-23 10:20:00','Dunavska 5',2,2);
/*!40000 ALTER TABLE `narudzbina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `narudzbinaStavka`
--

DROP TABLE IF EXISTS `narudzbinaStavka`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `narudzbinaStavka` (
  `idNarSta` int(11) NOT NULL AUTO_INCREMENT,
  `idNFK` int(11) NOT NULL,
  `idAFK` int(11) NOT NULL,
  `kolicina` int(11) NOT NULL,
  `jedinicnaCijena` double NOT NULL,
  PRIMARY KEY (`idNarSta`),
  KEY `fk_narudzbinaStavka_artikal_idx` (`idAFK`),
  KEY `fk_narudzbinaStavka_narudzbina_idx` (`idNFK`),
  CONSTRAINT `fk_narudzbinaStavka_artikal` FOREIGN KEY (`idAFK`) REFERENCES `artikal` (`idA`) ON DELETE NO ACTION ON UPDATE CASCADE,
  CONSTRAINT `fk_narudzbinaStavka_narudzbina` FOREIGN KEY (`idNFK`) REFERENCES `narudzbina` (`idN`) ON DELETE NO ACTION ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `narudzbinaStavka`
--

LOCK TABLES `narudzbinaStavka` WRITE;
/*!40000 ALTER TABLE `narudzbinaStavka` DISABLE KEYS */;
INSERT INTO `narudzbinaStavka` VALUES (1,1,4,1,14000),(2,2,2,1,9000),(3,2,3,1,2500);
/*!40000 ALTER TABLE `narudzbinaStavka` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `transakcija`
--

DROP TABLE IF EXISTS `transakcija`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `transakcija` (
  `idT` int(11) NOT NULL AUTO_INCREMENT,
  `idNFK` int(11) NOT NULL,
  `suma` double NOT NULL,
  `vrijemePlacanja` datetime NOT NULL,
  PRIMARY KEY (`idT`),
  KEY `fk_transakcija_narudzbina_idx` (`idNFK`),
  CONSTRAINT `fk_transakcija_narudzbina` FOREIGN KEY (`idNFK`) REFERENCES `narudzbina` (`idN`) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `transakcija`
--

LOCK TABLES `transakcija` WRITE;
/*!40000 ALTER TABLE `transakcija` DISABLE KEYS */;
INSERT INTO `transakcija` VALUES (1,1,14000,'2026-02-22 14:06:10'),(2,2,11500,'2026-02-23 10:21:05');
/*!40000 ALTER TABLE `transakcija` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `uloga`
--

DROP TABLE IF EXISTS `uloga`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `uloga` (
  `idU` int(11) NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(45) NOT NULL,
  PRIMARY KEY (`idU`),
  UNIQUE KEY `Naziv_UNIQUE` (`Naziv`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `uloga`
--

LOCK TABLES `uloga` WRITE;
/*!40000 ALTER TABLE `uloga` DISABLE KEYS */;
INSERT INTO `uloga` VALUES (1,'administator'),(2,'korisnik');
/*!40000 ALTER TABLE `uloga` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-02-27 15:59:35
