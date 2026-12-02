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

## Discord Rich Presence (opcional)

CodeX IDE puede mostrar tu actividad en Discord (Ajustes → *Discord Rich Presence*).
Usa el **Discord Social SDK oficial** (Android, versión 1.10 o superior), cuya licencia
**no permite redistribuirlo**: el AAR no está en este repositorio y hay que descargarlo.

Sin el SDK la app compila y funciona igual; en Ajustes se verá
«No disponible: esta compilación no incluye el SDK de Discord». Nunca se simula una conexión.

1. En <https://discord.com/developers/applications> crea tu aplicación y activa **Discord Social SDK**.
2. Copia el **Application ID** (público). No uses ni guardes Client Secret en la app.
3. En *Discord Social SDK → Downloads* descarga el paquete Android y copia
   `discord_partner_sdk.aar` a `app/libs/` (está en `.gitignore`). El AAR contiene
   los encabezados y bibliotecas nativas que Gradle importa mediante Prefab.
4. Compila indicando el Application ID:

```bash
./gradlew assembleDebug -PDISCORD_APPLICATION_ID=123456789012345678 \
  -PdiscordSdk=true
```

Requiere NDK y CMake 3.22.1. Solo se compila `arm64-v8a` salvo que pases `-PdiscordAbis=arm64-v8a,armeabi-v7a`.
La compilación normal de GitHub Actions no incluye el SDK privado: genera una APK sin
Rich Presence funcional. Para probar la presencia real, compila localmente con el AAR
legítimo descargado desde el Developer Portal y comprueba el resultado en Discord Android.
En Android la presencia se publica por RPC con la app de Discord **instalada y con sesión iniciada**.

Privacidad: por defecto solo se envía el lenguaje. El nombre del proyecto y del archivo
son opcionales; nunca se envían rutas ni contenido de código.
