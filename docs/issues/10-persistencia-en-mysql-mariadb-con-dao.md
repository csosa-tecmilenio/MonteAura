---
title: Persistencia en MySQL/MariaDB con DAO
labels: infraestructura,prioridad-alta,est-8h
milestone: Beta
---
## Descripción
Guardar insumos, productos, recetas y movimientos en base de datos con objetos DAO en lugar de memoria.

## Justificación
Sin persistencia los datos se pierden al reiniciar el servidor.

## Análisis
Tablas: insumo, producto, receta_insumo y movimiento. Descontar insumos y sumar producto debe ocurrir en una sola transacción. La configuración con usuario y contraseña de la base de datos no se sube al repositorio.

## Solución
Pendiente. Propuesta: JDBC con DataSource de GlassFish, interfaces DAO y script `schema.sql`.

## Criterios de aceptación
- [ ] Los datos sobreviven a un reinicio
- [ ] La producción es transaccional

## Datos de planeación
- Tiempo estimado: 8 h
- Depende de: Configurar Spring MVC
