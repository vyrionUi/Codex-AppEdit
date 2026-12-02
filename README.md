# CodeX IDE

IDE móvil nativo para Android (Jetpack Compose + Sora Editor).

## Obtener el APK desde GitHub

1. Sube el proyecto a un repositorio de GitHub (rama `main`).
2. Ve a **Actions → Build APK**. Se ejecuta solo en cada push, o manualmente con **Run workflow**.
3. Al terminar, abre la ejecución y descarga el artefacto **codex-ide-debug-apk** (APK instalable directamente).

### APK release firmado (opcional)

Crea tu keystore una sola vez:

```bash
keytool -genkeypair -v -keystore my-upload-key.jks -alias upload \
  -keyalg RSA -keysize 2048 -validity 10000
base64 -w0 my-upload-key.jks   # macOS: base64 -i my-upload-key.jks
```

En **Settings → Secrets and variables → Actions** añade:

| Secret | Valor |
|---|---|
| `KEYSTORE_BASE64` | salida del comando base64 |
| `STORE_PASSWORD` | contraseña del keystore |
| `KEY_PASSWORD` | contraseña de la clave |
| `KEY_ALIAS` | (opcional) alias, por defecto `upload` |

Con los secrets presentes, el workflow también genera **codex-ide-release-apk**.

### Publicar una Release

```bash
git tag v1.0
git push --tags
```

El APK se adjunta automáticamente a la Release de GitHub.

## Compilar en local

```bash
./gradlew assembleDebug   # APK en app/build/outputs/apk/debug/
```

Requiere JDK 17+ y Android SDK (API 36).
