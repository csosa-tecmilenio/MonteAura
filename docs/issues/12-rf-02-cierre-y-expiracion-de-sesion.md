---
title: RF-02 Cierre y expiración de sesión
labels: seguridad,funcionalidad,m1-seguridad,prioridad-media,est-2h
milestone: GA
---
## Descripción
Cerrar sesión y expirar la sesión por inactividad.

## Justificación
Evita que otra persona use una sesión abandonada.

## Análisis
Se usa el tiempo de inactividad de la sesión HTTP.

## Solución
Pendiente. Propuesta: opción “Cerrar sesión” y `session-timeout` en web.xml.

## Criterios de aceptación
- [ ] El cierre invalida la sesión
- [ ] La sesión expira por inactividad

## Datos de planeación
- Tiempo estimado: 2 h
- Depende de: RF-01
