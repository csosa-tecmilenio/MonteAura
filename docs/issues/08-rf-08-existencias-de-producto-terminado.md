---
title: RF-08 Existencias de producto terminado
labels: funcionalidad,m3-produccion,prioridad-media,est-2h
milestone: Beta
---
## Descripción
Consultar las existencias de producto terminado.

## Justificación
Saber cuántas piezas hay listas sin contarlas a mano.

## Análisis
La existencia se guarda en el producto y solo aumenta con producciones registradas.

## Solución
Método `existenciaProducto` de `ProduccionService`. Implementado en `feature/productos-produccion`.

## Criterios de aceptación
- [ ] La consulta devuelve la suma de las producciones registradas

## Datos de planeación
- Tiempo estimado: 2 h
- Depende de: RF-07
