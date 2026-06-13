# 🐾 VetCare — Sistema de Gestión Veterinaria

Aplicación web Spring Boot para gestión de mascotas y razas, usando la plantilla
adminHMD, base de datos MySQL en **Aiven.io** y despliegue en **Render.com**.

---

## 📁 Estructura de Paquetes

```
src/main/java/com/veterinaria/
├── VeterinariaApplication.java
├── controllers/
│   ├── SecurityConfig.java        ← Configuración Spring Security
│   ├── AuthController.java        ← Login / Registro
│   ├── DashboardController.java   ← Página principal
│   ├── MascotaController.java     ← CRUD mascotas (REST + Thymeleaf)
│   ├── RazaController.java        ← CRUD razas (REST + Thymeleaf)
│   └── EstadisticasController.java
├── entities/
│   ├── Usuario.java
│   ├── Raza.java
│   └── Mascota.java
├── repositories/
│   ├── UsuarioRepository.java
│   ├── RazaRepository.java
│   └── MascotaRepository.java
└── services/
    ├── UsuarioService.java
    ├── RazaService.java
    └── MascotaService.java

src/main/resources/
├── templates/
│   ├── layout.html               ← Fragmentos (sidebar, navbar, scripts)
│   ├── dashboard.html
│   ├── auth/
│   │   ├── login.html
│   │   └── registro.html
│   ├── mascotas/
│   │   └── lista.html            ← CRUD con modales + Fetch + jQuery
│   ├── razas/
│   │   └── lista.html
│   └── estadisticas/
│       └── index.html            ← Gráficas con Chart.js
├── static/                       ← CSS, JS, Bootstrap Icons (de adminHMD)
└── application.properties

sql/
└── schema.sql                    ← Script completo para Aiven.io
```

---

## 🗄️ Paso 1 — Configurar Base de Datos en Aiven.io

1. Crea una cuenta en [https://aiven.io](https://aiven.io)
2. Crea un nuevo servicio **MySQL**
3. En el panel de tu servicio, copia:
   - **Host** (ej. `mysql-xxx.aivencloud.com`)
   - **Port** (ej. `12345`)
   - **User** (ej. `avnadmin`)
   - **Password**
4. Conéctate con tu cliente MySQL favorito y ejecuta `sql/schema.sql`
5. Edita `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://TU-HOST.aivencloud.com:PORT/veterinaria?useSSL=true&requireSSL=true
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
```

---

## 🚀 Paso 2 — Ejecutar en local

```bash
# Prerequisito: JDK 17, Maven 3.8+

mvn spring-boot:run
# Accede en: http://localhost:8080

# Login con las credenciales de ejemplo:
# Email:    admin@veterinaria.com
# Password: admin123
```

---

## ☁️ Paso 3 — Desplegar en Render.com

### 3.1 Empaquetar la aplicación

```bash
mvn clean package -DskipTests
# Genera: target/veterinaria-0.0.1-SNAPSHOT.jar
```

### 3.2 Subir a GitHub

```bash
git init
git add .
git commit -m "VetCare initial commit"
git remote add origin https://github.com/TU-USUARIO/veterinaria.git
git push -u origin main
```

### 3.3 Crear el servicio en Render

1. Entra a [https://render.com](https://render.com) y crea cuenta
2. Clic en **New → Web Service**
3. Conecta tu repositorio de GitHub
4. Configura:
   - **Environment**: `Java`
   - **Build Command**: `mvn clean package -DskipTests`
   - **Start Command**: `java -jar target/veterinaria-0.0.1-SNAPSHOT.jar`
5. En **Environment Variables** agrega:
   ```
   SPRING_DATASOURCE_URL     = jdbc:mysql://TU-HOST.aivencloud.com:PORT/veterinaria?useSSL=true
   SPRING_DATASOURCE_USERNAME = TU_USUARIO
   SPRING_DATASOURCE_PASSWORD = TU_PASSWORD
   SERVER_PORT               = 10000
   ```
6. Clic en **Create Web Service**

> ⚠️ Render puede tardar 3–5 minutos en el primer despliegue.

---

## 🔧 Funcionalidades del Sistema

| Módulo          | Descripción |
|-----------------|-------------|
| **Login**       | Autenticación con email/contraseña via Spring Security |
| **Registro**    | Creación de cuenta con validaciones y BCrypt |
| **Dashboard**   | Métricas generales y últimas mascotas registradas |
| **Mascotas**    | CRUD completo: crear, ver, editar, eliminar + búsqueda + CSV |
| **Razas**       | CRUD completo con validación de integridad referencial |
| **Estadísticas**| Gráficas de barras (mascotas/raza) y dona (distribución de edades) |

---

## 🛠️ Tecnologías

- **Backend**: Spring Boot 3.2, Spring Security, Spring Data JDBC
- **Frontend**: Thymeleaf, Bootstrap 5 (adminHMD), Bootstrap Icons
- **JS**: jQuery 3.7, Fetch API, Chart.js 4
- **Base de datos**: MySQL (Aiven.io)
- **Despliegue**: Render.com

---

## 🔒 Seguridad

- Contraseñas encriptadas con **BCrypt**
- Protección CSRF de Spring Security (tokens en formularios y headers Fetch)
- Rutas protegidas: solo `/auth/**` y recursos estáticos son públicos
- El usuario admin de ejemplo usa la contraseña `admin123` — **cámbiala tras el primer despliegue**
