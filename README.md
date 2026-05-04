# Sistema de Gestión de Funcionarios (Java & MySQL)
## Realizado por: Angela Alean

Este proyecto es una aplicación de escritorio desarrollada en Java para la gestión de funcionarios, utilizando una arquitectura de capas con el patrón **DAO (Data Access Object)** y una base de datos relacional **MySQL**.

## 🚀 Características
- **CRUD Completo**: Crear, listar y eliminar funcionarios.
- **Arquitectura Robusta**: Manejo de excepciones personalizadas y conexión segura.
- **Seguridad**: Configuración de base de datos mediante archivos `.properties` (excluidos del control de versiones).

## 🛠️ Requisitos
- Java JDK 8 o superior.
- MySQL Server 8.0.
- NetBeans IDE.

## ⚙️ Instalación y Configuración
1. Clonar el repositorio.
2. Importar el script SQL ubicado en `/sql/script.sql` (o el nombre que le diste).
3. **IMPORTANTE**: Crear un archivo llamado `config.properties` en la raíz del proyecto basado en `config.properties.example` y colocar sus credenciales locales.
