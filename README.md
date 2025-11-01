# CustomerServiceHexa

Repositorio para la aplicación Customer Service (arquitectura hexagonal) — instrucciones para compilar, ejecutar y probar en local con Maven o desplegar con Docker Compose (MySQL).

Requisitos
---------
- Java 17
- Maven (se incluye wrapper `mvnw.cmd`, usarlo preferentemente)
- Docker y Docker Compose (para el despliegue con contenedores)

Estructura relevante
---------------------
- `pom.xml` — definición del proyecto y dependencias.
- `src/main/java` — código fuente.
- `src/main/resources/application.properties` — configuración local por defecto (H2).
- `src/main/resources/application-mysql.properties` — configuración para perfil `mysql` (usada por Docker Compose).
- `Dockerfile` — multi-stage build para crear imagen del servicio.
- `docker-compose.yml` — orquesta MySQL y la aplicación.

Compilar localmente (crear jar)
--------------------------------
Usar el wrapper de Maven incluido (Windows PowerShell):

```powershell
.\mvnw.cmd -DskipTests package
```

Al finalizar se genera: `target/customerservicehexa-0.0.1-SNAPSHOT.jar`.

Ejecutar con Maven (perfil H2 en memoria)
-----------------------------------------
La configuración por defecto usa H2 en memoria para desarrollo. Ejecutar con:

```powershell
.\mvnw.cmd -DskipTests spring-boot:run
```

La aplicación quedará disponible en `http://localhost:8080`.

Consola H2 (solo perfil H2)
---------------------------
Si está activa la configuración H2, la consola está en `http://localhost:8080/h2-console`.
Usa JDBC URL: `jdbc:h2:mem:customerdb`, usuario: `SA`, contraseña vacía.

Despliegue con Docker Compose (MySQL + app)
-------------------------------------------
Se incluye `docker-compose.yml` que levanta:
- `db` (MySQL 8.0)
- `app` (imagen construida desde el Dockerfile del proyecto)

Pasos (PowerShell):

```powershell
# (re)construir el jar localmente si no existe
.\mvnw.cmd -DskipTests package

# Construir imágenes y levantar servicios en segundo plano
docker compose build --no-cache
docker compose up -d

# Ver estado
docker compose ps

# Ver logs del app
docker compose logs -f app
```

Notas de configuración del `docker-compose.yml`
- El servicio `app` activa el perfil Spring `mysql` (variable `SPRING_PROFILES_ACTIVE=mysql`) y pasa la URL JDBC apuntando al servicio `db`.
- La contraseña root de MySQL está definida en `MYSQL_ROOT_PASSWORD` y la base de datos `customer` se crea automáticamente.

Conectar desde el host a MySQL
------------------------------
El contenedor `db` expone el puerto del host configurado en `docker-compose.yml` (por defecto `3307:3306`).
Conectar con cliente MySQL usando:

```powershell
# ejemplo con mysql client si está instalado en el host
mysql -h 127.0.0.1 -P 3307 -u root -p
# contraseña: UPTC2025 (según docker-compose)
```

Cambiar a MySQL en local sin Docker
-----------------------------------
Si prefieres usar una instalación MySQL local, actualiza `src/main/resources/application-mysql.properties` con los parámetros adecuados y ejecuta la app con el perfil `mysql`:

```powershell
.\mvnw.cmd -DskipTests spring-boot:run -Dspring-boot.run.profiles=mysql
```

Pruebas rápidas de endpoints
----------------------------
Suponiendo que la API expone recursos bajo `/customers` (controlador en `infrastructure/config/CustomerController`), ejemplos:

Crear cliente:
```powershell
curl -X POST http://localhost:8080/customers/addcustomer -H "Content-Type: application/json" -d '{"firstName":"Juan","lastName":"Perez","address":"Calle 1"}'
```

Obtener cliente por id:
```powershell
curl http://localhost:8080/customers/1
```

Listar todos:
```powershell
curl http://localhost:8080/customers/allcustomers
```

Actualizar cliente:
```powershell
curl -X PUT http://localhost:8080/customers/update/1 -H "Content-Type: application/json" -d '{"firstName":"Juan Updated","lastName":"Perez","address":"Calle 2"}'
```

Borrar cliente:
```powershell
curl -X DELETE http://localhost:8080/customers/delete/1
```

Resolución de problemas comunes
-------------------------------
- Error "Cannot load driver class: com.mysql.cj.jdbc.Driver":
  - Asegúrate de que `mysql-connector-java` está en `pom.xml` y ejecuta `mvnw package` para descargar dependencias.
- Error "Public Key Retrieval is not allowed":
  - En entornos de desarrollo añadimos `allowPublicKeyRetrieval=true` a la URL JDBC. En `docker-compose.yml` ya se configuró.
  - En producción, mejor usar autenticación segura o configurar usuario con `mysql_native_password`.
- Cambios en `pom.xml` no reflejados en el IDE: recargar el proyecto Maven en VS Code o ejecutar "Java: Clean the Java language server workspace".

Buenas prácticas
---------------
- No incluir credenciales en el control de versiones: usar `.env` o secretos del orquestador.
- Usar perfiles (`dev`, `mysql`, `prod`) para separar configuraciones.
- Crear un usuario de aplicación en MySQL distinto de `root` para la aplicación en entornos no-locales.

Contacto
--------
Para asistencia adicional o ajustes específicos del despliegue, proporciona los requerimientos del entorno (por ejemplo, puerto deseado, volumen host para datos, o credenciales/secret manager a usar).
