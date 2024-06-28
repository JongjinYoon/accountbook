-- MySQL dump 10.13  Distrib 8.0.19, for Win64 (x86_64)
--
-- Host: localhost    Database: accountbook
-- ------------------------------------------------------
-- Server version	11.3.2-MariaDB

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
-- Table structure for table `bookmark_menu_tb`
--

DROP TABLE IF EXISTS `bookmark_menu_tb`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bookmark_menu_tb` (
  `bookmark_menu_tb_pk` int(11) NOT NULL AUTO_INCREMENT,
  `user_tb_pk` int(11) NOT NULL,
  `user_id` varchar(50) DEFAULT NULL,
  `menu_tb_pk` int(11) DEFAULT NULL,
  `upper_menu_code` varchar(10) DEFAULT NULL,
  `menu_code` varchar(10) DEFAULT NULL,
  `create_date` datetime DEFAULT NULL,
  `create_user` varchar(100) DEFAULT NULL,
  `modify_date` datetime DEFAULT NULL,
  `modify_user` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`bookmark_menu_tb_pk`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bookmark_menu_tb`
--

LOCK TABLES `bookmark_menu_tb` WRITE;
/*!40000 ALTER TABLE `bookmark_menu_tb` DISABLE KEYS */;
INSERT INTO `bookmark_menu_tb` VALUES (5,2,'21dossi',5,'T03','L31','2024-05-28 13:41:42','admin','2024-05-28 13:41:42','admin'),(9,2,'21dossi',9,'T04','L41','2024-05-28 14:15:08','admin','2024-05-28 14:15:08','admin');
/*!40000 ALTER TABLE `bookmark_menu_tb` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `code_tb`
--

DROP TABLE IF EXISTS `code_tb`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `code_tb` (
  `code` varchar(10) NOT NULL,
  `upper_code` varchar(10) NOT NULL,
  `code_name` varchar(50) DEFAULT NULL,
  `owner` varchar(50) DEFAULT NULL,
  `use_yn` varchar(10) DEFAULT NULL,
  `sort` int(10) DEFAULT NULL,
  `create_date` datetime(6) DEFAULT NULL,
  `create_user` varchar(100) DEFAULT NULL,
  `modify_date` datetime(6) DEFAULT NULL,
  `modify_user` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`code`,`upper_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `code_tb`
--

LOCK TABLES `code_tb` WRITE;
/*!40000 ALTER TABLE `code_tb` DISABLE KEYS */;
INSERT INTO `code_tb` VALUES ('C01','COMPANY','제작업체','owner01','Y',0,'2024-04-24 15:34:43.552407','admin','2024-04-24 15:34:43.552407','admin'),('C02','COMPANY','납품업체','owner01','Y',1,'2024-04-24 15:34:52.913654','admin','2024-04-24 15:34:52.913654','admin'),('COMPANY','ROOT','업체분류','owner01','Y',2,NULL,'admin','2024-04-24 15:31:55.543519','admin'),('P00','PRODUCT','씰스티커','owner01','Y',0,NULL,'admin','2024-04-23 14:33:53.494889','admin'),('P01','PRODUCT','스티커팩','owner01','Y',1,NULL,'admin','2024-04-30 10:08:59.470788','admin'),('P02','PRODUCT','떡메모지','owner01','Y',2,'2024-04-19 13:58:16.370928','admin','2024-04-19 13:58:16.370928','admin'),('P03','PRODUCT','엽서','owner01','Y',3,'2024-04-19 13:59:05.076912','admin','2024-04-19 13:59:05.076912','admin'),('P04','PRODUCT','키링','owner01','Y',4,'2024-04-19 13:59:29.692264','admin','2024-04-19 13:59:29.692264','admin'),('P05','PRODUCT','마스킹테이프','owner01','Y',5,NULL,'admin','2024-04-23 14:34:02.538486','admin'),('P06','PRODUCT','패키지','owner01','Y',6,NULL,'admin','2024-04-30 10:09:57.092191','admin'),('P07','PRODUCT','페이퍼팩','owner01','Y',7,'2024-04-19 14:00:37.499039','admin','2024-04-19 14:00:37.499039','admin'),('PRODUCT','ROOT','제품분류','owner01','Y',1,NULL,'admin','2024-04-24 15:31:48.965130','admin'),('ROOT','ROOT','최상위분류','owner01','Y',0,NULL,'admin','2024-04-24 15:31:41.911864','admin'),('S01','SPEC','핫딜스티커 사각','owner01','Y',1,NULL,'admin','2024-05-13 10:35:57.463100','admin'),('S02','SPEC','도무송','owner01','Y',1,'2024-04-25 17:18:23.869468','admin','2024-04-25 17:18:23.869468','admin'),('S03','SPEC','양면 5도 엽서','owner01','Y',2,'2024-04-25 17:18:36.954534','admin','2024-04-25 17:18:36.954534','admin'),('SPEC','ROOT','제작사양분류','owner01','Y',0,NULL,'admin','2024-04-25 13:59:29.123299','admin'),('T00','TEXTURE','아트지(무광)','owner01','Y',0,'2024-04-25 13:54:56.792093','admin','2024-04-25 13:54:56.792093','admin'),('T01','TEXTURE','아트지(유광)','owner01','Y',1,'2024-04-25 13:55:07.831472','admin','2024-04-25 13:55:07.831472','admin'),('T02','TEXTURE','모조지','owner01','Y',2,'2024-04-25 13:55:35.923797','admin','2024-04-25 13:55:35.923797','admin'),('TEXTURE','ROOT','재질분류','owner01','Y',3,NULL,'admin','2024-04-24 15:32:02.110173','admin');
/*!40000 ALTER TABLE `code_tb` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `company_tb`
--

DROP TABLE IF EXISTS `company_tb`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `company_tb` (
  `company_code` varchar(10) NOT NULL,
  `company_name` varchar(100) DEFAULT NULL,
  `company_type` varchar(10) DEFAULT NULL,
  `use_yn` varchar(10) DEFAULT 'Y',
  `delete_yn` varchar(10) DEFAULT 'N',
  `create_date` datetime DEFAULT NULL,
  `create_user` varchar(100) DEFAULT NULL,
  `modify_date` datetime DEFAULT NULL,
  `modify_user` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`company_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `company_tb`
--

LOCK TABLES `company_tb` WRITE;
/*!40000 ALTER TABLE `company_tb` DISABLE KEYS */;
INSERT INTO `company_tb` VALUES ('C01-0000','test',NULL,'Y','N',NULL,NULL,NULL,NULL),('C01-0001','ㅁㅁㅁ','C01','Y',NULL,'2024-06-28 13:57:08','admin','2024-06-28 13:57:08','admin'),('C02-0000','ㅁㅁㅁ34','C02','Y',NULL,'2024-06-28 13:57:22','admin','2024-06-28 13:57:22','admin');
/*!40000 ALTER TABLE `company_tb` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `goods_detail_tb`
--

DROP TABLE IF EXISTS `goods_detail_tb`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `goods_detail_tb` (
  `goods_code` varchar(20) NOT NULL,
  `goods_detail_code` varchar(20) NOT NULL,
  `size` varchar(50) DEFAULT NULL,
  `texture` varchar(50) DEFAULT NULL,
  `detail_cnt` int(10) DEFAULT NULL,
  `each_price` int(20) DEFAULT NULL,
  `config_cnt` int(10) DEFAULT NULL,
  `sub_company_code` varchar(10) DEFAULT NULL,
  `product_code` varchar(10) DEFAULT NULL,
  `spec` varchar(10) DEFAULT NULL,
  `delete_yn` varchar(10) DEFAULT 'N',
  `create_date` datetime DEFAULT NULL,
  `create_user` varchar(100) DEFAULT NULL,
  `modify_date` datetime DEFAULT NULL,
  `modify_user` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`goods_code`,`goods_detail_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `goods_detail_tb`
--

LOCK TABLES `goods_detail_tb` WRITE;
/*!40000 ALTER TABLE `goods_detail_tb` DISABLE KEYS */;
INSERT INTO `goods_detail_tb` VALUES ('M202404P000000','S001','50*70','아트지(유광)',1000,5000,1,'C02','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:08:39','admin'),('M202404P000000','S002','50*70','아트지(무광)',1000,500,1,'C01','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:08:39','admin'),('M202404P000000','S003','50*70','모조지',1000,500,1,'C01','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:08:39','admin'),('M202404P000000','S004','50*70','아트지(유광)',1000,5000,1,'C04','','kjlkj','Y',NULL,'admin','2024-06-18 10:32:00','admin'),('M202404P000001','S001','50*70','아트지(무광)',1000,50000,1,'C02','','도무송','N',NULL,'admin','2024-06-19 15:08:46','admin'),('M202404P000001','S002','50*70','아트지(무광)',1000,5000,1,'C01','','도무송','N',NULL,'admin','2024-06-19 15:08:46','admin'),('M202404P000001','S003','500*700','아트지(무광)',1000,100000,1,'C04','','도무송','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S004','50*70','아트지(무광)',1000,50000,1,'C02','','도무송','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S005','50*70','아트지(무광)',1000,5000,1,'C01','','도무송','Y',NULL,'admin','2024-05-20 14:56:26','admin'),('M202404P000001','S006','500*700','아트지(무광)',1000,100000,1,'C04','','도무송','Y',NULL,'admin','2024-05-20 14:56:26','admin'),('M202404P000001','S007','','',0,0,0,'C01','','','Y',NULL,'admin','2024-05-20 14:56:26','admin'),('M202404P000001','S008','500*700','아트지(무광)',1000,100000,1,'C04','','도무송','Y',NULL,'admin','2024-05-20 14:56:26','admin'),('M202404P000001','S009','50*70','모조지',1000,500,1,'C03','','핫딜스티커 사각','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S010','50*70','모조지',1000,500,1,'C03','','핫딜스티커 사각','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S011','50*70','모조지',1000,500,1,'C03','','핫딜스티커 사각','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S012','50*70','모조지',1000,500,1,'C01','','핫딜스티커 사각','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S013','50*70','모조지',1000,500,1,'C03','','핫딜스티커 사각','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S014','50*70','모조지',1000,500,1,'C01','','핫딜스티커 사각','Y',NULL,'admin','2024-05-20 14:58:05','admin'),('M202404P000001','S015','50*70','아트지(유광)',1000,5000,1,'C04','','양면 5도 엽서','N',NULL,'admin','2024-06-19 15:08:46','admin'),('M202404P000001','S016','50*70','모조지',1000,500,1,'C01','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:08:46','admin'),('M202404P000001','S017','','',0,0,0,'C01','','','Y',NULL,'admin','2024-05-20 15:00:56','admin'),('M202404P000001','S018','','',0,0,0,'C01','','','Y',NULL,'admin','2024-05-20 15:00:56','admin'),('M202404P000001','S019','50*70','모조지',1000,500,1,'C01','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:08:46','admin'),('M202405P000003','S001','50*70','모조지',1000,500,1,'C03','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S002','50*70','아트지(유광)',1000,5000,1,'C04','','양면 5도 엽서','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S003','50*70','아트지(무광)',1000,50000,1,'C02','','도무송','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S004','50*50','아트지(무광)',1000,2000,1,'C03','','test','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S005','1234','아트지(무광)',2000,4000,1,'C02','','도무송','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S006','500*700','아트지(무광)',1000,100000,1,'C04','','도무송','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S007','50*70','모조지',1000,500,1,'C03','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S008','50*70','아트지(무광)',1000,5000,1,'C01','','도무송','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S009','50*70','모조지',1000,500,1,'C01','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S010','50*70','모조지',1000,500,1,'C01','','핫딜스티커 사각','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P000003','S011','500*700','아트지(무광)',1000,100000,1,'C04','','도무송','N',NULL,'admin','2024-06-19 15:09:01','admin'),('M202405P020000','S001','12431','아트지(유광)',1000,500,1,'C04','','양면 5도 엽서','Y',NULL,'admin','2024-05-10 16:11:22','admin'),('M202405P020000','S002','50*70','모조지',1000,500,1,'C03','','핫딜스티커 사각','Y',NULL,'admin','2024-05-10 16:11:22','admin');
/*!40000 ALTER TABLE `goods_detail_tb` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `goods_tb`
--

DROP TABLE IF EXISTS `goods_tb`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `goods_tb` (
  `goods_code` varchar(20) NOT NULL,
  `goods_name` varchar(50) NOT NULL,
  `manufacture_date` varchar(10) DEFAULT NULL,
  `barcode` bigint(20) DEFAULT NULL,
  `product_code` varchar(10) DEFAULT NULL,
  `config_package` varchar(50) DEFAULT NULL,
  `main_company_code` varchar(10) DEFAULT NULL,
  `design_cnt` int(10) DEFAULT NULL,
  `goods_cnt` int(10) DEFAULT NULL,
  `total_prod_cnt` int(10) DEFAULT NULL,
  `total_prod_price` int(10) DEFAULT NULL,
  `goods_price` int(10) DEFAULT NULL,
  `delete_yn` varchar(10) DEFAULT 'N',
  `create_date` datetime DEFAULT NULL,
  `create_user` varchar(100) DEFAULT NULL,
  `modify_date` datetime DEFAULT NULL,
  `modify_user` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`goods_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `goods_tb`
--

LOCK TABLES `goods_tb` WRITE;
/*!40000 ALTER TABLE `goods_tb` DISABLE KEYS */;
INSERT INTO `goods_tb` VALUES ('M202404P000000','Love is','2024.04',8802112000000,'P00','11th all in one','C02',3,500,3000,6000,12,'N',NULL,NULL,'2024-06-19 15:08:39','admin'),('M202404P000001','goods2111','2024.04',8802112000001,'P00','12th all in one','C03',5,500,5000,61000,122,'N',NULL,NULL,'2024-06-19 15:08:46','admin'),('M202405P000003','34','2024.05',8802112000003,'P00','test','C03',11,500,12000,268000,536,'N',NULL,NULL,'2024-06-19 15:09:01','admin'),('M202405P000007','test','2024.05',8802112000007,'P00','test','C03',3,500,3000,80000,160,'Y','2024-05-02 10:52:31',NULL,'2024-05-10 16:11:43','admin'),('M202405P020000','떡메모지 테스트','2024.05',8802112020000,'P02','패키지22','C03',2,500,2000,1000,2,'Y',NULL,'admin','2024-05-10 16:11:22','admin'),('M202406P000008','ㅎㄹㅇㅎ','2024.06',8802112000008,'P00','','C01',0,0,0,0,0,'Y','2024-06-19 16:38:11','admin','2024-06-19 16:43:21','admin'),('M202406P000009','ㅁㄴㅁㄴ','2024.06',8802112000009,'P00','','C01',0,0,0,0,0,'Y',NULL,'admin','2024-06-19 16:46:34','admin'),('M202406P000010','ㄴㄴㅁㅇ','2024.06',8802112000010,'P00','','C01',0,0,0,0,0,'N',NULL,'admin','2024-06-19 16:49:16','admin'),('M202406P000011','ss','2024.06',8802112000011,'P00','','C01',0,0,0,0,0,'N','2024-06-19 16:51:06','admin','2024-06-19 16:51:06','admin'),('M202406P000012','ㄴㅇ','2024.06',8802112000012,'P00','','C01',0,0,0,0,0,'Y',NULL,'admin','2024-06-21 15:05:28','admin'),('M202406P000013','ㅛㅓㅕㅛ셔','2024.06',8802112000013,'P00','','C01',0,0,0,0,0,'Y','2024-06-21 15:05:21','admin','2024-06-21 15:05:25','admin'),('M202406P000014','숏','2024.06',8802112000014,'P00','','C01',0,0,0,0,0,'Y','2024-06-21 15:06:49','admin','2024-06-21 15:06:59','admin'),('M202406P000015','dss','2024.06',8802112000015,'P00','','C01',0,0,0,0,0,'N',NULL,'admin','2024-06-26 14:16:06','admin');
/*!40000 ALTER TABLE `goods_tb` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu_tb`
--

DROP TABLE IF EXISTS `menu_tb`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `menu_tb` (
  `menu_tb_pk` int(11) NOT NULL AUTO_INCREMENT COMMENT 'PK',
  `type` int(11) DEFAULT NULL COMMENT '구분자(1: top menu, 2: left menu)',
  `menu_name` varchar(100) DEFAULT NULL COMMENT '메뉴명',
  `upper_menu_code` varchar(100) DEFAULT NULL COMMENT '상위 메뉴 코드',
  `menu_code` varchar(100) DEFAULT NULL COMMENT '메뉴 코드',
  `link` varchar(100) DEFAULT NULL,
  `use_yn` varchar(10) DEFAULT 'Y',
  `sort` int(10) DEFAULT NULL,
  PRIMARY KEY (`menu_tb_pk`),
  KEY `menu_info_menu_info_pk_IDX` (`menu_tb_pk`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='메뉴 정보';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu_tb`
--

LOCK TABLES `menu_tb` WRITE;
/*!40000 ALTER TABLE `menu_tb` DISABLE KEYS */;
INSERT INTO `menu_tb` VALUES (1,0,'대메뉴','ROOT','ROOT','/','Y',0),(2,1,'매입관리','ROOT','T01','/','Y',1),(3,1,'매출관리','ROOT','T02','/','Y',2),(4,1,'재고관리','ROOT','T03','/','Y',3),(5,2,'상품등록','T03','L31','/stock/goods/goodsList','Y',0),(6,2,'재고현황','T03','L32','/','Y',1),(7,2,'매입등록','T01','L11','/','Y',0),(8,1,'기타관리','ROOT','T04','/','Y',4),(9,2,'코드관리','T04','L41','/etc/code/codeList','Y',0),(10,2,'메뉴관리','T04','L42','/etc/menu/menuList','Y',1),(16,2,'업체관리','T04','L43','/etc/company/companyList','Y',2);
/*!40000 ALTER TABLE `menu_tb` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_tb`
--

DROP TABLE IF EXISTS `user_tb`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_tb` (
  `user_tb_pk` int(11) NOT NULL AUTO_INCREMENT COMMENT 'PK',
  `user_id` varchar(50) NOT NULL COMMENT '사용자 계정',
  `user_pwd` varchar(100) NOT NULL COMMENT '사용자 비밀번호',
  `user_name` varchar(50) NOT NULL COMMENT '사용자 이름',
  PRIMARY KEY (`user_tb_pk`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='사용자 정보';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_tb`
--

LOCK TABLES `user_tb` WRITE;
/*!40000 ALTER TABLE `user_tb` DISABLE KEYS */;
INSERT INTO `user_tb` VALUES (1,'admin','0000','관리자'),(2,'21dossi','0000','21dossi');
/*!40000 ALTER TABLE `user_tb` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'accountbook'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-06-28 17:52:55
