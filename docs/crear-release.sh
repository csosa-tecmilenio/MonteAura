#!/usr/bin/env bash
# Crea las versiones (etiquetas) en GitHub.
#   ./docs/crear-release.sh beta <commit>      versión Beta (pre-release) sobre el commit indicado
#   ./docs/crear-release.sh ga <ruta-al-war>   versión 1.0.0 sobre main, con el WAR adjunto
# El commit de la Beta se busca con:  git log develop --merges --oneline
# Uso opcional del repositorio: REPO=dueño/repositorio ./docs/crear-release.sh ...
set -euo pipefail
REPO="${REPO:-csosa-tecmilenio/MonteAura}"

case "${1:-}" in
  beta)
    gh release create v0.1.0-beta --repo "$REPO" --target "${2:?Indica el commit de la Beta}" --prerelease \
      --title "MonteAura 0.1.0 Beta" \
      --notes "Etapa Beta: lógica de negocio de insumos, recetas y producción, con pruebas JUnit e integración continua."
    ;;
  ga)
    gh release create v1.0.0 "${2:?Indica la ruta del WAR, por ejemplo target/MonteAura.war}" --repo "$REPO" --target main \
      --title "MonteAura 1.0.0 (GA)" \
      --notes "Versión final: inicio y cierre de sesión, insumos, productos con receta y producción, pruebas, documentación y WAR para GlassFish."
    ;;
  *)
    echo "Uso: $0 beta <commit> | ga <ruta-al-war>"; exit 1;;
esac
