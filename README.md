# MonteAura

Sistema web para controlar los **insumos** y la **producción** de **Monte Aura**, empresa dedicada a la fabricación de velas y productos aromáticos.
Proyecto integrador del certificado de Java de Tecmilenio.

## Tabla de contenidos

La documentación completa también está en la [wiki del repositorio](https://github.com/csosa-tecmilenio/MonteAura/wiki). Cada sección se puede leer en este archivo o en la wiki.

| Sección | En este README | En la wiki |
|---|---|---|
| Resumen ejecutivo: descripción, problema identificado, solución y arquitectura | [Ir](#1-resumen-ejecutivo) | [Inicio](https://github.com/csosa-tecmilenio/MonteAura/wiki/Home) |
| Requerimientos: servidores, paquetes y versión de Java | [Ir](#2-requerimientos) | [Requerimientos](https://github.com/csosa-tecmilenio/MonteAura/wiki/Requerimientos) |
| Instalación: ambiente de desarrollo, pruebas y producción | [Ir](#3-instalación) | [Instalación](https://github.com/csosa-tecmilenio/MonteAura/wiki/Instalacion) |
| Configuración | [Ir](#4-configuración) | [Configuración](https://github.com/csosa-tecmilenio/MonteAura/wiki/Configuracion) |
| Uso: usuario final | [Ir](#usuario-final) | [Usuario final](https://github.com/csosa-tecmilenio/MonteAura/wiki/Usuario-final) |
| Uso: usuario administrador | [Ir](#usuario-administrador) | [Administrador](https://github.com/csosa-tecmilenio/MonteAura/wiki/Administrador) |
| Contribución | [Ir](#6-contribución) | [Contribución](https://github.com/csosa-tecmilenio/MonteAura/wiki/Contribucion) |
| Roadmap | [Ir](#7-roadmap) | [Roadmap](https://github.com/csosa-tecmilenio/MonteAura/wiki/Roadmap) |
| Estructura del repositorio | [Ir](#8-estructura-del-repositorio) | |

---

## 1. Resumen ejecutivo

### Descripción

MonteAura es una aplicación web en Java (Jakarta EE, Servlets y JSP) que se despliega como un archivo WAR en un servidor GlassFish dentro de la red local de la empresa. Permite llevar el inventario de insumos (cera, mechas, fragancias, colorantes y envases) y registrar la producción de cada producto a partir de su receta.

### Problema identificado

Monte Aura controla hoy sus insumos y su producción de forma manual. Eso provoca que no se sepa con certeza cuánto hay de cada insumo, que se descubra tarde que algo se está acabando y que producir un lote obligue a calcular a mano cuánto material se gasta.

### Solución

| Necesidad | Qué hace el sistema |
|---|---|
| Saber qué hay en bodega | Catálogo de insumos con existencias, entradas y salidas (RF-03, RF-04) |
| No quedarse sin material | Alerta cuando un insumo llega a su nivel mínimo (RF-05) |
| Calcular el gasto de un lote | Productos con receta por pieza (RF-06) y registro de producción que descuenta los insumos automáticamente (RF-07) |
| Saber cuánto producto terminado hay | Existencias por producto, que suben al registrar producción (RF-08) |
| Que solo personal autorizado entre | Inicio de sesión con contraseña protegida y expiración de la sesión (RF-01, RF-02) |

Si al registrar una producción falta algún insumo, el sistema no descuenta nada y muestra un mensaje de error.

### Arquitectura

![Arquitectura de la solución](docs/arquitectura.png)

- **Navegador web**: los usuarios de Monte Aura entran desde la red local.
- **Servidor GlassFish**: ejecuta `MonteAura.war` con la capa web (Servlets, JSP y Bootstrap 5) y los servicios de negocio (`InventarioService`, `ProduccionService`, `UsuarioService`).
- **Datos**: en esta versión viven en memoria y se cargan con datos de ejemplo al iniciar; la persistencia en MySQL/MariaDB está en el [roadmap](#7-roadmap).
- **Desarrollo**: el código está en GitHub (ramas `main`, `develop` y `feature/*`), los issues se siguen en Zube y Drone CI ejecuta las pruebas en cada push.

---

## 2. Requerimientos

| Componente | Requerimiento |
|---|---|
| Java | JDK 17 o superior para compilar (el proyecto compila a Java 17). Ejecuta GlassFish con la versión de JDK que pida tu versión del servidor (GlassFish 8 se recomienda con JDK 21). |
| Servidor de aplicaciones | GlassFish compatible con Jakarta EE 11 (GlassFish 8) |
| Servidor web | No hace falta: GlassFish entrega también las páginas |
| Base de datos | No se necesita en esta versión (datos en memoria) |
| Construcción | Maven 3.9 o superior (NetBeans incluye uno) |
| Paquetes | `jakarta.jakartaee-api` 11 (lo aporta GlassFish, alcance `provided`) y JUnit 5.10 para las pruebas. Bootstrap 5.3 se carga desde un CDN, por lo que los estilos requieren acceso a Internet. |
| IDE (opcional) | Apache NetBeans con soporte Jakarta EE |
| Navegador | Cualquiera actual (Chrome, Firefox, Edge, Safari) |

---

## 3. Instalación

### Ambiente de desarrollo

1. Instala un JDK 17 o superior, Maven y GlassFish 8 (o NetBeans, que puede descargar GlassFish).
2. Clona el repositorio y entra a la carpeta:
   ```
   git clone https://github.com/csosa-tecmilenio/MonteAura.git
   cd MonteAura
   git checkout develop
   ```
3. Con NetBeans: **File → Open Project**, elige la carpeta `MonteAura` y registra tu servidor en **Services → Servers → Add Server → GlassFish**. Pulsa **Run** (F6) para compilar, desplegar y abrir el navegador.
4. Con línea de comandos: `mvn clean package` genera `target/MonteAura.war`; se despliega como se explica más abajo.

### Cómo ejecutar las pruebas

Automáticas (JUnit 5: pruebas de dominio, servicios y del flujo del demo):

```
mvn test
```

En NetBeans: clic derecho al proyecto → **Test**. Drone CI las ejecuta también en cada push y pull request (archivo `.drone.yml`).

Manuales: sigue la lista de [docs/pruebas-aceptacion.md](docs/pruebas-aceptacion.md) con la aplicación desplegada y anota el resultado de cada caso.

### Implementación en producción (ambiente local)

Se despliega en el servidor de Monte Aura, dentro de su red local. Para la versión actual no se requiere la nube.

1. Genera el WAR: `mvn clean package` (queda en `target/MonteAura.war`) o descárgalo de la sección *Releases* del repositorio.
2. Inicia GlassFish: `asadmin start-domain`.
3. Despliega el WAR. Con la consola web (`http://servidor:4848`): **Applications → Deploy…** y elige el archivo. Con línea de comandos:
   ```
   asadmin deploy --force=true --contextroot MonteAura target/MonteAura.war
   ```
4. Abre `http://servidor:8080/MonteAura/` desde cualquier equipo de la red local. El puerto HTTP depende de tu instalación de GlassFish (por defecto 8080; si tu servidor usa otro, por ejemplo 8081, usa ese).
5. Para actualizar a una versión nueva repite el paso 3 con el WAR nuevo.

> Los datos viven en memoria: al reiniciar GlassFish o volver a desplegar el WAR se pierden y vuelven los datos de ejemplo (o el sistema vacío si se desactivan). La persistencia en base de datos está pendiente en el roadmap.

---

## 4. Configuración

La aplicación se configura con variables de entorno o propiedades del sistema de la JVM (`-D`). No hay archivos de contraseñas en el repositorio.

| Variable | Qué configura | Valor por defecto |
|---|---|---|
| `MONTEAURA_USUARIO` | Usuario inicial | `admin` |
| `MONTEAURA_CLAVE` | Contraseña inicial (mínimo 8 caracteres) | `MonteAura2026` |
| `MONTEAURA_DATOS_EJEMPLO` | `no` para iniciar sin datos de ejemplo | `si` |

**Cambia la contraseña por defecto antes de poner el sistema en uso.** En GlassFish se configura así y luego se reinicia el dominio:

```
asadmin create-jvm-options "-DMONTEAURA_USUARIO=admin"
asadmin create-jvm-options "-DMONTEAURA_CLAVE=UnaClaveLargaYPropia1"
asadmin create-jvm-options "-DMONTEAURA_DATOS_EJEMPLO=no"
asadmin restart-domain
```

Otros archivos de configuración del producto:

| Archivo | Para qué sirve |
|---|---|
| `pom.xml` | Dependencias, versión de Java y nombre del WAR (`MonteAura.war`) |
| `src/main/webapp/WEB-INF/web.xml` | Expiración de la sesión (30 minutos), cookie de sesión `HttpOnly` y codificación UTF-8 de las páginas |
| `.drone.yml` | Pipeline de integración continua (compila y ejecuta `mvn -B test`) |

Configuración de los requerimientos: GlassFish se instala descomprimiendo su paquete; el puerto de la aplicación es el `8080` y el de administración el `4848`. Si el servidor de Monte Aura tiene un firewall, abre el `8080` solo para la red local.

---

## 5. Uso

Entra a `http://servidor:8080/MonteAura/` e inicia sesión. La sesión se cierra sola tras 30 minutos sin actividad.

### Usuario final

Es la persona de Monte Aura que lleva el inventario y la producción.

**Inicio.** Muestra cuántos insumos y productos hay registrados y una lista de los insumos que están en su nivel mínimo o por debajo.

**Insumos** (menú *Insumos*)
- *Crear un insumo*: captura nombre, categoría, unidad (kg, pieza, ml…) y stock mínimo, y pulsa **Crear**. Empieza con existencia 0.
- *Registrar una entrada* (llegó material): escribe la cantidad en la fila del insumo y pulsa **Entrada**.
- *Registrar una salida* (se usó o se perdió material): escribe la cantidad y pulsa **Salida**. No permite sacar más de lo que hay.
- Las filas en amarillo con la etiqueta **En mínimo** indican que hay que reabastecer.
- *Eliminar*: quita un insumo del catálogo (pide confirmación).

**Productos** (menú *Productos*)
- Escribe el nombre del producto y, en cada insumo que use, la cantidad **por pieza**. Deja en blanco los que no use. Pulsa **Crear producto**. Un producto necesita al menos un insumo en su receta.

**Producción** (menú *Producción*)
- En la fila del producto escribe cuántas piezas se produjeron y pulsa **Registrar**. El sistema descuenta de inventario los insumos de la receta y suma las piezas al producto terminado.
- Si falta algún insumo, no se descuenta nada y se muestra un mensaje de error.
- La columna *Existencia* muestra el producto terminado disponible.

**Cerrar sesión**: botón arriba a la derecha.

### Usuario administrador

Es quien instala y mantiene el sistema en el servidor.

- **Instalar y actualizar**: sección [Instalación](#implementación-en-producción-ambiente-local).
- **Cambiar usuario o contraseña**: con las variables `MONTEAURA_USUARIO` y `MONTEAURA_CLAVE` (sección [Configuración](#4-configuración)) y reiniciando el dominio. En esta versión hay un solo usuario.
- **Iniciar sin datos de ejemplo**: `MONTEAURA_DATOS_EJEMPLO=no`.
- **Revisar errores**: bitácora de GlassFish en `glassfish/domains/domain1/logs/server.log`.
- **Iniciar y detener el servidor**: `asadmin start-domain` y `asadmin stop-domain`.
- **Datos**: están en memoria; reiniciar el servidor los borra. Mientras no exista la persistencia, conviene registrar en papel o en una hoja de cálculo el inventario real antes de cualquier reinicio.

---

## 6. Contribución

Se trabaja con ramas: `main` es la versión estable, `develop` integra el trabajo y cada tarea se desarrolla en una rama `feature/*`.

1. **Clona el repositorio** (o haz un *fork* si no tienes permisos de escritura):
   ```
   git clone https://github.com/csosa-tecmilenio/MonteAura.git
   cd MonteAura
   git checkout develop
   ```
2. **Elige un issue** de la lista de [Issues](../../issues) o crea uno nuevo con su descripción, análisis y solución.
3. **Crea tu rama** desde `develop`:
   ```
   git checkout -b feature/nombre-corto-de-la-tarea
   ```
4. **Haz tus cambios** y agrega o actualiza pruebas. Comprueba que pasan: `mvn test`.
5. **Haz commits pequeños** con un mensaje claro en español que diga qué cambió:
   ```
   git add .
   git commit -m "Agrega la alerta de stock mínimo en la pantalla de inicio"
   ```
6. **Sube tu rama**:
   ```
   git push -u origin feature/nombre-corto-de-la-tarea
   ```
7. **Abre el pull request** en GitHub hacia `develop`. En la descripción explica qué hiciste e indica el issue con `Refs #N`.
8. **Espera la revisión y la integración continua**: Drone debe mostrar el build en verde. Atiende los comentarios con nuevos commits en la misma rama.
9. **Merge**: cuando esté aprobado, se integra con **Create a merge commit**. Después puedes borrar la rama.
10. Para pasar a la versión estable se abre un pull request de `develop` hacia `main` con `Closes #N` de los issues terminados; al integrarlo se cierran los issues y se crea la versión (*release*) con su etiqueta.

---

## 7. Roadmap

Requerimientos que se implementarán en el futuro:

- Persistencia en MySQL/MariaDB con acceso a datos (DAO) y respaldo diario (issue 10).
- Cambio de contraseña y administración de usuarios desde la aplicación.
- Roles y permisos por tipo de usuario (issue 19).
- Reporte de costos y mermas por producción (issue 20).
- Reportes y exportación a CSV (issue 21).
- Ventas, facturación y contabilidad (issue 18).
- HTTPS y protección contra CSRF en los formularios.
- Migrar la capa web a Spring MVC.

---

## 8. Estructura del repositorio

```
src/main/java/com/mycompany/monteaura/
  dominio/    Insumo, Producto, Receta y reglas de negocio
  servicio/   InventarioService, ProduccionService, UsuarioService
  web/        Servlets, filtro de acceso y arranque de la aplicación
src/main/webapp/WEB-INF/   web.xml y vistas JSP
src/test/java/...          Pruebas JUnit 5
docs/
  arquitectura.png         Diagrama de la arquitectura
  pruebas-aceptacion.md    Casos de aceptación
  guion-demo.md            Guion del video de demostración
  issues/                  Detalle de cada tarea (descripción, análisis y solución)
  *.sh                     Scripts para crear issues, pull requests y versiones (GitHub CLI)
.drone.yml                 Integración continua
```

## Datos de la empresa

Las fórmulas, proveedores y costos reales de Monte Aura son confidenciales y no se publican en este repositorio. Solo se usan datos de ejemplo.
