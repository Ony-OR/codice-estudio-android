#!/usr/bin/env bash
set -euo pipefail

echo "=== Códice Android · Compilador de APK ==="

if command -v gradle >/dev/null 2>&1; then
  echo "Ejecutando pruebas unitarias y generando APK con Gradle local..."
  gradle testDebugUnitTest assembleDebug
elif [ -x "./gradlew" ]; then
  echo "Ejecutando pruebas unitarias y generando APK con Gradle Wrapper..."
  ./gradlew testDebugUnitTest assembleDebug
else
  echo "No se encontró 'gradle' ni './gradlew' en el PATH."
  echo "Opciones:"
  echo "  1) Abre esta carpeta en Android Studio y pulsa Build > Build APK(s)."
  echo "  2) Instala Gradle 8.9+ y Android SDK (API 35) y vuelve a ejecutar este script."
  echo "  3) Sube este proyecto a GitHub: el workflow .github/workflows/build-apk.yml compilará el APK automáticamente."
  exit 1
fi

APK_PATH="app/build/outputs/apk/debug/app-debug.apk"
if [ -f "$APK_PATH" ]; then
  echo ""
  echo "✅ APK listo para instalar en tu Android:"
  echo "   $APK_PATH"
fi
