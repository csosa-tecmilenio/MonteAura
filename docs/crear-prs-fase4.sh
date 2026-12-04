#!/usr/bin/env bash
# Abre los pull requests de la Fase IV hacia develop, uno por uno, en orden.
# Antes: git push -u origin feature/autenticacion feature/pantallas-insumos feature/pantallas-produccion \
#                           feature/empaquetado-war feature/pruebas-aceptacion feature/documentacion
# Después de abrir cada pull request, intégralo en GitHub con "Create a merge commit"
# y presiona Enter para abrir el siguiente (cada rama parte de la anterior).
# Uso: ./docs/crear-prs-fase4.sh [dueño/repositorio]
set -euo pipefail
REPO="${1:-csosa-tecmilenio/MonteAura}"

abrir() {  # rama  título  descripción
  gh pr create --repo "$REPO" --base develop --head "$1" --title "$2" --body "$3"
  read -r -p "Integra el pull request en GitHub (Create a merge commit) y presiona Enter para continuar... "
}

abrir feature/autenticacion "Inicio y cierre de sesión (RF-01, RF-02)" \
$'Agrega UsuarioService con contraseñas protegidas con PBKDF2, inicio y cierre de sesión, expiración a los 30 minutos y filtro que protege las pantallas.\n\nRefs #11\nRefs #12'

abrir feature/pantallas-insumos "Pantalla de insumos (RF-03, RF-04, RF-05)" \
$'Agrega la pantalla de insumos con catálogo, entradas, salidas y alerta de stock mínimo.\n\nRefs #13'

abrir feature/pantallas-produccion "Pantallas de productos y producción (RF-06, RF-07, RF-08)" \
$'Agrega las pantallas de productos con recetas y de producción, y pruebas del flujo que se muestra en el demo. Con esto queda armada la capa web con Servlets, JSP y Bootstrap 5.\n\nRefs #9\nRefs #14'

abrir feature/empaquetado-war "Nombre del WAR para el despliegue" \
$'Fija el nombre del WAR como MonteAura.war para desplegar en /MonteAura.\n\nRefs #16'

abrir feature/pruebas-aceptacion "Pruebas de aceptación" \
$'Agrega la lista de casos de aceptación de los requerimientos.\n\nRefs #15'

abrir feature/documentacion "Documentación de la Fase IV" \
$'Reescribe el README (resumen, requerimientos, instalación, configuración, uso, contribución y roadmap) y agrega el guion del demo.\n\nRefs #17'

echo "Listo. Cuando termines el video, corre ./docs/crear-pr-ga.sh para pasar develop a main."
