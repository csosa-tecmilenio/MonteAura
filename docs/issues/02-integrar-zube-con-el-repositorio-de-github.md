---
title: Integrar Zube con el repositorio de GitHub
labels: infraestructura,prioridad-alta,est-2h
milestone: Beta
---
## Descripción
Conectar el tablero de Zube con el repositorio para administrar las tareas (issues) por etapas y estado.

## Justificación
Permite ver el avance del proyecto por columnas y por milestone (Beta y GA), como pide la Fase III.

## Análisis
Zube sincroniza con los issues, etiquetas y milestones de GitHub, así que no se duplica información. Se requieren permisos de administrador sobre el repositorio.

## Solución
Crear el espacio de trabajo en Zube, conectar el repositorio csosa-tecmilenio/MonteAura y organizar las columnas: Pendiente, En desarrollo, En revisión, Hecho.

## Criterios de aceptación
- [ ] El tablero de Zube muestra los issues del repositorio
- [ ] Los issues se agrupan por milestone Beta y GA

## Datos de planeación
- Tiempo estimado: 2 h
- Depende de: Ninguna
