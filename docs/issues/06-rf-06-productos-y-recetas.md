---
title: RF-06 Productos y recetas
labels: funcionalidad,m3-produccion,prioridad-alta,est-4h
milestone: Beta
---
## Descripción
Alta y consulta de productos con su receta: insumos y cantidad requerida por pieza.

## Justificación
Elimina el cálculo manual de cera, fragancia y mecha para cada lote.

## Análisis
Un producto necesita nombre y al menos un insumo en la receta, y todos los insumos de la receta deben existir en el catálogo.

## Solución
Clases `Receta`, `Producto` y `ProduccionService` (crearProducto, buscarProducto, listarProductos). Implementado en `feature/productos-produccion`.

## Criterios de aceptación
- [ ] Se crea un producto con receta válida
- [ ] Se rechaza un producto sin receta o con un insumo inexistente

## Datos de planeación
- Tiempo estimado: 4 h
- Depende de: RF-03
