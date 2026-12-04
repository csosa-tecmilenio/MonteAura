---
title: RF-04 Entradas y salidas de insumos
labels: funcionalidad,m2-insumos,prioridad-alta,est-4h
milestone: Beta
---
## Descripción
Registrar entradas (compras) y salidas de insumos con su cantidad.

## Justificación
Mantener las existencias reales sin hojas de cálculo ni cuaderno, que es el problema principal de la empresa.

## Análisis
Las cantidades deben ser mayores a cero y una salida no puede dejar existencia negativa.

## Solución
Métodos `agregar` y `retirar` en `Insumo` y `registrarEntrada` y `registrarSalida` en `InventarioService`. Implementado en `feature/inventario-insumos`.

## Criterios de aceptación
- [ ] Una entrada aumenta la existencia
- [ ] Una salida la disminuye
- [ ] No se permite sacar más de lo que hay ni cantidades menores o iguales a cero

## Datos de planeación
- Tiempo estimado: 4 h
- Depende de: RF-03
