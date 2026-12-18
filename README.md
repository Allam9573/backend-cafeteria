# API REST Cafeteria
#### Esta es una API REST para una cafeteria, desarrollada en Spring Boot, usando Hibernate, JPA, y conexion a una base de datos MySQL. En la cual se pueden crear y administrar productos, categorias.
### Arquitectura de aplicacion
La aplicacion sigue una arquitectura de responsabilidades desacopladas:

* ### Modelos:
    -   Seran las clases o entidades que representaran las tablas de la base de datos.
* ### DTO's:
    -   Se usan DTO's para no exponer la arquitectura ni el modelo de la base de datos. Por cada entidad de usa un DTO Request para crear un recurso y otro DTO Response para enviar una respuesta al cliente, todo esto sin exponer los campos en la base de datos.
* ### Repositorios:
    -   Estos representaran nuestra capa de acceso a la base de datos, los cuales nos permiten crear un recurso, obtener el listado de los registros, entre otras operaciones.
* ### Servicios:
    -   Sera la capa que manejara nuestra logica de negocio, como crear una nueva categoria o producto.
* ### Controladores Rest:
    -   Seran los que interceptaran las peticiones HTTP de los clientes que lo requieran.
    
### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
* [Accessing data with MySQL](https://spring.io/guides/gs/accessing-data-mysql/)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

