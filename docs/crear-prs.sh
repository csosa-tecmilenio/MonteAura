#!/usr/bin/env bash
# Abre los pull requests de las ramas de funcionalidad hacia develop.
# Primero sube las ramas:  git push -u origin main develop feature/inventario-insumos feature/productos-produccion
# Uso: ./docs/crear-prs.sh [dueño/repositorio]
set -euo pipefail
REPO="${1:-csosa-tecmilenio/MonteAura}"

gh pr create --repo "$REPO" --base develop --head feature/inventario-insumos \
  --title "Catálogo de insumos, entradas/salidas y alertas (RF-03, RF-04, RF-05)" \
  --body $'Agrega el catálogo de insumos, el registro de entradas y salidas y la alerta de stock mínimo, con pruebas JUnit.\n\nCloses #3\nCloses #4\nCloses #5'

# Integra este primer pull request (con "Create a merge commit") antes de abrir el segundo.
read -r -p "Cuando el primer pull request esté integrado, presiona Enter para abrir el segundo... "

gh pr create --repo "$REPO" --base develop --head feature/productos-produccion \
  --title "Productos, recetas y registro de producción (RF-06, RF-07, RF-08)" \
  --body $'Agrega productos con receta y el registro de producción, que descuenta insumos y suma producto terminado, con pruebas JUnit.\n\nCloses #6\nCloses #7\nCloses #8'
