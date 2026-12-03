---
title: Configurar Spring MVC con JSP y Bootstrap 5
labels: infraestructura,prioridad-alta,est-8h
milestone: Beta
---
## Descripción
Agregar Spring Web MVC 6 al proyecto, con vistas JSP, Bootstrap 5 y un controlador de ejemplo.

## Justificación
Es la arquitectura definida en la Fase II y la que se vio en el certificado.

## Análisis
El proyecto base de NetBeans fue creado como Jakarta EE (JAX-RS). Hay que agregar la dependencia spring-webmvc, el DispatcherServlet y el ViewResolver, y decidir si se conserva JAX-RS. Spring 6 requiere Java 17 o superior.

## Solución
Pendiente. Propuesta: configuración por clases Java (`WebApplicationInitializer`), carpeta `WEB-INF/views` para las JSP y un layout común con Bootstrap.

## Criterios de aceptación
- [ ] La aplicación despliega en GlassFish y muestra una página inicial con Bootstrap

## Datos de planeación
- Tiempo estimado: 8 h
- Depende de: RF-03 a RF-08
