-- MySQL dump 10.13  Distrib 9.7.4, for Linux (x86_64)
--
-- Host: localhost    Database: aml_db
-- ------------------------------------------------------
-- Server version	9.7.4-0ubuntu0.26.10.2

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
-- Dumping routines for database 'aml_db'
--
/*!50003 DROP PROCEDURE IF EXISTS `sp_regla_fraccionamiento` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_unicode_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE  PROCEDURE `sp_regla_fraccionamiento`(
    IN p_monto_min DECIMAL(12,2),
    IN p_monto_max DECIMAL(12,2),
    IN p_min_depositos INT,
    OUT p_alertas INT)
BEGIN
   INSERT INTO alertas (id_cuenta, regla, descripcion, puntaje)
   SELECT g.id_cuenta, 'FRACCIONAMIENTO', g.descripcion, 80
   FROM (
       SELECT t.id_cuenta,
              CONCAT(COUNT(*), 'depositos cercanos al umbral el',
                     MIN(DATE(t.fecha)), ' , total ', SUM(t.monto)) AS descripcion
       FROM transacciones t
       WHERE t.tipo = 'DEPOSITO'
        AND t.monto BETWEEN p_monto_min AND p_monto_max
       GROUP BY t.id_cuenta, DATE(t.fecha)
       HAVING COUNT(*) >= p_min_depositos
       ) g
        WHERE NOT EXISTS (
        SELECT 1 FROM alertas a
        WHERE a.id_cuenta = g.id_cuenta
          AND a.regla = 'FRACCIONAMIENTO'
          AND a.descripcion = g.descripcion);
       
       SET p_alertas = ROW_COUNT();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_regla_movimiento_rapido` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_unicode_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE  PROCEDURE `sp_regla_movimiento_rapido`(
    IN p_monto_min DECIMAL(12,2),
    IN p_horas INT,
    IN p_porcentaje DECIMAL (5,2),
    OUT p_alertas INT)
BEGIN
   INSERT INTO alertas (id_cuenta, regla, descripcion, puntaje)
   SELECT g.id_cuenta, 'MOVIMIENTO_RAPIDO', g.descripcion, 70
   FROM (
       SELECT d.id_cuenta,
              CONCAT('Deposito de ', d.monto, ' el ', d.fecha,
                     ' seguido de retiro de ', r.monto, ' el ', r.fecha) AS descripcion
   FROM transacciones d 
   JOIN transacciones r
       ON r.id_cuenta = d.id_cuenta
       AND r.tipo = 'RETIRO'
       AND r.fecha > d.fecha
       AND r.fecha <= DATE_ADD(d.fecha, INTERVAL p_horas HOUR)
       AND r.monto >= d.monto * p_porcentaje / 100
       WHERE d.tipo = 'DEPOSITO'
       AND d.monto >= p_monto_min
       ) g 
       WHERE NOT EXISTS (
           SELECT 1 FROM alertas a
           WHERE a.id_cuenta = g.id_cuenta
           AND a.regla = 'MOVIMIENTO_RAPIDO'
           AND a.descripcion = g.descripcion);
           
   SET p_alertas = ROW_COUNT();
 END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-27 18:37:43
