# CoopBEB - Sistema Financiero

Sistema de gestión de clientes y productos financieros para la cooperativa **BEB**. Proyecto desarrollado como Trabajo Final del curso *Programación para Desarrollo de Software with Oracle* (SENATI), enfocado en el rediseño completo del modelo de base de datos y la construcción de una nueva interfaz de escritorio.

## 📋 Descripción del proyecto

La cooperativa "BEB" ofrece productos financieros como cuentas de ahorro, créditos personales y planes de inversión. Su sistema anterior presentaba una base de datos mal diseñada, con relaciones inadecuadas entre tablas y un modelo conceptual defectuoso, lo que generaba datos incorrectos, asesorías equivocadas y fallas en la administración de inventarios de productos financieros.

Este proyecto resuelve esos problemas mediante:

- Un **rediseño completo del modelo de base de datos** en Oracle, correctamente normalizado.
- Una **nueva aplicación de escritorio en Java** con interfaz amigable, conectada a la base de datos mediante JDBC.

## ✨ Características principales

- **Modelo Entidad-Relación (ER)** con las entidades: Clientes, Cuentas de Ahorro, Planes de Inversión, Transacciones, Productos Financieros y Asesores Financieros.
- **Historificación de datos**, para conservar el historial de cambios y operaciones.
- **Base de datos normalizada**, evitando redundancia y asegurando la integridad referencial.
- **Consultas SQL avanzadas en Oracle**: subconsultas correlacionadas, uniones (INNER, NATURAL, cruzadas, externas) y sentencias de agrupación (`GROUP BY`, `HAVING`, `ROLLUP`, `CUBE`).
- **Interfaz gráfica en Java SE + Swing**, con formularios para la gestión de clientes/cuentas y reportes dinámicos para asesores y clientes.
- **Conexión a Oracle mediante JDBC**, permitiendo insertar, actualizar, eliminar y consultar registros.

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java SE | Lógica de la aplicación |
| Swing | Interfaz gráfica de escritorio |
| Oracle Database | Motor de base de datos |
| JDBC | Conexión Java ↔ Oracle |
| SQL (Oracle) | Modelado, normalización y consultas avanzadas |

## 🗂️ Estructura del proyecto

```
CoopBEB-SistemaFinanciero/
├── src/
│   ├── modelo/          # Clases de entidades (Cliente, Cuenta, Transaccion, etc.)
│   ├── vista/           # Formularios Swing (JFrame, JPanel)
│   ├── controlador/     # Lógica de negocio y validaciones
│   └── conexion/        # Clase de conexión JDBC a Oracle
├── sql/
│   ├── modelo_er.sql        # Script de creación de tablas (DDL)
│   ├── datos_prueba.sql     # Inserts de datos de prueba (DML)
│   └── consultas.sql        # Consultas avanzadas (JOIN, GROUP BY, ROLLUP, CUBE)
├── docs/
│   └── diagrama_er.png      # Diagrama Entidad-Relación
├── README.md
└── LICENSE
```

> Ajusta esta estructura a como organices tus paquetes reales en el proyecto Java.

## 🧩 Modelo Entidad-Relación

Entidades principales y sus relaciones:

- **Cliente** — puede tener una o varias **Cuentas de Ahorro** y **Planes de Inversión**.
- **Cuenta de Ahorro** — registra **Transacciones** (depósitos, retiros).
- **Plan de Inversión** — vinculado a un **Producto Financiero** y a un **Cliente**.
- **Asesor Financiero** — atiende a uno o varios **Clientes** y gestiona sus **Productos Financieros**.
- **Producto Financiero** — catálogo de productos ofrecidos (cuentas, créditos, inversiones).

*(Incluye aquí tu diagrama ER como imagen: `docs/diagrama_er.png`)*

## ⚙️ Instalación y configuración

### Requisitos previos

- JDK 8 o superior
- Oracle Database (11g o superior) / Oracle Express Edition
- Driver JDBC de Oracle (`ojdbc8.jar` o similar)
- IDE recomendado: NetBeans o IntelliJ IDEA

### Pasos

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/CoopBEB-SistemaFinanciero.git
   ```
2. Crear la base de datos y ejecutar el script de creación de tablas:
   ```sql
   @sql/modelo_er.sql
   ```
3. (Opcional) Cargar datos de prueba:
   ```sql
   @sql/datos_prueba.sql
   ```
4. Configurar la cadena de conexión JDBC en la clase de conexión (usuario, contraseña, host, puerto, SID/servicio):
   ```java
   String url = "jdbc:oracle:thin:@localhost:1521:xe";
   String usuario = "tu_usuario";
   String password = "tu_password";
   ```
5. Agregar el driver `ojdbc8.jar` al classpath del proyecto.
6. Ejecutar la clase principal (`Main.java`) desde el IDE.

## ▶️ Uso

1. Iniciar la aplicación: se abre la ventana principal con el menú de gestión.
2. Registrar clientes, cuentas y planes de inversión desde los formularios correspondientes.
3. Consultar reportes dinámicos (saldos, movimientos, clientes por asesor) desde el módulo de reportes.
4. Todas las operaciones (alta, baja, modificación) quedan reflejadas en la base de datos mediante JDBC.

## 📸 Capturas de pantalla

Ventana de Inicio:
<img width="726" height="513" alt="image" src="https://github.com/user-attachments/assets/04ef7ac7-6895-4fc8-b64b-d6f961059dff" />

Reporte General:
<img width="704" height="584" alt="image" src="https://github.com/user-attachments/assets/e4b6095d-2f49-4a3f-9ff5-0f92c692147b" />

Gestión de clientes:
<img width="836" height="543" alt="image" src="https://github.com/user-attachments/assets/0381edc1-0cdb-4c56-8895-dd82bb462e98" />

Gestión de Cuentas de Ahorro:
<img width="786" height="493" alt="image" src="https://github.com/user-attachments/assets/c73ed970-87bc-4e41-9d3e-61710f0b2805" />

Gestión de transacciones:
<img width="786" height="493" alt="image" src="https://github.com/user-attachments/assets/0d780913-99e6-464e-9d18-c93d1a5633af" />

Gestión de Productos financieros:
<img width="806" height="493" alt="image" src="https://github.com/user-attachments/assets/266f816e-f666-42f5-a7e1-d632691d0515" />

Gestión de Asesores:
<img width="786" height="493" alt="image" src="https://github.com/user-attachments/assets/d720ed7b-6a87-4534-a591-4963292fbc17" />

Gestión de Contratos:
<img width="836" height="513" alt="image" src="https://github.com/user-attachments/assets/5489e309-192d-48cb-b862-9e64eac403ab" />

Gestión de Planes de Inversión:
<img width="886" height="533" alt="image" src="https://github.com/user-attachments/assets/9d2bff2f-4d8f-4f7b-be59-e25d239b9e4a" />


## 👤 Autor

**Dyron Rod James Torres Sánchez**
Estudiante de Ingeniería de Software con Inteligencia Artificial — SENATI
📧 dyrontorresanchez@gmail.com

## 📄 Licencia

Proyecto académico desarrollado con fines educativos para el curso *Programación para Desarrollo de Software with Oracle* (SENATI).
