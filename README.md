# 🎱 PoolManager

Sistema de gestión para negocios de billar y bolirana. Permite administrar mesas, sesiones de juego y consumos, calculando automáticamente el valor a cobrar por tiempo jugado y productos consumidos.

## 📸 Descripción

PoolManager permite a un negocio de billar:

- Registrar sus mesas de billar y boliranas con precio por hora
- Iniciar y finalizar sesiones de juego
- Agregar consumos (productos) a cada sesión
- Calcular automáticamente el total a cobrar (tiempo + consumos)
- Gestionar su catálogo de productos

## 🛠️ Tecnologías

**Backend**

- Java 17
- Spring Boot 3
- Spring Security + JWT
- PostgreSQL
- Docker
- Swagger / OpenAPI

**Frontend**

- Vue 3 (Composition API)
- Pinia (manejo de estado)
- Vue Router
- Axios
- Bootstrap 5
- Cypress (pruebas E2E)

## 📁 Estructura del proyecto

poolmanager/
├── billar-service/ ← Backend Spring Boot
└── frontend/ ← Frontend Vue

## 🚀 Cómo correr el proyecto

### Requisitos

- Docker y Docker Compose
- Node.js 18+

### 1. Backend y base de datos

En la raíz del proyecto corre:

```bash
docker-compose up --build
```

Esto levanta automáticamente:

- PostgreSQL en el puerto `5435`
- Backend Spring Boot en `http://localhost:8083`

### 2. Frontend

```bash
cd frontend
npm install
npm run dev
```

El frontend corre en `http://localhost:5173`

### 3. Usuario por defecto

Crea un usuario desde Swagger o Postman:

POST http://localhost:8083/app-billar/users
{
"name": "admin",
"password": "admin123"
}

## 🔐 Autenticación

La app usa JWT. Al iniciar sesión el token se guarda en localStorage y se envía automáticamente en cada request.

El único endpoint público es:

POST /app-billar/users/login

## 🧪 Pruebas E2E

Con el frontend y backend corriendo:

```bash
cd frontend
npx cypress open
```

Selecciona E2E Testing → Chrome → y corre los specs disponibles.

## 📌 Endpoints principales

| Método | Endpoint                            | Descripción      |
| ------ | ----------------------------------- | ---------------- |
| POST   | /app-billar/users/login             | Login            |
| GET    | /app-billar/recursos                | Listar recursos  |
| POST   | /app-billar/recursos                | Crear recurso    |
| POST   | /app-billar/sessions                | Iniciar sesión   |
| PATCH  | /app-billar/sessions/{id}/finalizar | Finalizar sesión |
| POST   | /app-billar/consumos                | Agregar consumo  |
| GET    | /app-billar/products                | Listar productos |

## 👨‍💻 Autor

Cristian Guzmán  
[GitHub](https://github.com/CRISTIANGUZMAN-DR)
