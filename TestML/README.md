# Product Comparison API

API REST desarrollada en Java con Spring Boot para administrar y comparar productos.
Permite crear, eliminar, listar, obtener y comparar productos.

## 📡 Endpoints

### ➕ Crear producto
POST /product

### 📄 Listar productos
GET /allProducts

### 🔍 Obtener producto por ID
GET /product/{id}

### ❌ Borrar producto por ID
DELETE /deleteProduct/{id}

### 🧹 Borrar todos
DELETE /erase

### ⚖️ Comparar productos
GET /compare/{id1}/{id2}

## 🚀 Tecnologías

- Java 21
- Spring Boot
- Spring Data JPA
- H2 / Persistencia en archivos JSON
- Maven

## 🛠️ Extras

- Base de datos en memoria para entorno test por H2, se termino optando con DataInitializer
- Con archivo data.sql no mantenia los datos creados
- Los Test fueron realizados con SpringBootTest y no con Mockito
