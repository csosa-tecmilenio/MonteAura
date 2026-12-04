#!/usr/bin/env bash
# Abre el pull request de develop hacia main (versión GA). Al integrarlo con un merge commit
# se cierran los issues terminados, porque GitHub solo cierra con "Closes" en la rama por defecto.
# Uso: ./docs/crear-pr-ga.sh [dueño/repositorio]
set -euo pipefail
REPO="${1:-csosa-tecmilenio/MonteAura}"
gh pr create --repo "$REPO" --base main --head develop \
  --title "Versión 1.0.0 (GA)" \
  --body $'Integra a main la versión final: lógica de negocio, pantallas, inicio de sesión, pruebas y documentación.\n\nCloses #1\nCloses #2\nCloses #3\nCloses #4\nCloses #5\nCloses #6\nCloses #7\nCloses #8\nCloses #9\nCloses #11\nCloses #12\nCloses #13\nCloses #14\nCloses #15\nCloses #16\nCloses #17'
