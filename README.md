
# Pasitos Peludos

## Descripción del proyecto

Pasitos Peludos es una aplicación de escritorio destinada a la gestión de servicios de paseo de mascotas.

El sistema permite administrar clientes, mascotas, paseadores y reservas de paseos, facilitando la organización de los servicios y automatizando el cálculo de precios y descuentos.

## Información académica

- Estudiante: Catherine Ahumada Delgado
- Institución: Duoc UC
- Carrera: Analista Programador
- Asignatura: Desarrollo Orientado a Objetos
- Modalidad: Individual

## Tecnologías utilizadas

- Java
- JavaFX
- FXML
- MySQL
- Docker
- JDBC
- Maven
- IntelliJ IDEA
- Git y GitHub

## Funcionalidades del sistema

### Gestión de clientes

- Registrar clientes.
- Listar clientes.
- Actualizar información.
- Eliminar clientes.
- Validar teléfonos y correos electrónicos.

### Gestión de mascotas

- Registrar mascotas.
- Asociar mascotas a sus propietarios.
- Actualizar información.
- Eliminar mascotas.
- Validar los datos ingresados.

### Gestión de paseadores

- Registrar paseadores.
- Actualizar información.
- Administrar disponibilidad.
- Listar y eliminar paseadores.

### Gestión de paseos

- Registrar servicios de paseo.
- Seleccionar mascota y paseador.
- Seleccionar fecha, hora y duración.
- Seleccionar tipo de paseo.
- Calcular automáticamente el precio.
- Aplicar descuentos.
- Administrar el estado del servicio.
- Actualizar y eliminar paseos.

## Reglas de negocio

| Tipo de paseo | Precio por hora |
|---------------|-----------------|
| Individual   | $8.000 CLP      |
| Grupal       | $5.000 CLP      |

El precio se calcula proporcionalmente a la duración
del paseo en minutos.

El sistema permite aplicar un descuento del 10%
sobre el precio calculado.

## Programación orientada a objetos

El proyecto incorpora los siguientes conceptos:

- Encapsulamiento: atributos privados, getters y setters.
- Herencia: PaseoIndividual y PaseoGrupal heredan de ServicioPaseo.
- Abstracción: clase abstracta ServicioPaseo.
- Polimorfismo: cálculo de precios según el tipo de paseo.
- Interfaces: interfaz Descontable.
- Sobrescritura de métodos mediante @Override.
- Sobrecarga de constructores.
- Manejo de excepciones mediante try-catch.
- Colecciones mediante List y ArrayList.

## Base de datos

El sistema utiliza MySQL y contiene cuatro tablas:

- clientes
- mascotas
- paseadores
- paseos

Las tablas se relacionan mediante claves primarias
y claves foráneas.

El archivo schema.sql contiene la estructura
de la base de datos.

## Requisitos de instalación

- JDK compatible con el proyecto.
- IntelliJ IDEA.
- Maven.
- Docker Desktop.
- Git.

## Instrucciones de ejecución

### 1. Clonar el repositorio

git clone https://github.com/Cathy1605/Pasitos_Peludos_evaluacion_final.git

### 2. Configurar las variables de entorno

Crear un archivo .env en la carpeta principal
del proyecto con las siguientes variables:

MYSQL_ROOT_PASSWORD=TU_CONTRASENA_ROOT

MYSQL_PASSWORD=TU_CONTRASENA_USUARIO

Reemplazar los valores de ejemplo por contraseñas propias.

### 3. Iniciar la base de datos

Ejecutar en la terminal:

docker compose up -d

### 4. Configurar IntelliJ IDEA

Abrir el proyecto y cargar las dependencias de Maven.

Configurar la variable de entorno MYSQL_PASSWORD
en la configuración de ejecución de Java.

Debe coincidir con la contraseña del usuario de MySQL.

### 5. Ejecutar la aplicación

Ejecutar la clase principal de JavaFX desde IntelliJ IDEA.

## Seguridad

- Las contraseñas no se almacenan directamente
  en el código Java.
- Se utilizan variables de entorno.
- El archivo .env está excluido mediante .gitignore.
- Se utiliza PreparedStatement para las consultas SQL.
- Se utiliza un usuario de base de datos distinto de root.

## Control de versiones

El proyecto utiliza Git y GitHub para administrar
los cambios realizados durante el desarrollo.

## Autora

Catherine Ahumada Delgado

Duoc UC - Analista Programador

2026

---

Pasitos Peludos - Amor y confianza en cada paseo.
