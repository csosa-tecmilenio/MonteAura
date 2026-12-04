---
title: RF-07 Registrar producción
labels: funcionalidad,m3-produccion,prioridad-alta,est-4h
milestone: Beta
---
## Descripción
Registrar una producción (producto y número de piezas): descontar los insumos de la receta y sumar las piezas al producto terminado.

## Justificación
Es la función central del sistema: mantiene sincronizados insumos y producto terminado sin captura doble.

## Análisis
Antes de descontar se valida que alcancen todos los insumos; si falta alguno no se descuenta nada, para no dejar datos a medias.

## Solución
Método `registrarProduccion` de `ProduccionService`, con validación previa y descuento posterior. Implementado en `feature/productos-produccion`.

## Criterios de aceptación
- [ ] La producción descuenta cantidad × piezas de cada insumo
- [ ] Suma las piezas al producto
- [ ] Si falta un insumo no cambia ninguna existencia

## Datos de planeación
- Tiempo estimado: 4 h
- Depende de: RF-04, RF-06
