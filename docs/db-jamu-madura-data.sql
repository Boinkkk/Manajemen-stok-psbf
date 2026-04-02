-- MySQL dump 10.13  Distrib 8.0.30, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: db_jamu_madura
-- ------------------------------------------------------
-- Server version	8.0.30

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `audit_trail`
--

DROP TABLE IF EXISTS `audit_trail`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audit_trail` (
  `id_audit` bigint NOT NULL AUTO_INCREMENT,
  `id_pengguna` bigint DEFAULT NULL,
  `aksi` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `modul` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `data_lama` json DEFAULT NULL,
  `data_baru` json DEFAULT NULL,
  `ip_address` varchar(45) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `waktu_aksi` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_audit`),
  KEY `idx_audit_pengguna` (`id_pengguna`),
  KEY `idx_audit_modul` (`modul`),
  KEY `idx_audit_waktu` (`waktu_aksi`),
  CONSTRAINT `fk_audit_pengguna` FOREIGN KEY (`id_pengguna`) REFERENCES `pengguna` (`id_pengguna`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audit_trail`
--

LOCK TABLES `audit_trail` WRITE;
/*!40000 ALTER TABLE `audit_trail` DISABLE KEYS */;
/*!40000 ALTER TABLE `audit_trail` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `batch`
--

DROP TABLE IF EXISTS `batch`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `batch` (
  `id_batch` bigint NOT NULL,
  `id_produk` bigint DEFAULT NULL,
  `nomor_batch` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `tanggal_produksi` date DEFAULT NULL,
  `tanggal_expired` date NOT NULL,
  `keterangan` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_batch`),
  UNIQUE KEY `uq_batch_produk` (`id_produk`,`nomor_batch`),
  KEY `idx_batch_produk` (`id_produk`),
  KEY `idx_batch_expired` (`tanggal_expired`),
  CONSTRAINT `fk_batch_produk` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `batch`
--

LOCK TABLES `batch` WRITE;
/*!40000 ALTER TABLE `batch` DISABLE KEYS */;
INSERT INTO `batch` (`id_batch`, `id_produk`, `nomor_batch`, `tanggal_produksi`, `tanggal_expired`, `keterangan`, `created_at`) VALUES (1,1,'BCH-001-2024-01','2024-01-10','2026-01-10','Produksi reguler Januari 2024','2026-04-01 16:24:46'),(2,1,'BCH-001-2024-07','2024-07-15','2026-07-15','Produksi reguler Juli 2024','2026-04-01 16:24:46'),(3,1,'BCH-001-2025-01','2025-01-20','2027-01-20','Produksi reguler Januari 2025','2026-04-01 16:24:46'),(4,2,'BCH-002-2024-02','2024-02-05','2026-02-05','Produksi reguler Februari 2024','2026-04-01 16:24:46'),(5,2,'BCH-002-2024-08','2024-08-10','2026-08-10','Produksi reguler Agustus 2024','2026-04-01 16:24:46'),(6,2,'BCH-002-2025-02','2025-02-12','2027-02-12','Produksi reguler Februari 2025','2026-04-01 16:24:46'),(7,3,'BCH-003-2024-03','2024-03-01','2026-03-01','Produksi reguler Maret 2024','2026-04-01 16:24:46'),(8,3,'BCH-003-2025-03','2025-03-05','2027-03-05','Produksi reguler Maret 2025','2026-04-01 16:24:46'),(9,4,'BCH-004-2024-04','2024-04-20','2026-04-20','Produksi reguler April 2024','2026-04-01 16:24:46'),(10,4,'BCH-004-2025-04','2025-04-15','2027-04-15','Produksi reguler April 2025','2026-04-01 16:24:46'),(11,5,'BCH-005-2024-03','2024-03-15','2025-09-15','Batch cair Maret 2024 - segera habis','2026-04-01 16:24:46'),(12,5,'BCH-005-2024-09','2024-09-01','2026-03-01','Batch cair September 2024','2026-04-01 16:24:46'),(13,5,'BCH-005-2025-03','2025-03-10','2026-09-10','Batch cair Maret 2025','2026-04-01 16:24:46'),(14,6,'BCH-006-2024-04','2024-04-10','2025-10-10','Batch cair April 2024 - mendekati expired','2026-04-01 16:24:46'),(15,6,'BCH-006-2025-01','2025-01-05','2026-07-05','Batch cair Januari 2025','2026-04-01 16:24:46'),(16,7,'BCH-007-2024-06','2024-06-01','2026-06-01','Produksi reguler Juni 2024','2026-04-01 16:24:46'),(17,7,'BCH-007-2025-01','2025-01-15','2027-01-15','Produksi reguler Januari 2025','2026-04-01 16:24:46'),(18,8,'BCH-008-2024-07','2024-07-01','2026-01-01','Batch laktasi Juli 2024','2026-04-01 16:24:46'),(19,8,'BCH-008-2025-02','2025-02-01','2026-08-01','Batch laktasi Februari 2025','2026-04-01 16:24:46'),(20,9,'BCH-009-2024-05','2024-05-10','2026-05-10','Produksi kapsul Mei 2024','2026-04-01 16:24:46'),(21,9,'BCH-009-2025-05','2025-05-10','2027-05-10','Produksi kapsul Mei 2025','2026-04-01 16:24:46'),(22,10,'BCH-010-2024-06','2024-06-20','2026-06-20','Produksi kapsul Juni 2024','2026-04-01 16:24:46'),(23,10,'BCH-010-2025-06','2025-06-20','2027-06-20','Produksi kapsul Juni 2025','2026-04-01 16:24:46'),(24,11,'BCH-011-2024-07','2024-07-05','2026-07-05','Batch vitalitas Juli 2024','2026-04-01 16:24:46'),(25,11,'BCH-011-2025-01','2025-01-25','2027-01-25','Batch vitalitas Januari 2025','2026-04-01 16:24:46'),(26,12,'BCH-012-2024-08','2024-08-15','2026-08-15','Produksi kapsul Agustus 2024','2026-04-01 16:24:46'),(27,12,'BCH-012-2025-02','2025-02-20','2027-02-20','Produksi kapsul Februari 2025','2026-04-01 16:24:46'),(28,13,'BCH-013-2024-01','2024-01-20','2026-01-20','Produksi pil Januari 2024','2026-04-01 16:24:46'),(29,13,'BCH-013-2024-10','2024-10-01','2026-10-01','Produksi pil Oktober 2024','2026-04-01 16:24:46'),(30,13,'BCH-013-2025-04','2025-04-01','2027-04-01','Produksi pil April 2025','2026-04-01 16:24:46'),(31,14,'BCH-014-2024-02','2024-02-10','2026-02-10','Produksi pil Februari 2024','2026-04-01 16:24:46'),(32,14,'BCH-014-2025-02','2025-02-10','2027-02-10','Produksi pil Februari 2025','2026-04-01 16:24:46'),(33,15,'BCH-015-2024-01','2024-01-05','2026-01-05','Produksi instan Januari 2024','2026-04-01 16:24:46'),(34,15,'BCH-015-2024-07','2024-07-10','2026-07-10','Produksi instan Juli 2024','2026-04-01 16:24:46'),(35,15,'BCH-015-2025-01','2025-01-10','2027-01-10','Produksi instan Januari 2025','2026-04-01 16:24:46'),(36,16,'BCH-016-2024-03','2024-03-20','2026-03-20','Produksi instan Maret 2024','2026-04-01 16:24:46'),(37,16,'BCH-016-2025-03','2025-03-20','2027-03-20','Produksi instan Maret 2025','2026-04-01 16:24:46'),(38,17,'BCH-017-2024-04','2024-04-05','2026-04-05','Produksi instan April 2024','2026-04-01 16:24:46'),(39,17,'BCH-017-2025-04','2025-04-05','2027-04-05','Produksi instan April 2025','2026-04-01 16:24:46'),(40,18,'BCH-018-2024-06','2024-06-15','2026-06-15','Paket mix Juni 2024','2026-04-01 16:24:46'),(41,18,'BCH-018-2025-06','2025-06-15','2027-06-15','Paket mix Juni 2025','2026-04-01 16:24:46'),(42,19,'BCH-019-2024-05','2024-05-01','2026-05-01','Panen Mei 2024 - kualitas premium','2026-04-01 16:24:46'),(43,19,'BCH-019-2024-11','2024-11-01','2026-11-01','Panen November 2024','2026-04-01 16:24:46'),(44,20,'BCH-020-2024-06','2024-06-10','2026-06-10','Panen Juni 2024','2026-04-01 16:24:46'),(45,20,'BCH-020-2025-01','2025-01-08','2027-01-08','Panen Januari 2025','2026-04-01 16:24:46'),(46,21,'BCH-021-2024-07','2024-07-20','2026-07-20','Panen Juli 2024','2026-04-01 16:24:46'),(47,21,'BCH-021-2025-02','2025-02-15','2027-02-15','Panen Februari 2025','2026-04-01 16:24:46'),(48,22,'BCH-022-2024-08','2024-08-05','2026-08-05','Panen Agustus 2024','2026-04-01 16:24:46'),(49,22,'BCH-022-2025-03','2025-03-01','2027-03-01','Panen Maret 2025','2026-04-01 16:24:46'),(50,23,'BCH-023-2024-09','2024-09-10','2026-03-10','Produksi minuman September 2024','2026-04-01 16:24:46'),(51,23,'BCH-023-2025-03','2025-03-15','2026-09-15','Produksi minuman Maret 2025','2026-04-01 16:24:46'),(52,24,'BCH-024-2024-10','2024-10-01','2026-04-01','Produksi uwuh Oktober 2024','2026-04-01 16:24:46'),(53,24,'BCH-024-2025-04','2025-04-01','2026-10-01','Produksi uwuh April 2025','2026-04-01 16:24:46'),(54,25,'BCH-025-2024-09','2024-09-20','2026-09-20','Produksi teh September 2024','2026-04-01 16:24:46'),(55,25,'BCH-025-2025-03','2025-03-25','2027-03-25','Produksi teh Maret 2025','2026-04-01 16:24:46'),(56,26,'BCH-026-2024-08','2024-08-20','2027-08-20','Produksi minyak Agustus 2024','2026-04-01 16:24:46'),(57,26,'BCH-026-2025-02','2025-02-25','2028-02-25','Produksi minyak Februari 2025','2026-04-01 16:24:46'),(58,27,'BCH-027-2024-09','2024-09-05','2027-09-05','Produksi telon September 2024','2026-04-01 16:24:46'),(59,27,'BCH-027-2025-03','2025-03-08','2028-03-08','Produksi telon Maret 2025','2026-04-01 16:24:46'),(60,28,'BCH-028-2024-10','2024-10-15','2027-10-15','Produksi minyak urut Oktober 2024','2026-04-01 16:24:46'),(61,28,'BCH-028-2025-04','2025-04-20','2028-04-20','Produksi minyak urut April 2025','2026-04-01 16:24:46');
/*!40000 ALTER TABLE `batch` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detail_order`
--

DROP TABLE IF EXISTS `detail_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detail_order` (
  `id_detail_order` bigint NOT NULL AUTO_INCREMENT,
  `id_order` bigint DEFAULT NULL,
  `id_produk` bigint DEFAULT NULL,
  `jumlah_diminta` int NOT NULL,
  `jumlah_disetujui` int DEFAULT '0',
  `harga_satuan` decimal(15,2) NOT NULL DEFAULT '0.00',
  `subtotal` decimal(15,2) NOT NULL DEFAULT '0.00',
  `catatan` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_detail_order`),
  KEY `fk_detail_order_header` (`id_order`),
  KEY `fk_detail_order_produk` (`id_produk`),
  CONSTRAINT `fk_detail_order_header` FOREIGN KEY (`id_order`) REFERENCES `order_distribusi` (`id_order`),
  CONSTRAINT `fk_detail_order_produk` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`),
  CONSTRAINT `chk_detail_order_diminta` CHECK ((`jumlah_diminta` > 0)),
  CONSTRAINT `chk_detail_order_disetujui` CHECK ((`jumlah_disetujui` >= 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detail_order`
--

LOCK TABLES `detail_order` WRITE;
/*!40000 ALTER TABLE `detail_order` DISABLE KEYS */;
/*!40000 ALTER TABLE `detail_order` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_subtotal_order` BEFORE INSERT ON `detail_order` FOR EACH ROW BEGIN
    SET NEW.subtotal = NEW.jumlah_diminta * NEW.harga_satuan;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `detail_stok_keluar`
--

DROP TABLE IF EXISTS `detail_stok_keluar`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detail_stok_keluar` (
  `id_detail_keluar` bigint NOT NULL AUTO_INCREMENT,
  `id_stok_keluar` bigint DEFAULT NULL,
  `id_produk` bigint DEFAULT NULL,
  `id_batch` bigint DEFAULT NULL,
  `jumlah` int NOT NULL,
  `harga_jual` decimal(15,2) NOT NULL DEFAULT '0.00',
  `subtotal` decimal(15,2) NOT NULL DEFAULT '0.00',
  PRIMARY KEY (`id_detail_keluar`),
  KEY `idx_detail_keluar_prd` (`id_produk`),
  KEY `fk_detail_keluar_batch` (`id_batch`),
  KEY `fk_detail_keluar_header` (`id_stok_keluar`),
  CONSTRAINT `fk_detail_keluar_batch` FOREIGN KEY (`id_batch`) REFERENCES `batch` (`id_batch`),
  CONSTRAINT `fk_detail_keluar_header` FOREIGN KEY (`id_stok_keluar`) REFERENCES `stok_keluar` (`id_stok_keluar`),
  CONSTRAINT `fk_detail_keluar_produk` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`),
  CONSTRAINT `chk_detail_keluar_harga` CHECK ((`harga_jual` >= 0)),
  CONSTRAINT `chk_detail_keluar_jumlah` CHECK ((`jumlah` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detail_stok_keluar`
--

LOCK TABLES `detail_stok_keluar` WRITE;
/*!40000 ALTER TABLE `detail_stok_keluar` DISABLE KEYS */;
/*!40000 ALTER TABLE `detail_stok_keluar` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_subtotal_keluar` BEFORE INSERT ON `detail_stok_keluar` FOR EACH ROW BEGIN
    SET NEW.subtotal = NEW.jumlah * NEW.harga_jual;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_update_stok_keluar` AFTER INSERT ON `detail_stok_keluar` FOR EACH ROW BEGIN
    DECLARE stok_sekarang INT;

    SELECT stok_terkini INTO stok_sekarang
    FROM produk
    WHERE id_produk = NEW.id_produk;

    IF stok_sekarang < NEW.jumlah THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Stok tidak mencukupi untuk transaksi ini';
    END IF;

    UPDATE produk
    SET stok_terkini = stok_terkini - NEW.jumlah
    WHERE id_produk = NEW.id_produk;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `detail_stok_masuk`
--

DROP TABLE IF EXISTS `detail_stok_masuk`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detail_stok_masuk` (
  `id_detail_masuk` bigint NOT NULL AUTO_INCREMENT,
  `id_stok_masuk` bigint DEFAULT NULL,
  `id_produk` bigint DEFAULT NULL,
  `id_batch` bigint DEFAULT NULL,
  `jumlah` int NOT NULL,
  `harga_beli` decimal(15,2) NOT NULL DEFAULT '0.00',
  `subtotal` decimal(15,2) NOT NULL DEFAULT '0.00',
  PRIMARY KEY (`id_detail_masuk`),
  KEY `idx_detail_masuk_produk` (`id_produk`),
  KEY `fk_detail_masuk_batch` (`id_batch`),
  KEY `fk_detail_masuk_header` (`id_stok_masuk`),
  CONSTRAINT `fk_detail_masuk_batch` FOREIGN KEY (`id_batch`) REFERENCES `batch` (`id_batch`),
  CONSTRAINT `fk_detail_masuk_header` FOREIGN KEY (`id_stok_masuk`) REFERENCES `stok_masuk` (`id_stok_masuk`),
  CONSTRAINT `fk_detail_masuk_produk` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`),
  CONSTRAINT `chk_detail_masuk_harga` CHECK ((`harga_beli` >= 0)),
  CONSTRAINT `chk_detail_masuk_jumlah` CHECK ((`jumlah` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detail_stok_masuk`
--

LOCK TABLES `detail_stok_masuk` WRITE;
/*!40000 ALTER TABLE `detail_stok_masuk` DISABLE KEYS */;
/*!40000 ALTER TABLE `detail_stok_masuk` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_subtotal_masuk` BEFORE INSERT ON `detail_stok_masuk` FOR EACH ROW BEGIN
    SET NEW.subtotal = NEW.jumlah * NEW.harga_beli;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_update_stok_masuk` AFTER INSERT ON `detail_stok_masuk` FOR EACH ROW BEGIN
    UPDATE produk
    SET stok_terkini = stok_terkini + NEW.jumlah
    WHERE id_produk = NEW.id_produk;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `distributor`
--

DROP TABLE IF EXISTS `distributor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `distributor` (
  `id_distributor` bigint NOT NULL,
  `kode_distributor` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `nama_distributor` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `alamat` text COLLATE utf8mb4_unicode_ci,
  `telepon` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `kontak_person` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_distributor`),
  UNIQUE KEY `uq_kode_distributor` (`kode_distributor`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `distributor`
--

LOCK TABLES `distributor` WRITE;
/*!40000 ALTER TABLE `distributor` DISABLE KEYS */;
INSERT INTO `distributor` (`id_distributor`, `kode_distributor`, `nama_distributor`, `alamat`, `telepon`, `email`, `kontak_person`, `created_at`, `updated_at`) VALUES (1,'DIST-001','CV. Jaya Makmur Surabaya','Jl. Kapas Krampung No. 120, Surabaya, Jawa Timur 60131','031-5678901','jaya.makmur.sby@email.com','Bapak Rudy Hartono','2026-04-01 16:24:46','2026-04-01 16:24:46'),(2,'DIST-002','UD. Berkah Sejahtera Malang','Jl. S. Parman No. 58, Malang, Jawa Timur 65112','0341-445678','berkah.sejahtera@email.com','Ibu Dewi Lestari','2026-04-01 16:24:46','2026-04-01 16:24:46'),(3,'DIST-003','CV. Mitra Distribusi Madura','Jl. Trunojoyo No. 34, Bangkalan, Madura, Jawa Timur 69111','031-3095678','mitra.dist.madura@email.com','Bapak Syaiful Bahri','2026-04-01 16:24:46','2026-04-01 16:24:46'),(4,'DIST-004','PT. Nusantara Prima Distributor','Jl. Raya Darmo No. 156, Surabaya, Jawa Timur 60241','031-5623789','nusantara.prima@email.com','Bapak Budi Setiawan','2026-04-01 16:24:46','2026-04-01 16:24:46'),(5,'DIST-005','UD. Sumber Rezeki Sidoarjo','Jl. Raya Gedangan No. 45, Sidoarjo, Jawa Timur 61254','031-8912678','sumber.rezeki.sda@email.com','Ibu Wulandari','2026-04-01 16:24:46','2026-04-01 16:24:46'),(6,'DIST-006','CV. Agung Jaya Mojokerto','Jl. Raya Bypass No. 22, Mojokerto, Jawa Timur 61321','0321-334567','agung.jaya.mjk@email.com','Bapak Agung Prayitno','2026-04-01 16:24:46','2026-04-01 16:24:46'),(7,'DIST-007','UD. Karya Mandiri Gresik','Jl. Raya Duduksampeyan No. 8, Gresik, Jawa Timur 61162','031-3981234','karya.mandiri.gsk@email.com','Ibu Sari Indah','2026-04-01 16:24:46','2026-04-01 16:24:46'),(8,'DIST-008','PT. Herbal Nusantara Jakarta','Jl. Raya Bogor KM 28, Jakarta Timur, DKI Jakarta 13710','021-8712345','herbal.nusantara.jkt@email.com','Bapak Hendra Gunawan','2026-04-01 16:24:46','2026-04-01 16:24:46'),(9,'DIST-009','PT. Jaya Jaya','JL. K lemah lemah','0912818231','jayajaya@email.com','Ibu sari sari','2026-04-01 17:37:57','2026-04-01 17:37:57');
/*!40000 ALTER TABLE `distributor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kategori`
--

DROP TABLE IF EXISTS `kategori`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `kategori` (
  `id_kategori` bigint NOT NULL,
  `nama_kategori` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `deskripsi` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_kategori`),
  UNIQUE KEY `uq_kategori_nama` (`nama_kategori`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kategori`
--

LOCK TABLES `kategori` WRITE;
/*!40000 ALTER TABLE `kategori` DISABLE KEYS */;
INSERT INTO `kategori` (`id_kategori`, `nama_kategori`, `deskripsi`, `created_at`, `updated_at`) VALUES (1,'Jamu Serbuk','Produk jamu dalam bentuk serbuk siap seduh','2026-04-01 16:24:46','2026-04-01 16:24:46'),(2,'Jamu Cair','Produk jamu dalam bentuk cairan siap minum','2026-04-01 16:24:46','2026-04-01 16:24:46'),(3,'Jamu Kapsul','Produk jamu dalam bentuk kapsul','2026-04-01 16:24:46','2026-04-01 16:24:46'),(4,'Jamu Pil','Produk jamu dalam bentuk pil tradisional','2026-04-01 16:24:46','2026-04-01 16:24:46'),(5,'Jamu Instan','Produk jamu instan praktis dalam kemasan sachet','2026-04-01 16:24:46','2026-04-01 16:24:46'),(6,'Rempah Simplisia','Bahan baku rempah dan simplisia kering','2026-04-01 16:24:46','2026-04-01 16:24:46'),(7,'Minuman Herbal','Minuman berbasis herbal dan rempah pilihan','2026-04-01 16:24:46','2026-04-01 16:24:46'),(8,'Minyak Herbal','Minyak oles dan gosok berbahan herbal','2026-04-01 16:24:46','2026-04-01 16:24:46');
/*!40000 ALTER TABLE `kategori` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notifikasi`
--

DROP TABLE IF EXISTS `notifikasi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notifikasi` (
  `id_notifikasi` bigint NOT NULL AUTO_INCREMENT,
  `id_produk` bigint DEFAULT NULL,
  `id_pengguna` bigint DEFAULT NULL,
  `jenis` enum('stok_minimum','stok_habis','kedaluwarsa') COLLATE utf8mb4_unicode_ci NOT NULL,
  `pesan` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `status` enum('belum_dibaca','dibaca') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'belum_dibaca',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_notifikasi`),
  KEY `idx_notif_produk` (`id_produk`),
  KEY `idx_notif_status` (`status`),
  KEY `fk_notifikasi_pengguna` (`id_pengguna`),
  CONSTRAINT `fk_notifikasi_pengguna` FOREIGN KEY (`id_pengguna`) REFERENCES `pengguna` (`id_pengguna`),
  CONSTRAINT `fk_notifikasi_produk` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notifikasi`
--

LOCK TABLES `notifikasi` WRITE;
/*!40000 ALTER TABLE `notifikasi` DISABLE KEYS */;
INSERT INTO `notifikasi` (`id_notifikasi`, `id_produk`, `id_pengguna`, `jenis`, `pesan`, `status`, `created_at`) VALUES (1,5,1,'kedaluwarsa','Batch BCH-005-2024-03 produk \"Jamu Cair Galian Singset\" mendekati kedaluwarsa (2025-09-15)','belum_dibaca','2026-04-02 02:26:49'),(2,6,1,'kedaluwarsa','Batch BCH-006-2024-04 produk \"Jamu Cair Kudu Laos\" mendekati kedaluwarsa (2025-10-10)','belum_dibaca','2026-04-02 02:26:49'),(3,8,1,'kedaluwarsa','Batch BCH-008-2024-07 produk \"Jamu Cair Uyup-Uyup Laktasi\" mendekati kedaluwarsa (2026-01-01)','belum_dibaca','2026-04-02 02:26:49'),(4,15,1,'kedaluwarsa','Batch BCH-015-2024-01 produk \"Wedang Jahe Instan Madura\" mendekati kedaluwarsa (2026-01-05)','belum_dibaca','2026-04-02 02:26:49'),(5,1,1,'kedaluwarsa','Batch BCH-001-2024-01 produk \"Jamu Serbuk Beras Kencur Madura\" mendekati kedaluwarsa (2026-01-10)','belum_dibaca','2026-04-02 02:26:49'),(6,13,1,'kedaluwarsa','Batch BCH-013-2024-01 produk \"Pil Pahitan Cabe Puyang\" mendekati kedaluwarsa (2026-01-20)','belum_dibaca','2026-04-02 02:26:49'),(7,2,1,'kedaluwarsa','Batch BCH-002-2024-02 produk \"Jamu Serbuk Kunyit Asam\" mendekati kedaluwarsa (2026-02-05)','belum_dibaca','2026-04-02 02:26:49'),(8,14,1,'kedaluwarsa','Batch BCH-014-2024-02 produk \"Pil Kencur Adas Pulosari\" mendekati kedaluwarsa (2026-02-10)','belum_dibaca','2026-04-02 02:26:49'),(9,3,1,'kedaluwarsa','Batch BCH-003-2024-03 produk \"Jamu Serbuk Jahe Merah Madu\" mendekati kedaluwarsa (2026-03-01)','belum_dibaca','2026-04-02 02:26:49'),(10,5,1,'kedaluwarsa','Batch BCH-005-2024-09 produk \"Jamu Cair Galian Singset\" mendekati kedaluwarsa (2026-03-01)','belum_dibaca','2026-04-02 02:26:49'),(11,23,1,'kedaluwarsa','Batch BCH-023-2024-09 produk \"Minuman Herbal Rosella Madura\" mendekati kedaluwarsa (2026-03-10)','belum_dibaca','2026-04-02 02:26:49'),(12,16,1,'kedaluwarsa','Batch BCH-016-2024-03 produk \"Kunyit Asam Instan Sachet\" mendekati kedaluwarsa (2026-03-20)','belum_dibaca','2026-04-02 02:26:49'),(13,24,1,'kedaluwarsa','Batch BCH-024-2024-10 produk \"Wedang Uwuh Botol Siap Minum\" mendekati kedaluwarsa (2026-04-01)','belum_dibaca','2026-04-02 02:26:49'),(14,17,1,'kedaluwarsa','Batch BCH-017-2024-04 produk \"Temulawak Instan Sachet\" mendekati kedaluwarsa (2026-04-05)','belum_dibaca','2026-04-02 02:26:49'),(15,4,1,'kedaluwarsa','Batch BCH-004-2024-04 produk \"Jamu Serbuk Temulawak Plus\" mendekati kedaluwarsa (2026-04-20)','belum_dibaca','2026-04-02 02:26:49'),(16,19,1,'kedaluwarsa','Batch BCH-019-2024-05 produk \"Simplisia Jahe Merah Kering\" mendekati kedaluwarsa (2026-05-01)','belum_dibaca','2026-04-02 02:26:49');
/*!40000 ALTER TABLE `notifikasi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `order_distribusi`
--

DROP TABLE IF EXISTS `order_distribusi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_distribusi` (
  `id_order` bigint NOT NULL,
  `id_distributor` bigint DEFAULT NULL,
  `id_pengguna` bigint DEFAULT NULL,
  `nomor_order` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `tanggal_order` date NOT NULL,
  `tanggal_diproses` date DEFAULT NULL,
  `status` enum('pending','disetujui','ditolak','selesai') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'pending',
  `catatan` text COLLATE utf8mb4_unicode_ci,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_order`),
  UNIQUE KEY `uq_order_nomor` (`nomor_order`),
  KEY `idx_order_distributor` (`id_distributor`),
  KEY `idx_order_status` (`status`),
  KEY `idx_order_tanggal` (`tanggal_order`),
  KEY `fk_order_pengguna` (`id_pengguna`),
  CONSTRAINT `fk_order_distributor` FOREIGN KEY (`id_distributor`) REFERENCES `distributor` (`id_distributor`),
  CONSTRAINT `fk_order_pengguna` FOREIGN KEY (`id_pengguna`) REFERENCES `pengguna` (`id_pengguna`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_distribusi`
--

LOCK TABLES `order_distribusi` WRITE;
/*!40000 ALTER TABLE `order_distribusi` DISABLE KEYS */;
/*!40000 ALTER TABLE `order_distribusi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pengguna`
--

DROP TABLE IF EXISTS `pengguna`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pengguna` (
  `id_pengguna` bigint NOT NULL,
  `id_role` bigint DEFAULT NULL,
  `nama_lengkap` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `username` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `status` enum('aktif','nonaktif') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'aktif',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_pengguna`),
  UNIQUE KEY `uq_username` (`username`),
  UNIQUE KEY `uq_email` (`email`),
  KEY `fk_pengguna_role` (`id_role`),
  CONSTRAINT `fk_pengguna_role` FOREIGN KEY (`id_role`) REFERENCES `role` (`id_role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pengguna`
--

LOCK TABLES `pengguna` WRITE;
/*!40000 ALTER TABLE `pengguna` DISABLE KEYS */;
INSERT INTO `pengguna` (`id_pengguna`, `id_role`, `nama_lengkap`, `username`, `password`, `email`, `status`, `created_at`, `updated_at`) VALUES (1,1,'Firda Joyo','firdajoyo821','$2a$10$xmHIGW/ApUqsjIAm/6zG6ecdRJ9AQQGOYub32Mwpd2CTQcodNefGC','rahmawati4064@gmail.com','aktif','2026-04-01 15:47:28','2026-04-01 15:47:28');
/*!40000 ALTER TABLE `pengguna` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `produk`
--

DROP TABLE IF EXISTS `produk`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `produk` (
  `id_produk` bigint NOT NULL,
  `id_kategori` bigint DEFAULT NULL,
  `id_satuan` bigint DEFAULT NULL,
  `kode_produk` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `nama_produk` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `harga_satuan` decimal(15,2) NOT NULL DEFAULT '0.00',
  `stok_terkini` int NOT NULL DEFAULT '0',
  `stok_minimum` int NOT NULL DEFAULT '0',
  `deskripsi` text COLLATE utf8mb4_unicode_ci,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_produk`),
  UNIQUE KEY `uq_kode_produk` (`kode_produk`),
  UNIQUE KEY `uq_nama_produk` (`nama_produk`),
  KEY `idx_produk_kategori` (`id_kategori`),
  KEY `idx_produk_satuan` (`id_satuan`),
  KEY `idx_produk_stok` (`stok_terkini`),
  CONSTRAINT `fk_produk_kategori` FOREIGN KEY (`id_kategori`) REFERENCES `kategori` (`id_kategori`),
  CONSTRAINT `fk_produk_satuan` FOREIGN KEY (`id_satuan`) REFERENCES `satuan` (`id_satuan`),
  CONSTRAINT `chk_harga_satuan` CHECK ((`harga_satuan` >= 0)),
  CONSTRAINT `chk_stok_minimum` CHECK ((`stok_minimum` >= 0)),
  CONSTRAINT `chk_stok_terkini` CHECK ((`stok_terkini` >= 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `produk`
--

LOCK TABLES `produk` WRITE;
/*!40000 ALTER TABLE `produk` DISABLE KEYS */;
INSERT INTO `produk` (`id_produk`, `id_kategori`, `id_satuan`, `kode_produk`, `nama_produk`, `harga_satuan`, `stok_terkini`, `stok_minimum`, `deskripsi`, `created_at`, `updated_at`) VALUES (1,1,2,'PRD-001','Jamu Serbuk Beras Kencur Madura',8500.00,350,50,'Jamu serbuk beras kencur khas Madura, menyegarkan dan menghilangkan pegal','2026-04-01 16:24:46','2026-04-01 16:24:46'),(2,1,2,'PRD-002','Jamu Serbuk Kunyit Asam',7500.00,420,50,'Jamu serbuk kunyit asam untuk melancarkan haid dan menjaga kesehatan wanita','2026-04-01 16:24:46','2026-04-01 16:24:46'),(3,1,2,'PRD-003','Jamu Serbuk Jahe Merah Madu',9500.00,280,50,'Kombinasi jahe merah dan madu untuk menghangatkan tubuh dan meningkatkan stamina','2026-04-01 16:24:46','2026-04-01 16:24:46'),(4,1,2,'PRD-004','Jamu Serbuk Temulawak Plus',8000.00,190,30,'Temulawak murni khas Madura untuk meningkatkan nafsu makan dan menjaga liver','2026-04-01 16:24:46','2026-04-01 16:24:46'),(5,2,1,'PRD-005','Jamu Cair Galian Singset',25000.00,150,30,'Jamu cair untuk program diet dan mengencangkan tubuh wanita','2026-04-01 16:24:46','2026-04-01 16:24:46'),(6,2,1,'PRD-006','Jamu Cair Kudu Laos',22000.00,120,30,'Jamu cair tradisional Madura untuk meningkatkan vitalitas pria','2026-04-01 16:24:46','2026-04-01 16:24:46'),(7,2,1,'PRD-007','Jamu Cair Brotowali Pahitan',18000.00,200,30,'Jamu cair pahitan berbahan brotowali untuk menurunkan gula darah','2026-04-01 16:24:46','2026-04-01 16:24:46'),(8,2,1,'PRD-008','Jamu Cair Uyup-Uyup Laktasi',28000.00,90,20,'Jamu cair khusus ibu menyusui untuk memperlancar produksi ASI','2026-04-01 16:24:46','2026-04-01 16:24:46'),(9,3,4,'PRD-009','Kapsul Ekstrak Pegagan',35000.00,200,30,'Kapsul pegagan untuk meningkatkan daya ingat dan kecerdasan otak','2026-04-01 16:24:46','2026-04-01 16:24:46'),(10,3,4,'PRD-010','Kapsul Ekstrak Meniran',32000.00,175,30,'Kapsul meniran untuk meningkatkan imunitas dan daya tahan tubuh','2026-04-01 16:24:46','2026-04-01 16:24:46'),(11,3,4,'PRD-011','Kapsul Temu Ireng Purwoceng',42000.00,140,25,'Kapsul kombinasi temu ireng dan purwoceng untuk vitalitas pria dewasa','2026-04-01 16:24:46','2026-04-01 16:24:46'),(12,3,4,'PRD-012','Kapsul Ekstrak Sambiloto',30000.00,160,25,'Kapsul sambiloto untuk menjaga gula darah dan tekanan darah normal','2026-04-01 16:24:46','2026-04-01 16:24:46'),(13,4,8,'PRD-013','Pil Pahitan Cabe Puyang',12000.00,300,50,'Pil tradisional cabe puyang untuk menghilangkan pegal linu dan masuk angin','2026-04-01 16:24:46','2026-04-01 16:24:46'),(14,4,8,'PRD-014','Pil Kencur Adas Pulosari',11000.00,250,50,'Pil herbal untuk meredakan perut kembung dan gangguan pencernaan','2026-04-01 16:24:46','2026-04-01 16:24:46'),(15,5,2,'PRD-015','Wedang Jahe Instan Madura',6500.00,500,100,'Minuman jahe instan dalam sachet, praktis dan hangat di segala cuaca','2026-04-01 16:24:46','2026-04-01 16:24:46'),(16,5,2,'PRD-016','Kunyit Asam Instan Sachet',6000.00,450,100,'Jamu kunyit asam instan dalam kemasan sachet siap seduh','2026-04-01 16:24:46','2026-04-01 16:24:46'),(17,5,2,'PRD-017','Temulawak Instan Sachet',6000.00,380,80,'Temulawak instan praktis untuk menjaga kesehatan hati dan nafsu makan','2026-04-01 16:24:46','2026-04-01 16:24:46'),(18,5,3,'PRD-018','Paket Instan Mix 10 Rasa',65000.00,80,20,'Paket 10 sachet jamu instan dengan 10 varian rasa pilihan dalam satu kardus','2026-04-01 16:24:46','2026-04-01 16:24:46'),(19,6,6,'PRD-019','Simplisia Jahe Merah Kering',45000.00,100,20,'Jahe merah kering berkualitas tinggi pilihan petani Madura','2026-04-01 16:24:46','2026-04-01 16:24:46'),(20,6,6,'PRD-020','Simplisia Temulawak Iris',40000.00,85,15,'Temulawak iris kering siap olah untuk produksi jamu','2026-04-01 16:24:46','2026-04-01 16:24:46'),(21,6,6,'PRD-021','Simplisia Kencur Bubuk Kasar',38000.00,70,15,'Kencur bubuk kasar asli Madura dengan aroma kuat khas','2026-04-01 16:24:46','2026-04-01 16:24:46'),(22,6,6,'PRD-022','Simplisia Kayu Secang Serut',35000.00,60,10,'Kayu secang serut kering untuk minuman herbal dan pewarna alami','2026-04-01 16:24:46','2026-04-01 16:24:46'),(23,7,1,'PRD-023','Minuman Herbal Rosella Madura',32000.00,130,25,'Minuman herbal rosella merah untuk antioksidan dan menjaga tekanan darah','2026-04-01 16:24:46','2026-04-01 16:24:46'),(24,7,1,'PRD-024','Wedang Uwuh Botol Siap Minum',28000.00,160,30,'Wedang uwuh tradisional dalam botol siap minum dengan rempah pilihan','2026-04-01 16:24:46','2026-04-01 16:24:46'),(25,7,2,'PRD-025','Teh Herbal Daun Salam Sereh',8000.00,320,60,'Teh herbal campuran daun salam dan sereh untuk menurunkan kolesterol','2026-04-01 16:24:46','2026-04-01 16:24:46'),(26,8,1,'PRD-026','Minyak Gosok Cengkeh Kayu Putih',22000.00,200,40,'Minyak gosok herbal kombinasi cengkeh dan kayu putih untuk pegal dan masuk angin','2026-04-01 16:24:46','2026-04-01 16:24:46'),(27,8,1,'PRD-027','Minyak Telon Herbal Madura',18000.00,180,40,'Minyak telon herbal khusus bayi dan anak dengan formula rempah alami Madura','2026-04-01 16:24:46','2026-04-01 16:24:46'),(28,8,1,'PRD-028','Minyak Urut Jahe Merah',35000.00,110,20,'Minyak urut tradisional berbahan jahe merah untuk terapi pijat dan relaksasi','2026-04-01 16:24:46','2026-04-01 16:24:46');
/*!40000 ALTER TABLE `produk` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_notifikasi_stok` AFTER UPDATE ON `produk` FOR EACH ROW BEGIN
    IF NEW.stok_terkini = 0 AND OLD.stok_terkini > 0 THEN
        INSERT INTO notifikasi (id_produk, id_pengguna, jenis, pesan)
        SELECT NEW.id_produk,
               p.id_pengguna,
               'stok_habis',
               CONCAT('Stok produk "', NEW.nama_produk, '" telah habis')
        FROM pengguna p
        WHERE p.status = 'aktif';

    ELSEIF NEW.stok_terkini <= NEW.stok_minimum
        AND OLD.stok_terkini > NEW.stok_minimum THEN
        INSERT INTO notifikasi (id_produk, id_pengguna, jenis, pesan)
        SELECT NEW.id_produk,
               p.id_pengguna,
               'stok_minimum',
               CONCAT('Stok produk "', NEW.nama_produk,
                      '" mendekati batas minimum (', NEW.stok_terkini, ')')
        FROM pengguna p
        WHERE p.status = 'aktif';
    END IF;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `role`
--

DROP TABLE IF EXISTS `role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role` (
  `id_role` bigint NOT NULL,
  `nama_role` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `deskripsi` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_role`),
  UNIQUE KEY `uq_role_nama` (`nama_role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role`
--

LOCK TABLES `role` WRITE;
/*!40000 ALTER TABLE `role` DISABLE KEYS */;
INSERT INTO `role` (`id_role`, `nama_role`, `deskripsi`, `created_at`, `updated_at`) VALUES (1,'Administrator','Akses penuh ke seluruh fitur sistem','2026-03-26 05:21:58','2026-03-26 05:21:58'),(2,'Staf Gudang','Akses operasional harian stok dan distribusi','2026-03-26 05:21:58','2026-03-26 05:21:58'),(3,'Manajer','Akses monitoring, laporan, dan audit trail','2026-03-26 05:21:58','2026-03-26 05:21:58');
/*!40000 ALTER TABLE `role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `satuan`
--

DROP TABLE IF EXISTS `satuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `satuan` (
  `id_satuan` bigint NOT NULL,
  `nama_satuan` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `singkatan` varchar(10) COLLATE utf8mb4_unicode_ci NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_satuan`),
  UNIQUE KEY `uq_satuan_nama` (`nama_satuan`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `satuan`
--

LOCK TABLES `satuan` WRITE;
/*!40000 ALTER TABLE `satuan` DISABLE KEYS */;
INSERT INTO `satuan` (`id_satuan`, `nama_satuan`, `singkatan`, `created_at`, `updated_at`) VALUES (1,'Botol','Btl','2026-04-01 16:24:46','2026-04-01 16:24:46'),(2,'Sachet','Scht','2026-04-01 16:24:46','2026-04-01 16:24:46'),(3,'Kardus','Krdus','2026-04-01 16:24:46','2026-04-01 16:24:46'),(4,'Kapsul','Kps','2026-04-01 16:24:46','2026-04-01 16:24:46'),(5,'Gram','Gr','2026-04-01 16:24:46','2026-04-01 16:24:46'),(6,'Kilogram','Kg','2026-04-01 16:24:46','2026-04-01 16:24:46'),(7,'Lusin','Lsn','2026-04-01 16:24:46','2026-04-01 16:24:46'),(8,'Pcs','Pcs','2026-04-01 16:24:46','2026-04-01 16:24:46');
/*!40000 ALTER TABLE `satuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stok_keluar`
--

DROP TABLE IF EXISTS `stok_keluar`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stok_keluar` (
  `id_stok_keluar` bigint NOT NULL,
  `id_pengguna` bigint DEFAULT NULL,
  `id_distributor` bigint DEFAULT NULL,
  `id_order` bigint DEFAULT NULL,
  `nomor_transaksi` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `tanggal_keluar` date NOT NULL,
  `catatan` text COLLATE utf8mb4_unicode_ci,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_stok_keluar`),
  UNIQUE KEY `uq_stok_keluar_nomor` (`nomor_transaksi`),
  KEY `idx_stokkeluar_dist` (`id_distributor`),
  KEY `idx_stokkeluar_order` (`id_order`),
  KEY `idx_stokkeluar_tgl` (`tanggal_keluar`),
  KEY `fk_stok_keluar_pengguna` (`id_pengguna`),
  CONSTRAINT `fk_stok_keluar_distributor` FOREIGN KEY (`id_distributor`) REFERENCES `distributor` (`id_distributor`),
  CONSTRAINT `fk_stok_keluar_order` FOREIGN KEY (`id_order`) REFERENCES `order_distribusi` (`id_order`),
  CONSTRAINT `fk_stok_keluar_pengguna` FOREIGN KEY (`id_pengguna`) REFERENCES `pengguna` (`id_pengguna`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stok_keluar`
--

LOCK TABLES `stok_keluar` WRITE;
/*!40000 ALTER TABLE `stok_keluar` DISABLE KEYS */;
/*!40000 ALTER TABLE `stok_keluar` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stok_masuk`
--

DROP TABLE IF EXISTS `stok_masuk`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stok_masuk` (
  `id_stok_masuk` bigint NOT NULL,
  `id_supplier` bigint DEFAULT NULL,
  `id_pengguna` bigint DEFAULT NULL,
  `nomor_transaksi` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `tanggal_masuk` date NOT NULL,
  `catatan` text COLLATE utf8mb4_unicode_ci,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_stok_masuk`),
  UNIQUE KEY `uq_stok_masuk_nomor` (`nomor_transaksi`),
  KEY `fk_stok_masuk_pengguna` (`id_pengguna`),
  KEY `idx_stokmasuk_supplier` (`id_supplier`),
  KEY `idx_stokmasuk_tanggal` (`tanggal_masuk`),
  CONSTRAINT `fk_stok_masuk_supplier` FOREIGN KEY (`id_supplier`) REFERENCES `supplier` (`id_supplier`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stok_masuk`
--

LOCK TABLES `stok_masuk` WRITE;
/*!40000 ALTER TABLE `stok_masuk` DISABLE KEYS */;
/*!40000 ALTER TABLE `stok_masuk` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `supplier`
--

DROP TABLE IF EXISTS `supplier`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `supplier` (
  `id_supplier` bigint NOT NULL,
  `kode_supplier` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `nama_supplier` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `alamat` text COLLATE utf8mb4_unicode_ci,
  `telepon` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `kontak_person` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_supplier`),
  UNIQUE KEY `uq_kode_supplier` (`kode_supplier`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `supplier`
--

LOCK TABLES `supplier` WRITE;
/*!40000 ALTER TABLE `supplier` DISABLE KEYS */;
INSERT INTO `supplier` (`id_supplier`, `kode_supplier`, `nama_supplier`, `alamat`, `telepon`, `email`, `kontak_person`, `created_at`, `updated_at`) VALUES (1,'SUP-001','CV. Rempah Nusantara','Jl. Pahlawan No. 45, Bangkalan, Madura, Jawa Timur 69116','031-3091234','rempah.nusantara@email.com','Bapak Hasan Basri','2026-04-01 16:24:46','2026-04-01 16:24:46'),(2,'SUP-002','UD. Herba Sejati Madura','Jl. Raya Pamekasan KM 12, Pamekasan, Madura, Jawa Timur 69317','0324-321567','herba.sejati@email.com','Ibu Siti Rahmawati','2026-04-01 16:24:46','2026-04-01 16:24:46'),(3,'SUP-003','PT. Sumber Alam Jamu','Jl. Industri Raya No. 8, Surabaya, Jawa Timur 60183','031-7654321','sumber.alam@email.com','Bapak Dwi Santoso','2026-04-01 16:24:46','2026-04-01 16:24:46'),(4,'SUP-004','CV. Tani Herbal Sampang','Jl. A. Yani No. 23, Sampang, Madura, Jawa Timur 69211','0323-441289','tani.herbal.sampang@email.com','Ibu Nurul Hidayah','2026-04-01 16:24:46','2026-04-01 16:24:46'),(5,'SUP-005','UD. Wijaya Rempah','Jl. Diponegoro No. 77, Sumenep, Madura, Jawa Timur 69451','0328-672134','wijaya.rempah@email.com','Bapak Ahmad Wijaya','2026-04-01 16:24:46','2026-04-01 16:24:46'),(6,'SUP-006','PT. Madura Herbal Farma','Kawasan Industri SIER Blok B-12, Surabaya, Jawa Timur 60299','031-8912345','madura.herbal@email.com','Bapak Eko Prasetyo','2026-04-01 16:24:46','2026-04-01 16:24:46');
/*!40000 ALTER TABLE `supplier` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'db_jamu_madura'
--

--
-- Dumping routines for database 'db_jamu_madura'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-02 12:20:31
