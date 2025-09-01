# Proyecto: APK Peluquería Denis

**Evidencia:** GA8-220501096-AA2-EV02  
**Ficha:** 22977467  
**Autor:** John Jairo Zamudio Agudelo  

---

## Descripción del Proyecto
Peluquería Denis es una aplicación móvil Android que proporciona un sistema de autenticación seguro para los clientes de una peluquería.  
La aplicación permite:  
- Registro de usuarios con validación robusta de contraseñas  
- Inicio de sesión seguro  
- Dashboard personalizado  

---

## Características Principales
- Registro de usuarios con validación de contraseñas en tiempo real  
- Autenticación segura mediante hashing con *salt*  
- Dashboard personalizado con bienvenida al usuario  
- Gestión de sesiones persistente  
- Interfaz intuitiva y fácil de usar  
- Base de datos local SQLite para almacenamiento seguro  

---

## Tecnologías Utilizadas
- Lenguaje: **Java 17**  
- Plataforma: **Android SDK 34** (mínimo API 21)  
- Base de Datos: **SQLite** con `SQLiteOpenHelper`  
- Almacenamiento local: **SharedPreferences**  
- Seguridad: **Hashing SHA-256 con salt**  
- Testing: **JUnit, Mockito**  

---

## Requisitos del Sistema
- Android 5.0 (API 21) o superior  
- 50 MB de espacio libre  
- Conexión a Internet **no requerida** (funcionalidad offline)  

---

## Instalación

### Opción 1: Instalar APK directamente
1. Descargar el archivo **app-debug.apk** [Descargar aquí](apk/app-debug.apk)
2. Habilitar *Fuentes desconocidas* en ajustes de seguridad  
3. Ejecutar el archivo APK e instalar  

### Opción 2: Compilar desde código fuente
```bash
git clone https://github.com/SenaEdu608/apk_peluqueria_denis.git
```
1. Abrir el proyecto en **Android Studio**  
2. Sincronizar dependencias de Gradle  
3. Ejecutar en emulador o dispositivo físico:  
   ```bash
   ./gradlew installDebug
   ```

---

## Estructura del Proyecto
```text
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/peluqueriadenis/
│   │   │   ├── data/local/          # Modelos y base de datos
│   │   │   ├── ui/auth/             # Activities de autenticación
│   │   │   ├── ui/dashboard/        # Activity principal
│   │   │   └── utils/               # Utilidades diversas
│   │   └── res/                     # Recursos de la app
│   └── test/                        # Pruebas unitarias
└── build.gradle                     # Configuración de build
```

---

## Funcionalidades

### Registro de Usuario
- Validación en tiempo real de contraseñas  
- Requisitos de contraseña:  
  - Mínimo 8 caracteres  
  - Al menos una mayúscula y una minúscula  
  - Al menos un número  
  - Al menos un carácter especial  
- Almacenamiento seguro con técnica salt + hash  

### Inicio de Sesión
- Autenticación contra base de datos local  
- Mensajes de error descriptivos  
- Redirección automática al dashboard  

### Dashboard
- Bienvenida personalizada con nombre de usuario  
- Opción para cerrar sesión  
- Diseño limpio y centrado  

---

## Seguridad
- **Hashing de contraseñas:** Uso de SHA-256 con *salt* único por usuario  
- **Validación robusta:** múltiples requisitos de contraseñas  
- **Almacenamiento seguro:** credenciales protegidas en SQLite  
- **Gestión de sesiones:** SharedPreferences encriptadas  

---

## Testing
Ejecutar todas las pruebas:
```bash
./gradlew test
```
Ejecutar pruebas específicas:
```bash
./gradlew test --tests "*.PasswordValidatorTest"
./gradlew test --tests "*.PasswordHasherTest"
./gradlew test --tests "*.SessionManagerTest"
```

---

## Uso de la Aplicación
1. **Primer uso:** Registrar una nueva cuenta con email y contraseña válidos  
2. **Iniciar sesión:** Usar las credenciales creadas  
3. **Dashboard:** Ver la pantalla de bienvenida personalizada  
4. **Cerrar sesión:** Volver a la pantalla de login  

---

## Repositorio
[Repositorio en GitHub](https://github.com/SenaEdu608/apk_peluqueria_denis.git)
