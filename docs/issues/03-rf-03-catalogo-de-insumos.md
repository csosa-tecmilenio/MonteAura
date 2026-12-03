---
title: RF-03 Catálogo de insumos
labels: funcionalidad,m2-insumos,prioridad-alta,est-4h
milestone: Beta
---
## Descripción
Alta, consulta y baja de insumos (nombre, categoría, unidad y stock mínimo). Categorías: cera, mecha, fragancia, colorante y envase.

## Justificación
Todo el sistema parte del catálogo: las entradas, las recetas y las alertas dependen de que existan los insumos.

## Análisis
Los datos obligatorios son nombre, categoría, unidad y stock mínimo mayor o igual a cero. El id se asigna consecutivo. En esta versión Beta los datos viven en memoria; la persistencia se agrega en otra tarea.

## Solución
Clases `Insumo`, `CategoriaInsumo`, `InventarioException` e `InventarioService` (crearInsumo, buscar, listar, eliminar). Implementado en la rama `feature/inventario-insumos`.

## Criterios de aceptación
- [ ] Se crea un insumo con datos válidos
- [ ] Se rechaza un insumo sin nombre, sin categoría o con stock mínimo negativo
- [ ] Se puede listar, buscar y eliminar insumos

## Datos de planeación
- Tiempo estimado: 4 h
- Depende de: Ninguna
