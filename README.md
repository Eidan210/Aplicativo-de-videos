<div align="center">

<a href="https://streamcampus.vercel.app/">
  <img src="docs/img/banner.svg" alt="StreamCampus" width="100%"/>
</a>

<br/>

[![Frontend](https://img.shields.io/badge/Frontend-en_vivo-4338CA?style=for-the-badge&logo=vercel&logoColor=white)](https://streamcampus.vercel.app/)
![Java](https://img.shields.io/badge/Java-25-4338CA?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.2-4338CA?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-database-4338CA?style=for-the-badge&logo=postgresql&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-build-4338CA?style=for-the-badge&logo=gradle&logoColor=white)

**API REST de streaming de video para el campus.**<br/>
Canales, videos, comentarios, reacciones, playlists y suscripciones.

[¿Qué es StreamCampus?](#qué-es-streamcampus) ·
[Arquitectura](#arquitectura) ·
[Cómo ejecutarlo](#cómo-ejecutarlo) ·
[Documentación de la API](#documentación-de-la-api) ·
[Modelo de datos](#modelo-de-datos) ·
[Estructura del proyecto](#estructura-del-proyecto) ·
[Flujo de ramas](#flujo-de-ramas)

</div>

---

## ¿Qué es StreamCampus?

<img src="docs/assets/features.svg" alt="Usuarios, canales, videos, categorías, comentarios, reacciones, playlists y suscripciones" width="100%"/>

<details>
<summary><b>Ver la tabla de módulos</b></summary>

StreamCampus es el **backend** de una plataforma de videos para el campus: los usuarios tienen un canal, suben videos, se suscriben a otros canales, comentan, reaccionan y arman playlists.

| Módulo | Qué hace |
|---|---|
| 👤 Usuarios | Registro, consulta y actualización |
| 📡 Canales | Un canal por usuario |
| 🎬 Videos | CRUD, visibilidad y conteo de vistas |
| 🏷️ Categorías | CRUD de categorías de video |
| 💬 Comentarios | Comentar videos y eliminar comentarios |
| 👍 Reacciones | Reaccionar a un video y ver el conteo |
| 📃 Playlists | Crear y consultar listas de reproducción |
| 🔔 Suscripciones | Suscribirse / desuscribirse de canales |

---

</details>

## Importante: el backend debe estar corriendo

> [!IMPORTANT]
> El frontend desplegado en **https://streamcampus.vercel.app/** consume esta API en **`http://localhost:8080`**.
> Para que la página muestre datos debes tener:
>
> 1. **PostgreSQL** corriendo con la base de datos creada.
> 2. **Este backend** levantado en el **puerto 8080**.
>
> Si alguno de los dos no está activo, el frontend cargará pero sin información.

---

## Arquitectura

<p align="center">
  <img src="docs/img/arquitectura.svg" alt="Arquitectura" width="100%"/>
</p>

- **Controller** → expone los endpoints REST bajo `/api/**`.
- **Service** → reglas de negocio y validaciones.
- **Repository** → acceso a datos con Spring Data JPA.
- **DTOs** (`*Request` / `*Response`) para no exponer las entidades.
- **GlobalExceptionHandler** → respuestas de error uniformes (`ErrorResponse`).

---

## Cómo ejecutarlo

### 1. Requisitos

- JDK 25
- PostgreSQL
- (Gradle no es necesario: se usa el wrapper `gradlew`)

### 2. Crear la base de datos

```sql
CREATE DATABASE streamcampus;
```

Las tablas se crean solas al arrancar (`spring.jpa.hibernate.ddl-auto=update`).

### 3. Variables de entorno

Crea un archivo **`.env`** en la raíz del proyecto (no se sube al repo):

```properties
DB_URL=jdbc:postgresql://localhost:5432/streamcampus
DB_USER=postgres
DB_PASSWORD=tu_password
```

| Variable | Uso | Por defecto |
|---|---|---|
| `DB_URL` | URL JDBC de PostgreSQL | — |
| `DB_USER` | Usuario de la BD | — |
| `DB_PASSWORD` | Contraseña de la BD | — |
| `SPRING_PROFILES_ACTIVE` | Perfil `dev` o `prod` | `dev` |
| `CORS_ALLOWED_ORIGINS` | Orígenes permitidos en `prod` | `https://streamcampus.vercel.app` |

En `dev` ya están permitidos `localhost:5173`, `localhost:3000` y el frontend de Vercel.

### 4. Levantar el backend (puerto 8080)

```bash
./gradlew bootRun
```

En Windows:

```powershell
.\gradlew.bat bootRun
```

La API queda en **http://localhost:8080** ✅

### 5. Pruebas

```bash
./gradlew test
```

---

## Documentación de la API

Con el backend corriendo, abre Swagger UI:

👉 **http://localhost:8080/swagger-ui.html**

### Endpoints

<details open>
<summary><b>👤 Usuarios y 📡 Canales</b></summary>

| Método | Ruta | Descripción |
|---|---|---|
| `POST` | `/api/usuarios` | Crear usuario |
| `GET` | `/api/usuarios/{id}` | Obtener usuario |
| `PUT` | `/api/usuarios/{id}` | Actualizar usuario |
| `POST` | `/api/canales` | Crear canal |
| `GET` | `/api/canales/{id}` | Obtener canal |
| `PUT` | `/api/canales/{id}` | Actualizar canal |
| `GET` | `/api/usuarios/{id}/canal` | Canal de un usuario |

</details>

<details open>
<summary><b>🎬 Videos y 🏷️ Categorías</b></summary>

| Método | Ruta | Descripción |
|---|---|---|
| `POST` | `/api/videos` | Crear video |
| `GET` | `/api/videos` | Listar videos |
| `GET` | `/api/videos/{id}` | Obtener video |
| `PUT` | `/api/videos/{id}` | Actualizar video |
| `DELETE` | `/api/videos/{id}` | Eliminar video |
| `POST` | `/api/videos/{id}/vistas` | Sumar una vista |
| `POST` | `/api/categorias` | Crear categoría |
| `GET` | `/api/categorias` | Listar categorías |
| `GET` | `/api/categorias/{id}` | Obtener categoría |
| `PUT` | `/api/categorias/{id}` | Actualizar categoría |
| `DELETE` | `/api/categorias/{id}` | Eliminar categoría |

</details>

<details open>
<summary><b>💬 Comentarios y 👍 Reacciones</b></summary>

| Método | Ruta | Descripción |
|---|---|---|
| `POST` | `/api/videos/{id}/comentarios` | Comentar un video |
| `GET` | `/api/videos/{id}/comentarios` | Comentarios de un video |
| `DELETE` | `/api/comentarios/{id}` | Eliminar comentario |
| `PUT` | `/api/videos/{id}/reaccion` | Crear o cambiar reacción |
| `DELETE` | `/api/videos/{id}/reaccion` | Quitar reacción |
| `GET` | `/api/videos/{id}/reacciones` | Conteo de reacciones |

</details>

<details open>
<summary><b>📃 Playlists y 🔔 Suscripciones</b></summary>

| Método | Ruta | Descripción |
|---|---|---|
| `POST` | `/api/playlists` | Crear playlist |
| `GET` | `/api/playlists/{id}` | Obtener playlist |
| `POST` | `/api/canales/{id}/suscripciones` | Suscribirse a un canal |
| `DELETE` | `/api/canales/{id}/suscripciones` | Cancelar suscripción |
| `GET` | `/api/usuarios/{id}/suscripciones` | Suscripciones de un usuario |

</details>

---

## Modelo de datos

<p align="center">
  <img src="docs/img/modelo-datos.svg" alt="Modelo de datos" width="100%"/>
</p>

---

## Estructura del proyecto

```text
src/main/java/com/campus/streamcampus
├── config/        # CORS y manejo global de errores
├── controller/    # Endpoints REST
├── dto/           # Request / Response
├── entity/        # Entidades JPA
├── exception/     # Excepciones de negocio
├── repository/    # Spring Data JPA
└── service/       # Lógica de negocio
src/main/resources
├── application.properties
├── application-dev.properties
└── application-prod.properties
```

---

## Flujo de ramas

| Rama | Propósito |
|---|---|
| `main` | Versión estable |
| `develop` | Integración de funcionalidades terminadas |
| `integration/*` | Unión de varias features antes de pasar a `develop` |
| `feature/*` | Desarrollo de cada funcionalidad |

Commits con [Conventional Commits](https://www.conventionalcommits.org/es/): `feat:`, `fix:`, `docs:`, `chore:`…

<div align="center">
<br/>
<sub>Hecho por el equipo de StreamCampus · <a href="https://eidan210.github.io/portafolio-junior/">Portafolio de Eidan210</a></sub>
</div>
