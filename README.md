# VeterinaryBackendTest-
# 🐾 Veterinary Backend

API REST de un sistema de gestión para una veterinaria. Administra usuarios, productos, carritos de compra, pedidos, citas y sucursales, con autenticación mediante **JWT**.

Este repositorio es el **backend** del proyecto. Su interfaz web está en [VeterinaryFrontendTest](https://github.com/iisalr/VeterinaryFrontendTest).

## 🧰 Tecnologías

| Área | Tecnología |
|---|---|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.1.4 (Spring Web, Spring Security, Spring JDBC) |
| Base de datos | MySQL 8 |
| Autenticación | JWT (jjwt 0.11.5) + BCrypt |
| Build | Maven (empaquetado WAR) |

## 🏗️ Estructura

```
src/main
├── java
│   ├── Application.java
│   ├── configuration/   # Seguridad, filtro JWT, CORS, codificador de contraseñas
│   ├── controller/      # Endpoints REST
│   ├── service/         # Lógica de negocio y acceso a datos (JDBC)
│   └── scripts/         # Scripts SQL de las tablas
├── resources/           # application.properties
└── webapp/              # index.html
```

## 🗄️ Base de datos

Base de datos: `veterinaria_test_bd`

| Tabla | Contenido |
|---|---|
| `user_table` | Usuarios (correo, cédula, teléfono, rol, estado, contraseña cifrada) |
| `product_table` | Productos (nombre, precio, stock, marca, tipo, imagen, estado) |
| `shopping_cart_table` | Carritos de compra por usuario |
| `order_table` | Pedidos, sus productos, estado y fecha |
| `appointment_table` | Citas (usuario, mascota, fecha, tipo, estado, vacunas, sucursal) |
| `establishment_table` | Sucursales |
| `master_table` / `detail_table` | Catálogos de valores: roles, estados de usuario/pedido/cita/producto, tipos de producto y de cita, etc. |

Los roles de usuario son `CLIENT_USER` (cliente) y `ADMIN_USER` (administrador).

## 🔌 Endpoints principales

Prefijo base: `/api`

| Recurso | Ruta | Operaciones |
|---|---|---|
| Usuarios | `/users` | `createUser`, `updateUser`, `updatePassword`, `userById`, `userByMail`, `allUsers`, `usersBySearch`, `verifiedUser` |
| Productos | `/products` | `createProduct`, `updateProduct`, `productById`, `allProducts`, `productsBySearchAdmin`, `productsBySearchClient` |
| Carrito | `/shoppingcarts` | `createShoppingCart`, `updateShoppingCart`, `shoppingCartById`, `shoppingCartByUser`, `productsByShoppingCart` |
| Pedidos | `/orders` | `createOrder`, `updateOrder`, `ordersById`, `allOrders`, `ordersBySearchAdmin`, `ordersBySearchClient`, `productsByorder` |
| Citas | `/appointments` | `createAppointment`, `updateAppointment`, `appointmentById`, `allAppointments`, `adminAppointments`, `clientAppointments`, `appointmentsByUser`, `datesAppointmentsByEstablishment` |
| Sucursales | `/establishments` | `createEstablishment`, `updateEstablishment`, `establishmentById`, `allEstablishment`, `activeEstablishment`, `establishmentBySearchAdmin` |
| Catálogos | `/masters`, `/details` | Consulta de maestros y detalles |

### Seguridad

- **Públicos:** `users/createUser`, `users/verifiedUser`, `users/updatePassword`, `users/userByMail` y `products/productsBySearchClient`.
- **Con token JWT:** el resto de los recursos (`Authorization: Bearer <token>`).

## ✅ Requisitos

- JDK 17
- Maven 3.8+
- MySQL 8
- Tomcat 10.1+ (para desplegar el WAR)
- La librería compartida de modelos **`VeterinaryModelTest` 1.0** instalada en tu repositorio Maven local (`~/.m2`). No está incluida en este repositorio.

## ⚙️ Configuración

1. Crea la base de datos ejecutando los scripts de `src/main/java/scripts/`. Corre primero `master`, luego `detail` y `user`, y después el resto, porque hay llaves foráneas entre tablas.

2. Edita `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/veterinaria_test_bd
spring.datasource.username=<usuario>
spring.datasource.password=<contraseña>

jwt.secret=<clave_secreta_larga>

cors.allowed-origins=<origen_del_frontend>
```

## 🚀 Ejecución

```bash
# 1. Clonar
git clone https://github.com/iisalr/VeterinaryBackendTest.git
cd VeterinaryBackendTest

# 2. Compilar y generar el WAR
mvn clean package

# 3. Desplegar target/VeterinaryBackendTest-1.0-SNAPSHOT.war en Tomcat
```

La API queda disponible en:

```
http://localhost:8080/VeterinaryBackendTest/api
```

Luego levanta el [frontend](https://github.com/iisalr/VeterinaryFrontendTest).

## 🔗 Proyecto completo

| Repositorio | Rol |
|---|---|
| [VeterinaryFrontendTest](https://github.com/iisalr/VeterinaryFrontendTest) | Interfaz web |
| [VeterinaryBackendTest](https://github.com/iisalr/VeterinaryBackendTest) | API REST + base de datos MySQL (este repo) |
