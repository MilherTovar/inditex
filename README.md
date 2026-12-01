# Prueba técnica Inditex

## Documentación del problema

En la base de datos de comercio electrónico de la compañía disponemos de la tabla PRICES que refleja el precio final (pvp) y la tarifa que aplica a un producto de una cadena entre unas fechas determinadas. A continuación se muestra un ejemplo de la tabla con los campos relevantes:

### PRICES

| BRAND_ID | START_DATE          | END_DATE            | PRICE_LIST | PRODUCT_ID | PRIORITY | PRICE | CURR |
|---------:|---------------------|---------------------|-----------:|-----------:|---------:|------:|------|
| 1        | 2020-06-14 00:00:00 | 2020-12-31 23:59:59 | 1          | 35455      | 0        | 35.50 | EUR  |
| 1        | 2020-06-14 15:00:00 | 2020-06-14 18:30:00 | 2          | 35455      | 1        | 25.45 | EUR  |
| 1        | 2020-06-15 00:00:00 | 2020-06-15 11:00:00 | 3          | 35455      | 1        | 30.50 | EUR  |
| 1        | 2020-06-15 16:00:00 | 2020-12-31 23:59:59 | 4          | 35455      | 1        | 38.95 | EUR  |

Campos:

BRAND_ID: foreign key de la cadena del grupo (1 = ZARA).
START_DATE , END_DATE: rango de fechas en el que aplica el precio tarifa indicado.
PRICE_LIST: Identificador de la tarifa de precios aplicable.
PRODUCT_ID: Identificador código de producto.
PRIORITY: Desambiguador de aplicación de precios. Si dos tarifas coinciden en un rago de fechas se aplica la de mayor prioridad (mayor valor numérico).
PRICE: precio final de venta.
CURR: iso de la moneda.

Se pide:

Construir una aplicación/servicio en SpringBoot que provea una end point rest de consulta  tal que:

Acepte como parámetros de entrada: fecha de aplicación, identificador de producto, identificador de cadena.
Devuelva como datos de salida: identificador de producto, identificador de cadena, tarifa a aplicar, fechas de aplicación y precio final a aplicar.

Se debe utilizar una base de datos en memoria (tipo h2) e inicializar con los datos del ejemplo, (se pueden cambiar el nombre de los campos y añadir otros nuevos si se quiere, elegir el tipo de dato que se considere adecuado para los mismos).

Desarrollar unos test al endpoint rest que  validen las siguientes peticiones al servicio con los datos del ejemplo:

-          Test 1: petición a las 10:00 del día 14 del producto 35455   para la brand 1 (ZARA)
-          Test 2: petición a las 16:00 del día 14 del producto 35455   para la brand 1 (ZARA)
-          Test 3: petición a las 21:00 del día 14 del producto 35455   para la brand 1 (ZARA)
-          Test 4: petición a las 10:00 del día 15 del producto 35455   para la brand 1 (ZARA)
-          Test 5: petición a las 21:00 del día 16 del producto 35455   para la brand 1 (ZARA)


### Framework, versiones de maven y forma de realizar pruebas

La versión de Java es versión 21, se puede observar en el Pom, versión de SpringBoot 3.5.4
El proyecto se compilo con la versión de maven 3.9.9. Se adjunta carpeta con imagenes de los test unitarios solicitados,
también aparece cuando ejecuta el comando de mvn clean install.

Para el ingreso a la base de datos de memoria es a través de la siguiente Url

http://localhost:8080/h2-console

Se adjunta imagen de la forma de conectarse, el password es "password", se puede ver también en el archivo de
application.properties.

## QUE SE INCLUYE

Requisitos y ejecución: Java 21, versión de Maven usada y mvn spring-boot:run.
Base de datos: consola H2, URL JDBC jdbc:h2:mem:testdb, usuario sa, contraseña y carga de datos.
Uso del endpoint: GET /api/precio/busquedaPrecios, sus tres parámetros, ejemplo de petición y respuestas 200 y 204.
Pruebas: mvn test; para Cypress, primero levantar la aplicación y luego ejecutar npx cypress run. El package.json no define un script de Cypress y su npm test actual falla deliberadamente.
Arquitectura: En la capa de adpatador esta el in y el out, con respecto al in se presenta la entrada por medio de una petición Http y por medio de una entrada por boostrap
el adaptador de salida corresponde a la persistencia (entidades, mappers e interface de springdata).

Con respecto a application, esta los puertos de entrada y el servicio, con respecto a los puertos de entrada y de salida, están las interfaces a las diferentes capas, hacia la web y hacia
la base de datos sin saber lo que esta dentro de esas capas, y con respecto al servicio centra la l{ogica de negocio

La capa de domain representa los modelos usados en la infraestructura

Lo que se incluye es: 

- Contratos Http en OpenApiFirst
- Codigo completo: Arquitectura Hexagonal
- Pruebas Unitarias (En estas se hacen la del controllador, implementación de casos de uso y de infraestructura)
- Pruebas End2End con cypress (según la documentación)


La URL de prueba es esta

GET http://localhost:8080/api/precio/busquedaPrecios?fechaAplicacion=2020-06-14T16:00:00Z&cadenaId=1&productoId=35455

## Zonas horarias

Las fechas de la tabla PRICES se interpretan y almacenan en UTC. El parámetro
`fechaAplicacion` acepta cualquier offset ISO-8601 (por ejemplo `2020-06-14T16:00:00Z`
o `2020-06-14T18:00:00+02:00`) y se convierte a UTC antes de consultar. Las fechas de
vigencia de la respuesta se devuelven también en UTC.