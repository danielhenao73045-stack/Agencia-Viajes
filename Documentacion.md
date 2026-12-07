# Documentación técnica — Agencia de Viajes

> Estado documentado a partir de la rama `master` del repositorio `danielhenao73045-stack/Agencia-Viajes`.

## 1. Propósito y alcance

**Agencia de Viajes** es una aplicación de consola desarrollada en Java que administra una agencia turística y sus operaciones principales:

- usuarios: clientes y guías;
- destinos: municipios y actividades turísticas;
- infraestructura: hoteles, habitaciones y vehículos;
- transporte: aerolíneas, aeronaves, carros, trayectos y servicios;
- comercialización: planes turísticos y planes contratados;
- viajes: participantes, itinerarios, reservas y reportes.

El proyecto no utiliza una arquitectura web ni una base de datos externa. Toda la aplicación se ejecuta desde `src/Main.java`, conserva los objetos en memoria durante la sesión y los persiste al finalizar en archivos locales.

## 2. Estado actual del proyecto

| Aspecto | Estado actual |
|---|---|
| Lenguaje principal | Java |
| Interfaz | Consola con menús interactivos `Scanner` |
| Configuración | Módulo IntelliJ IDEA (`AgenciaViajes.iml`) |
| Dependencias | Gson 2.3.1 incluida localmente |
| Persistencia | Binaria (`agencia.dat`) y JSON (`agencia.json`) |
| Rama principal | `master` |
| Descripción del repositorio | Sin descripción configurada |
| Licencia | Sin licencia declarada |
| README | No existe en la raíz |
| Maven/Gradle | No existe configuración de construcción |
| Pruebas automatizadas | No hay estructura de tests configurada |
| Visibilidad | Privado |

El repositorio contiene datos de ejemplo en `agencia.json`. El archivo `agencia.dat` no forma parte de la versión actual alojada en GitHub y se genera al ejecutar la aplicación.

## 3. Tecnologías y ejecución

### Tecnologías utilizadas

- Java estándar.
- `java.util.LinkedList` como estructura principal de colecciones.
- `java.time.LocalDateTime` para fechas y horarios.
- Java Serialization para persistencia binaria.
- Gson 2.3.1 para persistencia JSON.
- IntelliJ IDEA como entorno previsto.

### Dependencia Gson

La clase `AlmacenamientoJSON` utiliza las clases de `com.google.gson`. El módulo IntelliJ declara el archivo:

```text
Libs/gson-2.3.1.jar
```

como biblioteca de proyecto. No existe un gestor de dependencias como Maven o Gradle.

### Ejecución desde IntelliJ

1. Abrir la carpeta del repositorio como proyecto.
2. Conservar `src` como carpeta de fuentes.
3. Añadir `Libs/gson-2.3.1.jar` al classpath si IntelliJ no lo reconoce automáticamente.
4. Ejecutar `src/Main.java`.

El proyecto debe ejecutarse desde el directorio que contiene `agencia.dat` y `agencia.json`, porque los archivos se buscan con rutas relativas.

### Ejecución alternativa por consola

Si el JAR está instalado localmente, el proyecto puede compilarse desde la raíz con una estructura equivalente a:

```bash
javac -cp "Libs/gson-2.3.1.jar" -d out $(find src -name "*.java")
java -cp "out:Libs/gson-2.3.1.jar" Main
```

La sintaxis puede variar según el sistema operativo y el método utilizado para enumerar los archivos Java.

## 4. Organización del repositorio

```text
Agencia-Viajes/
├── src/
│   ├── Main.java
│   ├── Interfaces/
│   │   ├── Agendable.java
│   │   └── Facturable.java
│   ├── Modelos/
│   │   ├── Agencia.java
│   │   ├── Usuario.java
│   │   ├── Cliente.java
│   │   ├── Guia.java
│   │   └── ...
│   ├── Persistencia/
│   │   ├── Almacenamiento.java
│   │   ├── AlmacenamientoBinario.java
│   │   └── AlmacenamientoJSON.java
│   └── Vistas/
│       ├── VistaAgencia.java
│       ├── VistaUsuario.java
│       ├── VistaHotel.java
│       ├── VistaTransporte.java
│       ├── VistaPlan.java
│       ├── VistaViaje.java
│       └── VistaReportes.java
├── Libs/
│   └── gson-2.3.1.jar
├── .idea/
├── .gitignore
├── AgenciaViajes.iml
├── agencia.json
└── Documentacion.md
```

## 5. Arranque y flujo de ejecución

`Main` sigue este proceso:

1. crea los almacenamientos binario y JSON;
2. si existe `agencia.dat`, intenta cargar la agencia desde ese archivo;
3. si falla la carga binaria, intenta `agencia.json`;
4. si no existe una carga válida, solicita al usuario el identificador y nombre de una nueva agencia;
5. crea `VistaAgencia` y muestra el menú principal;
6. al terminar el menú intenta guardar los cambios primero en binario y después en JSON.

```text
agencia.dat
    ↓ si no existe o no puede cargarse
agencia.json
    ↓ si no existe o no puede cargarse
crear una Agencia nueva
```

Al iniciar se muestra:

```text
Bienvenido a <nombre de la agencia>
```

Todos los módulos reciben la misma instancia de `Agencia`, de modo que las vistas modifican un único objeto agregado.

## 6. Arquitectura general

La aplicación está organizada en tres capas lógicas:

- `Modelos`: entidades, relaciones y operaciones de dominio;
- `Vistas`: entrada por consola y menús;
- `Persistencia`: serialización binaria y transformación a JSON.

Las clases de `Modelos` contienen tanto datos como operaciones de asociación y eliminación. Las vistas conocen directamente a los modelos y actualizan sus colecciones mediante métodos públicos.

## 7. Clase raíz: `Agencia`

`Agencia` implementa `Serializable` y representa el objeto agregado principal. También contiene `serialVersionUID = -7999101915163033341L`.

Administra las siguientes colecciones:

| Colección | Contenido |
|---|---|
| `misUsuarios` | clientes y guías |
| `misHoteles` | hoteles registrados |
| `misPlanes` | planes turísticos |
| `misAerolineas` | aerolíneas |
| `misMunicipios` | municipios |
| `misTrayectos` | rutas entre municipios |
| `misServiciosTransporte` | servicios disponibles |
| `misActividades` | actividades turísticas |
| `misViajes` | viajes contratados |

Para cada colección dispone normalmente de:

- un método para agregar;
- un método para buscar por identificador;
- métodos de actualización o eliminación, cuando corresponde.

La clase también elimina referencias cruzadas. Por ejemplo, al borrar un viaje limpia participantes, itinerarios y planes contratados asociados.

### Reconstrucción de relaciones

`reconstruirReferencias()` restaura las relaciones entre objetos después de cargar datos desde disco. Inicializa listas que hayan llegado como `null` y vuelve a vincular entidades como:

- hoteles con municipios;
- habitaciones y carros con hoteles;
- aeronaves con aerolíneas;
- trayectos con municipios;
- servicios con trayecto y vehículo;
- planes con actividades;
- usuarios con participantes y asignaciones;
- viajes con participantes, tramos y planes contratados;
- reservas con habitación e itinerario.

Este proceso evita que el grafo quede desconectado después de deserializar datos.

## 8. Usuarios y participantes

### Jerarquía de usuarios

```text
Usuario
├── Cliente
└── Guia
```

`Usuario` es abstracta y almacena:

- `id`;
- `nombre`;
- `telefono`;
- `correo`.

### `Cliente`

Representa a una persona que puede participar en uno o varios viajes. Contiene una lista de `Participante`.

### `Guia`

Representa a un profesional turístico. Contiene:

- especialidad;
- idiomas;
- asignaciones de recorrido.

### `Participante`

Une un cliente con un viaje. Contiene:

- identificador;
- rol, como `Titular` o `Acompañante`;
- referencia al cliente;
- referencia al viaje.

Al crear un viaje se crea inicialmente un participante titular. Después pueden agregarse participantes adicionales.

## 9. Municipios y hoteles

### `Municipio`

Contiene:

- identificador;
- nombre;
- departamento;
- hoteles;
- actividades turísticas;
- municipios relacionados;
- trayectos.

### `Hotel`

Contiene:

- identificador;
- nombre;
- dirección;
- estrellas;
- municipio;
- habitaciones;
- carros disponibles.

### `Habitacion`

Contiene:

- identificador;
- número;
- capacidad;
- tipo;
- precio por noche;
- hotel;
- reservas.

### `ReservaHabitacion`

Asocia una habitación con un tramo de viaje. Guarda:

- costo;
- fecha de entrada;
- fecha de salida;
- habitación;
- itinerario de transporte.

Implementa `Agendable` y `Facturable`.

## 10. Transporte

### Jerarquía de vehículos

```text
Vehiculo
├── Aeronave
└── Carro
```

`Vehiculo` contiene:

- identificador;
- placa;
- capacidad;
- servicios de transporte.

También declara:

- `getTipoTransporte()`;
- `getEmpresaProveedora()`.

- `Aeronave` devuelve `Aereo` y el nombre de su aerolínea.
- `Carro` devuelve `Terrestre` y el nombre de su hotel.

### `Aerolinea`

Contiene:

- identificador;
- nombre;
- aeronaves.

Permite agregar, buscar y eliminar aeronaves manteniendo la referencia de cada aeronave hacia su aerolínea.

### `Trayecto`

Representa una ruta entre municipios. Contiene:

- identificador;
- distancia;
- municipio origen;
- municipio destino;
- servicios de transporte;
- itinerarios que lo utilizan.

### `ServicioTransporte`

Representa una prestación real de transporte. Contiene:

- identificador;
- fecha de inicio;
- fecha de fin;
- costo;
- vehículo;
- trayecto;
- itinerarios asociados.

Implementa `Agendable` y `Facturable`.

### `ItinerarioTransporte`

Es el tramo concreto dentro de un viaje. Contiene:

- identificador;
- orden;
- viaje;
- trayecto;
- servicio de transporte;
- reservas de habitaciones.

## 11. Actividades y planes

### `ActividadTuristica`

Contiene:

- identificador;
- nombre;
- descripción;
- municipio;
- asociaciones con planes;
- asignaciones de guías.

### `Plan`

Contiene:

- identificador;
- nombre;
- indicador de personalización;
- actividades incluidas;
- contrataciones realizadas.

### `PlanActividad`

Relaciona un plan con una actividad y contiene:

- orden;
- fecha;
- hora programada;
- plan;
- actividad turística.

### `PlanContratado`

Relaciona un plan con un viaje. Contiene:

- costo;
- fecha de contratación;
- viaje;
- plan.

### `AsignacionTour`

Relaciona un guía con una actividad. Contiene:

- fecha;
- horario;
- guía;
- actividad.

## 12. Viajes

`Viaje` representa una contratación realizada por uno o varios participantes. Contiene:

- identificador;
- fecha de inicio;
- fecha de fin;
- itinerarios de transporte;
- participantes;
- planes contratados.

Implementa `Agendable` y `Facturable`.

La creación sigue este flujo:

1. se solicita el identificador de un cliente existente;
2. se solicitan las fechas inicial y final;
3. se crea el viaje;
4. se crea un participante con rol `Titular`;
5. se enlazan el viaje, el participante y el cliente;
6. posteriormente pueden agregarse tramos, reservas y planes.

## 13. Interfaces

### `Agendable`

Define:

```java
LocalDateTime getFechaInicio();
LocalDateTime getFechaFin();
boolean seCruzaCon(Agendable otro);
```

`seCruzaCon()` utiliza la condición estándar de intersección:

```java
inicioA.isBefore(finB) && inicioB.isBefore(finA)
```

La implementación devuelve `false` si alguno de los intervalos es `null`.

Está implementada por:

- `Viaje`;
- `ServicioTransporte`;
- `ReservaHabitacion`.

### `Facturable`

Define:

```java
double calcularCosto();
```

Está implementada por:

- `Viaje`;
- `ServicioTransporte`;
- `ReservaHabitacion`;
- `PlanContratado`.

## 14. Vistas de consola

Todas las vistas reciben la instancia de `Agencia` y usan `Scanner` para leer números y cadenas.

### `VistaAgencia`

Contiene el menú principal:

1. destinos, trayectos y transporte;
2. hoteles;
3. usuarios;
4. planes y actividades;
5. viajes;
6. reportes;
7. salir.

### `VistaUsuario`

Permite:

- listar usuarios;
- buscar por ID;
- crear clientes;
- crear guías;
- actualizar datos;
- eliminar usuarios y sus referencias.

### `VistaHotel`

Permite administrar hoteles, habitaciones y carros. Las habitaciones y carros creados quedan vinculados a su hotel.

### `VistaTransporte`

Permite administrar:

- municipios;
- aerolíneas;
- aeronaves;
- trayectos;
- servicios de transporte.

### `VistaPlan`

Permite administrar:

- actividades turísticas;
- planes;
- actividades dentro de planes;
- asignaciones de guías.

### `VistaViaje`

Permite administrar:

- viajes;
- participantes;
- tramos o itinerarios;
- reservas de habitaciones;
- planes contratados.

### `VistaReportes`

Implementa doce consultas estadísticas sobre los datos almacenados en `Agencia`.

## 15. Reportes disponibles

| Método | Resultado |
|---|---|
| `reporte1()` | Promedio de actividades por plan en viajes con transporte aéreo y terrestre |
| `reporte2(idAerolinea)` | Costo mínimo de transporte aéreo de una aerolínea |
| `reporte3(nombreActividad)` | Cantidad de viajes con una actividad y carro del hotel con menos habitaciones |
| `reporte4(idCliente)` | Suma de costos aéreos de los viajes de un cliente |
| `reporte5()` | Hoteles usados en viajes que contienen planes con al menos tres actividades |
| `reporte6()` | Promedio de trayectos en viajes de clientes con más de un viaje |
| `reporte7()` | Máximo de actividades en planes contratados por viajes terrestres |
| `reporte8(idAerolinea, idMunicipio)` | Clientes que cumplen las condiciones aérea y municipal |
| `reporte9(idViaje)` | Costo total de transporte de un viaje |
| `reporte10(nombreActividad)` | Planes con una actividad contratados por clientes frecuentes |
| `reporte11()` | Reservas totales divididas entre hoteles distintos en viajes mixtos |
| `reporte12()` | Cantidad de carros distintos usados por el cliente con más viajes |

Los reportes utilizan recorridos directos sobre las listas y referencias de los objetos. No se usa una base de datos ni consultas SQL.

## 16. Persistencia binaria

`AlmacenamientoBinario` implementa `Almacenamiento` con `ObjectOutputStream` y `ObjectInputStream`.

Archivo utilizado:

```text
agencia.dat
```

Proceso de guardado:

1. escribe en `agencia.dat.tmp`;
2. elimina el temporal si ocurre un error;
3. reemplaza `agencia.dat`.

Proceso de carga:

1. abre `agencia.dat`;
2. deserializa el objeto raíz;
3. verifica que sea una instancia de `Agencia`;
4. ejecuta `reconstruirReferencias()`.

## 17. Persistencia JSON

`AlmacenamientoJSON` utiliza Gson y trabaja con `agencia.json`.

El archivo actual contiene datos de ejemplo de:

- usuarios;
- hoteles;
- habitaciones;
- vehículos;
- aerolíneas;
- municipios;
- trayectos;
- servicios;
- actividades;
- planes;
- viajes;
- participantes;
- reservas.

El guardado escribe primero:

```text
agencia.json.tmp
```

Después reemplaza:

```text
agencia.json
```

La implementación incluye dos modos:

### Formato propio con referencias

Puede contener:

```json
{
  "formato": "lista-objetos-v1",
  "raiz": 1,
  "objetos": []
}
```

Cada elemento identifica:

- `id`;
- `tipo`;
- `campos`.

Las relaciones se representan mediante referencias como:

```json
{"ref": 12}
```

El cargador instancia objetos mediante reflexión, asigna campos y reconstruye el grafo.

### Formato JSON simple

`agencia.json` actual puede ser cargado mediante Gson simple. Se usan adaptadores especiales para:

- `LocalDateTime`;
- `Usuario`;
- `Vehiculo`.

El adaptador de usuario distingue guías y clientes según sus campos. El adaptador de vehículo distingue carros y aeronaves.

## 18. Datos de ejemplo incluidos

El JSON actual contiene una agencia identificada como `Agencia JD`, además de entidades de prueba como:

- clientes y guías;
- municipios como Bogotá, Manizales, Pereira y otros;
- hoteles como Dmorgan, Termales y Casa Cafetera;
- aerolíneas Avianca y Latam;
- vehículos terrestres y aeronaves;
- planes y actividades turísticas;
- viajes con participantes, tramos y reservas.

Estos datos sirven como estado inicial o persistencia demostrativa. La aplicación puede modificarlos desde los menús y volver a guardar el estado.

## 19. Limitaciones conocidas

### Cálculos incompletos

Las implementaciones actuales de `calcularCosto()` en las clases facturables pueden retornar cero. Los reportes que calculan valores monetarios suelen sumar directamente atributos `getCosto()` o servicios asociados.

Las clases implicadas son:

- `Viaje`;
- `ServicioTransporte`;
- `ReservaHabitacion`;
- `PlanContratado`.

### Fechas de reservas

`ReservaHabitacion.getFechaInicio()` y `ReservaHabitacion.getFechaFin()` deben devolver las fechas reales de entrada y salida para que la interfaz `Agendable` detecte correctamente los solapamientos.

### Persistencia JSON por reflexión

El formato propio crea objetos buscando constructores vacíos. Si una clase no declara un constructor accesible sin parámetros, la carga puede lanzar `NoSuchMethodException`.

También conviene validar cómo se asignan tipos diferentes a colecciones y referencias circulares.

### Validaciones

Actualmente se pueden mejorar las validaciones de:

- IDs duplicados;
- fechas iniciales posteriores a fechas finales;
- precios y costos negativos;
- disponibilidad de habitaciones;
- disponibilidad de vehículos;
- eliminación de entidades relacionadas;
- entradas vacías o formato incorrecto;
- valores introducidos con tipos inesperados.

### Organización del código

Las vistas contienen entrada por consola, presentación, búsqueda, creación y modificación de modelos. No existe una capa de servicios ni un repositorio independiente.

Esto hace que agregar una interfaz gráfica o reemplazar la persistencia requiera modificar varias clases relacionadas.

### Construcción y pruebas

El proyecto no contiene:

- Maven o Gradle;
- JUnit u otra biblioteca de pruebas;
- scripts de ejecución;
- CI/CD;
- configuración Docker;
- documentación en `README.md`.

### Seguridad y compatibilidad

- No hay control de permisos o autenticación.
- Los datos se almacenan en texto plano en `agencia.json`.
- El binario puede ser sensible a cambios de versión de las clases.
- La dependencia Gson está enlazada manualmente como JAR local.
- No existe una licencia declarada.

## 20. Mejoras recomendadas

1. Añadir Maven o Gradle con Gson como dependencia declarada.
2. Crear `README.md` con ejecución y requisitos.
3. Incorporar JUnit y pruebas unitarias para modelos y reportes.
4. Implementar correctamente los costos de todas las clases facturables.
5. Corregir las fechas de inicio y fin de `ReservaHabitacion`.
6. Separar entrada/salida de la lógica de negocio mediante servicios.
7. Agregar constructor vacío seguro o factorías para la carga JSON.
8. Centralizar validaciones y manejo de errores.
9. Validar relaciones antes de eliminar entidades.
10. Añadir un contrato estable para el formato JSON.
11. Establecer una licencia de uso.
12. Utilizar paquetes Java con nombres convencionales en minúscula.
13. Agregar un identificador único a todas las entidades persistidas.
14. Preparar un modo de ejecución reproducible desde cualquier directorio.

## 21. Glosario

| Término | Significado |
|---|---|
| Agencia | Contenedor principal de usuarios, destinos, transporte, planes y viajes |
| Cliente | Usuario que participa en viajes |
| Guía | Usuario especializado en acompañar actividades |
| Participante | Relación entre un cliente y un viaje |
| Municipio | Destino geográfico asociado a hoteles y actividades |
| Trayecto | Ruta entre dos municipios |
| Servicio de transporte | Transporte disponible para una ruta y un período |
| Itinerario | Tramo concreto dentro de un viaje |
| Reserva | Asignación de una habitación a un tramo |
| Plan | Conjunto organizado de actividades |
| Plan contratado | Plan incluido en un viaje |
| Viaje | Contratación que agrupa participantes, tramos y planes |
| Agendable | Contrato para objetos con intervalo de fechas |
| Facturable | Contrato para objetos que pueden calcular un costo |

## 22. Resumen ejecutivo

El proyecto actual es una aplicación Java de consola con modelo de dominio completo, persistencia local dual y doce reportes. Está diseñado como un ejercicio funcional de relaciones entre objetos, herencia, polimorfismo, serialización y manejo de colecciones.

Su principal fortaleza es la representación detallada del proceso turístico: usuarios, destinos, hoteles, transporte, planes y viajes. Sus principales pendientes son la construcción automática, las pruebas, las validaciones, los cálculos facturables y la simplificación de la persistencia JSON.