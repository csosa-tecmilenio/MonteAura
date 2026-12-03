---
title: Configurar integración continua con Drone CI y pruebas JUnit
labels: infraestructura,pruebas,prioridad-alta,est-2h
milestone: Beta
---
## Descripción
Conectar el repositorio con un sistema de integración continua que compile el proyecto y ejecute las pruebas JUnit en cada push y pull request.

## Justificación
Detectar errores antes de integrar código a develop. Es requisito de la Fase III y evita romper la rama principal.

## Análisis
Se usa Maven, que ya es la herramienta de construcción del proyecto. Drone CI se activa con un archivo .drone.yml en la raíz y ejecuta `mvn test`. Las pruebas usan JUnit 5 (junit-jupiter) con maven-surefire-plugin 3.2.5.

## Solución
Implementado en la rama develop: se agregó JUnit 5 y surefire al pom.xml y el archivo `.drone.yml` (imagen maven con JDK 17, `mvn -B test`). Pendiente: activar el repositorio en el panel de Drone CI.

## Criterios de aceptación
- [ ] `mvn test` ejecuta las pruebas en local
- [ ] Drone CI muestra el build en verde para develop
- [ ] Los pull requests muestran el estado del build

## Datos de planeación
- Tiempo estimado: 2 h
- Depende de: Ninguna
