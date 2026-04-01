# 🛒 Tienda API — Spring Boot REST API

Proyecto de aprendizaje desarrollado durante el curso de **Acceso a Datos**.

## 📋 Descripción
API REST completa construida con Spring Boot que gestiona usuarios
conectándose a una base de datos MySQL mediante Hibernate/JPA.

## 🛠️ Tecnologías utilizadas
- **Java 21**
- **Spring Boot 3.5.13**
- **Spring Data JPA / Hibernate**
- **MySQL**
- **Lombok**
- **Maven**

## 📁 Estructura del proyecto
```
src/main/java/com/example/tienda/
├── controller/
│   └── UsuarioController.java   # Endpoints REST
├── model/
│   └── Usuario.java             # Entidad JPA
├── repository/
│   └── UsuarioRepository.java   # Acceso a datos
└── service/
    └── UsuarioService.java      # Lógica de negocio
```

## 🚀 Endpoints disponibles

| Método | URL | Descripción |
|--------|-----|-------------|
| GET | /usuarios | Obtener todos los usuarios |
| GET | /usuarios/{id} | Obtener usuario por ID |
| POST | /usuarios | Crear nuevo usuario |
| DELETE | /usuarios/{id} | Eliminar usuario |

## ⚙️ Configuración

1. Crea una base de datos MySQL llamada `reservas`
2. Configura `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/reservas
spring.datasource.username=root
spring.datasource.password=
```
3. Ejecuta `TiendaApplication.java`
4. Accede a `http://localhost:8080/usuarios`

## 📚 Temas del curso cubiertos
- ✅ Tema 1: Flujos de datos (ficheros, objetos, JSON)
- ✅ Tema 2: JDBC (conexión directa a MySQL)
- ✅ Tema 3: Hibernate (ORM, relaciones)
- ✅ Tema 5: Spring Boot (REST API)
```

---


```
