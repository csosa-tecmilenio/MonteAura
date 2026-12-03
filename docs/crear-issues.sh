#!/usr/bin/env bash
# Crea las etiquetas, los milestones (Beta y GA) y los issues del proyecto en GitHub.
# Requisitos: GitHub CLI (gh) con sesión iniciada (`gh auth login`).
# Uso: ./docs/crear-issues.sh [dueño/repositorio]
# Prueba sin crear nada: DRY_RUN=1 ./docs/crear-issues.sh
set -euo pipefail

REPO="${1:-csosa-tecmilenio/MonteAura}"
DIR="$(cd "$(dirname "$0")" && pwd)/issues"

run() {
  if [ "${DRY_RUN:-0}" = "1" ]; then printf 'gh'; printf ' %q' "$@"; printf '\n'; else gh "$@"; fi
}

label() { run label create "$1" --color "$2" --description "$3" --repo "$REPO" --force; }

# Tipo
label funcionalidad 0E8A16 "Funcionalidad del sistema"
label infraestructura 1D76DB "Configuración, CI y despliegue"
label seguridad B60205 "Requisitos de seguridad"
label pruebas FBCA04 "Pruebas"
label documentación 0075CA "Documentación"
label fuera-de-alcance-v1 7F7F7F "No se cubre en la primera versión"
# Módulo
label m1-seguridad D4C5F9 "Módulo 1: Seguridad"
label m2-insumos C2E0C6 "Módulo 2: Insumos"
label m3-produccion BFD4F2 "Módulo 3: Productos y producción"
# Prioridad
label prioridad-alta D93F0B "Prioridad alta"
label prioridad-media F9D0C4 "Prioridad media"
# Tiempo estimado
label est-2h EDEDED "Estimado: 2 horas"
label est-4h EDEDED "Estimado: 4 horas"
label est-8h EDEDED "Estimado: 8 horas"

# Milestones (etapas)
run api "repos/$REPO/milestones" -f title="Beta" -f description="Código de desarrollo: lógica de negocio, pruebas, persistencia y seguridad" > /dev/null
run api "repos/$REPO/milestones" -f title="GA" -f description="Versión final: pantallas, pruebas de aceptación, despliegue y documentación" > /dev/null

# Issues, en orden de archivo (el número del issue coincide con el del archivo).
for f in "$DIR"/*.md; do
  title="$(sed -n '2s/^title: //p' "$f")"
  labels="$(sed -n '3s/^labels: //p' "$f")"
  milestone="$(sed -n '4s/^milestone: //p' "$f")"
  body="$(awk '/^---$/{c++; next} c>=2{print}' "$f")"
  args=(issue create --repo "$REPO" --title "$title" --label "$labels" --body "$body")
  [ -n "$milestone" ] && args+=(--milestone "$milestone")
  run "${args[@]}"
done

# El issue 1 (CI) quedó resuelto en develop con la configuración inicial.
run issue comment 1 --repo "$REPO" --body "Resuelto en develop: se agregó JUnit 5 y el archivo .travis.yml. Falta activar el repositorio en Travis CI."
