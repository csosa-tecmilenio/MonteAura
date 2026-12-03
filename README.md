# MonteAura

Sistema web para controlar los insumos y la producción de **Monte Aura**, empresa dedicada a la fabricación de velas y productos aromáticos.
Proyecto integrador del certificado de Java de Tecmilenio.

## Qué resuelve

- Control de insumos (cera, mechas, fragancias, colorantes, envases) con entradas, salidas y alertas de stock mínimo.
- Recetas por producto y registro de producción: al producir se descuentan los insumos y se suman las piezas al producto terminado.

El alcance completo está en la especificación de requerimientos (Fase II) y en los issues del repositorio.

## Estado

| Etapa | Contenido |
|---|---|
| **Beta** | Lógica de negocio (insumos, recetas, producción), pruebas, Spring MVC, persistencia e inicio de sesión |
| **GA** | Pantallas, pruebas de aceptación, despliegue y documentación |

El avance se ve en los milestones **Beta** y **GA** y en el tablero de Zube.

## Estructura

```
src/main/java/com/mycompany/monteaura/
  dominio/    Insumo, Producto, Receta y reglas de negocio
  servicio/   InventarioService, ProduccionService
src/test/java/...   Pruebas JUnit 5
docs/
  arquitectura.png  Diagrama de la arquitectura
  issues/           Detalle de cada tarea (descripción, análisis y solución)
  crear-issues.sh   Crea etiquetas, milestones e issues en GitHub (gh CLI)
  crear-prs.sh      Abre los pull requests de las ramas de funcionalidad
```

## Flujo de ramas

- `main`: versión estable (GA).
- `develop`: integración del código de desarrollo (Beta).
- `feature/*`: una rama por tarea; se integra a `develop` con pull request.

## Pruebas

```
mvn test
```

La integración continua (Travis CI, archivo `.travis.yml`) compila el proyecto y ejecuta las pruebas en cada push y pull request. Requiere JDK 17 o superior.

## Datos de la empresa

Las fórmulas, proveedores y costos reales de Monte Aura son confidenciales y no se publican en este repositorio. Solo se usan datos de ejemplo.
