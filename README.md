# AML Consola

Detector de operaciones sospechosas de lavado de dinero, en Java y MySQL,
con menú de consola. Proyecto de práctica con **datos ficticios**.

## Reglas implementadas
- **Fraccionamiento:** 3 o más depósitos entre 8,000 y 9,999 el mismo día.
- **Movimiento rápido:** depósito alto seguido de un retiro de al menos
  90% del monto en menos de 24 horas.

## Funciones
- Ejecutar las reglas (cada una es un procedimiento almacenado).
- Ver alertas pendientes o todas.
- Marcar alertas como REVISADA o DESCARTADA, con analista y fecha.
- Sin alertas duplicadas al ejecutar varias veces.

## Tecnologías
Java 21, Maven, JDBC, MySQL, NetBeans.

## Arquitectura
`dao` (acceso a datos) · `reglas` (llamadas a SP) · `servicio`
(transacción) · `AmlConsola` (menú).

## Cómo ejecutarlo
1. Crea la base: `CREATE DATABASE aml_db;`
2. Ejecuta en orden los scripts de `sql/`.
3. Copia `config.example.properties` como `config.properties` y pon tus datos.
4. Abre el proyecto en NetBeans y ejecuta `AmlConsola`.

## Mejoras futuras
Regla de monto inusual vs. ingreso, regla de países de alto riesgo,
conexión con un proyecto de cajero automático.
