---
title: RF-01 Inicio de sesión con contraseña protegida
labels: seguridad,funcionalidad,m1-seguridad,prioridad-alta,est-8h
milestone: Beta
---
## Descripción
Iniciar sesión con usuario y contraseña. Las pantallas solo se abren con sesión iniciada.

## Justificación
La información de fórmulas y existencias es confidencial. La seguridad es requisito transversal de la Fase II.

## Análisis
Contraseñas con hash BCrypt, consultas parametrizadas contra inyección SQL y un interceptor que bloquea las pantallas sin sesión.

## Solución
Pendiente. Propuesta: `AuthController`, `AuthInterceptor` y tabla usuario con contraseña con hash.

## Criterios de aceptación
- [ ] Un usuario válido entra
- [ ] Un usuario inválido no entra
- [ ] Sin sesión se redirige al login

## Datos de planeación
- Tiempo estimado: 8 h
- Depende de: Configurar Spring MVC, persistencia
