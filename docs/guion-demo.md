# Guion del video de demostración

Duración sugerida: 6 a 8 minutos. Se graba la pantalla con el navegador y se narra en voz alta lo que se hace.
En Mac: QuickTime Player → Archivo → Nueva grabación de pantalla (con micrófono). Se sube a YouTube como "no listado" o a Google Drive con enlace para cualquiera que lo tenga.

## Antes de grabar

1. Despliega la versión final (`MonteAura.war`) en GlassFish y confirma que abre `http://localhost:8080/MonteAura/`.
2. Reinicia la aplicación (vuelve a desplegar el WAR) para empezar con los datos de ejemplo.
3. Cierra otras pestañas y notificaciones. Ten abiertos el repositorio de GitHub y esta lista.

## Escenas

| # | Tiempo | Qué se muestra | Qué se dice | Requerimiento |
|---|---|---|---|---|
| 1 | 0:00 | Repositorio en GitHub (README y diagrama) | Qué es Monte Aura, el problema (control manual de insumos y producción) y la solución | Resumen |
| 2 | 0:45 | Pantalla de inicio de sesión | Entrar con una contraseña incorrecta (se rechaza) y luego con la correcta | RF-01 |
| 3 | 1:30 | Inicio | Resumen de insumos y productos; todavía no hay alertas | RF-05 |
| 4 | 2:00 | Insumos | Mostrar las existencias. Crear "Cera de coco" (CERA, kg, mínimo 3). Registrar una entrada de 10 kg y una salida de 4 kg. Intentar una salida de 100 kg (error) | RF-03, RF-04 |
| 5 | 3:30 | Productos | Crear "Vela de coco" con 0.2 kg de cera de coco y 1 mecha. Mostrar la receta por pieza | RF-06 |
| 6 | 4:30 | Producción | Registrar 20 piezas de "Vela de lavanda 200 ml". Mostrar que la existencia del producto sube a 20. Intentar 500 piezas (error: no se descuenta nada) | RF-07, RF-08 |
| 7 | 5:45 | Insumos e Inicio | Los envases quedan en 20 (mínimo 30): fila amarilla y alerta en Inicio | RF-05 |
| 8 | 6:30 | Cerrar sesión | Cerrar sesión, regresar con el botón Atrás y mostrar que pide iniciar sesión otra vez. Explicar la expiración a los 30 minutos | RF-02 |
| 9 | 7:00 | GitHub: Issues, Pull requests, Releases y Drone CI | Mostrar los issues por etapa (Beta y GA), los pull requests integrados, el build en verde y la versión publicada con el WAR | Repositorio |

## Cierre

Mencionar lo que queda en el roadmap: persistencia en base de datos, roles y reportes.
