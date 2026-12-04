#!/usr/bin/env bash
# Ajusta los issues creados en la Fase III a lo que se implementó en la Fase IV.
# Uso: ./docs/actualizar-issues-fase4.sh [dueño/repositorio]
set -euo pipefail
REPO="${1:-csosa-tecmilenio/MonteAura}"

gh label create roadmap --color 5319e7 --description "Pendiente para una versión futura" --repo "$REPO" --force

gh issue edit 9 --repo "$REPO" --title "Configurar la capa web con Servlets, JSP y Bootstrap 5"
gh issue comment 9 --repo "$REPO" --body "Cambio de análisis: la capa web se implementó con Servlets y JSP (sin Spring MVC) para reducir dependencias y poder desplegar en GlassFish con lo que ya trae. Spring MVC pasa al roadmap."

gh issue edit 10 --repo "$REPO" --remove-milestone --add-label roadmap
gh issue comment 10 --repo "$REPO" --body "Pasa al roadmap: la versión 1.0 guarda los datos en memoria. La persistencia en MySQL/MariaDB con DAO y el respaldo diario se harán en una versión posterior."

gh issue comment 16 --repo "$REPO" --body "Hecho: el WAR se genera como MonteAura.war y se despliega en GlassFish (ver README). El respaldo de la base de datos queda en el roadmap junto con la persistencia (issue 10)."
