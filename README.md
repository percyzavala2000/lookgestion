#  LookGestión API

Es un sistema de gestion de moda para vendedores, Aplicación backend desarrollada en **Spring Boot** con **PostgreSQL** que gestiona usuarios, autenticación y productos.  
El sistema incluye seguridad mediante **JWT (JSON Web Token)** y control de **roles (USER y ADMIN)**.

---
##  Tecnologías utilizadas

| Tecnología | Descripción |
|-------------|-------------|
| **Java 17** | Lenguaje principal |
| **Spring Boot 3.3.3** | Framework principal |
| **Spring Security + JWT** | Autenticación y autorización |
| **Spring Data JPA** | ORM y persistencia |
| **PostgreSQL 15** | Base de datos |
| **Docker / Docker Compose** | Contenedorización |
| **Gradle** | Sistema de build |
---
##  Características principales

- Registro y autenticación de usuarios (JWT).
- Roles definidos: **Admin** y **User**.
- CRUD completo de productos.
- Persistencia de datos con **JPA/Hibernate**.
- Base de datos **PostgreSQL 15**.
-  **Docker Compose**.

---
##  Estructura de proyecto

```bash
lookgestion/
 ├── build.gradle
 ├── settings.gradle
 ├── Dockerfile
 ├── docker-compose.yml
 └── src/
     ├── main/
     │   ├── java/com/lookgestion/
     │   │   ├── LookgestionApplication.java
     │   │   ├── auth/
     │   │   │   ├── controller/
     │   │   │   ├── dto/
     │   │   │   ├── entities/
     │   │   │   ├── services/
     │   │   │   ├── repository/
     │   │   │   └── security/
     │   │   │
     │   │   ├── common/
     │   │   │   ├── dtos/
     │   │   │   └── handler/
     │   │   │
     │   │   ├── files/
     │   │   │   ├── controller/
     │   │   │   ├── Entities/
     │   │   │   ├── Repository
     │   │   │   └── Services
     │   │   │
     │   │   ├── products/
     │   │   │   ├── controller/
     │   │   │   ├── entities/
     │   │   │   ├── dtos/
     │   │   │   ├── Repository/
     │   │   │   └── Service/
     │   │   │
     │   │   ├── config/
     │   │   │   └── webConfig
     │   │   └── seed/
     │   │       └── SeedService
     │   └── resources/
     │       ├── application.yml
     │       └── static/
     └── test/

```



### Construir el proyecto
# compilar localmente:
```bash
./gradlew build
```

#Levantar el entorno con Docker
 ```bash
 docker-compose up --build -d
 ```
#Ver logs de la aplicación
```bash
docker logs -f lookgestion-app
```

### Endpoints principales (Operaciones Rest)
## Autenticación (/api/auth)
``` bash
| Método | Endpoint        | Descripción                                          |
| ------ | --------------- | ---------------------------------------------------- |
| POST   | `/register`     | Registrar usuario nuevo                              |
| POST   | `/login`        | Iniciar sesión y obtener token                       |
| GET    | `/check-status` | Verificar autenticación del usuario 
```
### Productos (/api/products)
```bash
| Método | Endpoint             | Descripción         | Rol requerido |
| ------ | -------------------- | ------------------- | ------------- |
| GET    | `/api/products`      | Listar productos    | Público       |
| GET    | `/api/products/{id}` | Ver producto por ID | Público       |
| POST   | `/api/products`      | Crear producto      | ADMIN | USER  |
| PUT    | `/api/products/{id}` | Actualizar producto | ADMIN         |
| DELETE | `/api/products/{id}` | Eliminar producto   | ADMIN         |

```

## Controladores
- **AuthController**
- **ProductController**

### Entidades
- **User**
- **Product**
### Seguridad
- **Tokens** 
- **Roles**
- **Endpoints protegidos**
