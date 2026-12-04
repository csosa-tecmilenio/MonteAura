# Pruebas de aceptación

Lista de casos para comprobar, con la aplicación desplegada, que se cumplen los requerimientos de la Fase II.
Se ejecutan con los datos de ejemplo que carga la aplicación al iniciar. En la columna **Resultado** se anota *Pasó* o *No pasó* y la fecha.

Datos de ejemplo al iniciar: cera de soya (20 kg, mínimo 5), mecha de algodón (200 piezas, mínimo 50), fragancia de lavanda (2000 ml, mínimo 500), envase de vidrio 200 ml (40 piezas, mínimo 30) y el producto "Vela de lavanda 200 ml" (0.15 kg de cera, 1 mecha, 15 ml de fragancia y 1 envase por pieza).

| N.º | Requerimiento | Pasos | Resultado esperado | Resultado |
|---|---|---|---|---|
| 1 | RF-01 Inicio de sesión | Abrir `/MonteAura/` y capturar usuario `admin` y la contraseña configurada | Se abre la pantalla de inicio con el nombre del usuario arriba a la derecha | |
| 2 | RF-01 Credenciales incorrectas | Entrar con una contraseña equivocada | Muestra "Usuario o contraseña incorrectos." y no entra | |
| 3 | RF-01 Pantallas protegidas | Sin iniciar sesión, abrir directamente `/MonteAura/app/insumos` | Redirige a la pantalla de inicio de sesión | |
| 4 | RF-02 Cierre de sesión | Pulsar **Cerrar sesión** y luego el botón Atrás del navegador y recargar | Regresa al inicio de sesión y no muestra datos | |
| 5 | RF-02 Expiración | Dejar la sesión inactiva más de 30 minutos y recargar | Pide iniciar sesión de nuevo | |
| 6 | RF-03 Catálogo | En Insumos crear "Cera de coco", categoría CERA, unidad kg, mínimo 3 | Aparece en la tabla con existencia 0 y estado "En mínimo" | |
| 7 | RF-03 Validación | Crear un insumo sin nombre o con mínimo "abc" | Muestra un mensaje de error y no crea el insumo | |
| 8 | RF-04 Entrada | Registrar una entrada de 10 kg a "Cera de coco" | La existencia pasa a 10 kg y el estado a "Suficiente" | |
| 9 | RF-04 Salida | Registrar una salida de 4 kg a "Cera de coco" | La existencia pasa a 6 kg | |
| 10 | RF-04 Salida mayor a la existencia | Registrar una salida de 100 kg a "Cera de coco" | Muestra un error y la existencia no cambia | |
| 11 | RF-05 Alerta de mínimo | Registrar una salida de 4 kg a "Cera de coco" (queda en 2 kg) | La fila se marca "En mínimo" y aparece en las alertas de Inicio | |
| 12 | RF-06 Producto con receta | En Productos crear "Vela de coco" con 0.2 kg de "Cera de coco" y 1 mecha | Aparece en la tabla con su receta por pieza | |
| 13 | RF-06 Receta vacía | Crear un producto sin cantidad en ningún insumo | Muestra un error y no crea el producto | |
| 14 | RF-07 Producción | En Producción registrar 20 piezas de "Vela de lavanda 200 ml" | Se descuentan 3 kg de cera, 20 mechas, 300 ml de fragancia y 20 envases | |
| 15 | RF-07 Insumos insuficientes | Registrar 500 piezas de "Vela de lavanda 200 ml" | Muestra un error y no se descuenta ningún insumo | |
| 16 | RF-08 Producto terminado | Revisar la tabla de Producción después del caso 14 | "Vela de lavanda 200 ml" muestra 20 piezas | |
| 17 | RF-05 Alerta tras producir | Revisar Inicio después del caso 14 | Los envases quedan en 20 (mínimo 30) y aparecen en las alertas | |

Las reglas de negocio de los casos 7, 8 al 11 y 13 al 17 también están cubiertas por las pruebas automáticas (`mvn test`).
