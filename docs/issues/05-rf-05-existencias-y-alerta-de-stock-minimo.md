---
title: RF-05 Existencias y alerta de stock mínimo
labels: funcionalidad,m2-insumos,prioridad-media,est-2h
milestone: Beta
---
## Descripción
Consultar las existencias y avisar cuando un insumo esté en su stock mínimo o por debajo.

## Justificación
Hoy los faltantes se detectan hasta que se necesita el insumo y se detiene la producción.

## Análisis
Un insumo está en nivel mínimo cuando existencia ≤ stock mínimo.

## Solución
Método `estaEnMinimo` en `Insumo` e `insumosEnMinimo` en `InventarioService`. Implementado en `feature/inventario-insumos`.

## Criterios de aceptación
- [ ] La lista de alertas incluye solo los insumos en mínimo o por debajo

## Datos de planeación
- Tiempo estimado: 2 h
- Depende de: RF-04
