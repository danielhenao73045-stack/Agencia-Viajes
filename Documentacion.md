*/
# Documentación técnica — Agencia de Viajes

## 1. Propósito y alcance

Aplicación de consola escrita en Java para administrar una agencia de viajes: usuarios, hoteles, destinos, transporte, actividades, planes, viajes, participantes y reservas.

Los datos se mantienen en memoria y se guardan al salir en:

- `agencia.dat`: persistencia binaria mediante serialización Java.
- `agencia.json`: persistencia alternativa mediante Gson.

No existe un README ni Maven/Gradle en la raíz. El proyecto es un módulo de IntelliJ configurado en `AgenciaViajes.iml` y utiliza `Libs/gson-2.3.1.jar`.

## 2. Organización del proyecto

```text
src/
  Main.java
  Interfaces/
    Agendable.java
    Facturable.java
  Modelos/
  Persistencia/
  Vistas/
Libs/
  gson-2.3.1.jar
AgenciaViajes.iml
agencia.dat
agencia.json
```

### Flujo general

1. `Main` intenta cargar primero `agencia.dat`.
2. Si falla, intenta cargar `agencia.json`.
3. Si no existe una agencia válida, solicita el identificador y nombre.
4. Crea `VistaAgencia` y abre el menú principal.
5. Las vistas modifican la misma instancia de `Agencia`.
6. Al salir se intenta guardar en ambos formatos.

## 3. Punto de entrada

### `Main.java`

Define el método `main`.

Funciones principales:

- Crea instancias de `AlmacenamientoBinario` y `AlmacenamientoJSON`.
- Intenta recuperar el objeto raíz `Agencia`.
- Permite crear una agencia nueva si no existen datos.
- Abre `VistaAgencia.menu()`.
- Guarda nuevamente los datos al finalizar.

La carga sigue esta prioridad:

```text
agencia.dat -> agencia.json -> crear agencia nueva
```

El usuario recibe un mensaje si falla la carga del archivo binario y se intentará continuar con JSON.

## 4. Modelo de dominio

### `Agencia`

Es el objeto agregado principal. Contiene:

- `LinkedList<Usuario> misUsuarios`
- `LinkedList<Hotel> misHoteles`
- `LinkedList<Plan> misPlanes`
- `LinkedList<Aerolinea> misAerolineas`
- `LinkedList<Municipio> misMunicipios`
- `LinkedList<Trayecto> misTrayectos`
- `LinkedList<ServicioTransporte> misServiciosTransporte`
- `LinkedList<ActividadTuristica> misActividades`
- `LinkedList<Viaje> misViajes`

Para cada colección implementa métodos similares:

- `agregar...`
- `buscar...`
- eliminación específica, cuando corresponde

Las búsquedas recorren una lista y comparan el identificador.

### `Agencia.reconstruirReferencias()`

Después de cargar datos binarios o JSON se vuelve a enlazar el grafo de objetos.

Inicializa colecciones nulas y restablece relaciones como:

- Hotel → Municipio
- Habitaciones y carros → Hotel
- Aeronaves → Aerolínea
- Trayectos → Municipios
- Servicios → Trayecto y vehículo
- Planes, actividades y contrataciones
- Usuarios, clientes, guías y viajes
- Participantes, tramos y reservas

Esto permite que las referencias circulares guardadas recuperen los objetos reales de las listas principales.

## 5. Usuarios

### `Usuario`

Clase abstracta serializable con:

- `id`
- `nombre`
- `telefono`
- `correo`

```java
public abstract class Usuario implements Serializable{}
```

### `Cliente`

Hereda de `Usuario` y contiene:

```java
LinkedList<Participante> misParticipantes;
```

Representa a una persona que participa en uno o varios viajes.

### `Guia`

Hereda de `Usuario` y contiene:

- `especialidad`
- `idiomas`
- `LinkedList<AsignacionTour> misAsignaciones`

Representa a un guía asignado a actividades turísticas.

### `Participante`

Relaciona un cliente con un viaje.

Atributos:

- `id`
- `rol`
- `Cliente miCliente`
- `Viaje miViaje`

El viaje se crea inicialmente con un participante identificado como `"Titular"`.

## 6. Municipios y hoteles

### `Municipio`

Contiene:

- `id`
- `nombre`
- `departamento`
- hoteles
- actividades turísticas
- municipios relacionados
- trayectos

### `Hotel`

Contiene:

- `id`
- `nombre`
- `direccion`
- `estrellas`
- municipio
- habitaciones
- carros

Métodos importantes:

- `agregarHabitacion`
- `buscarHabitacion`
- `eliminarHabitacion`
- `agregarCarro`
- `buscarCarro`
- `eliminarCarro`

### `Habitacion`

Contiene:

- `id`
- `numero`
- `capacidad`
- `tipo`
- `precioNoche`
- hotel
- reservas

### `ReservaHabitacion`

Asocia una habitación con un tramo de transporte.

Contiene:

- costo
- fecha de entrada
- fecha de salida
- tramo asociado
- habitación asociada

Implementa:

- `Agendable`
- `Facturable`

Actualmente `getFechaInicio()` y `getFechaFin()` retornan `null`. Deberían devolver las fechas de entrada y salida para que la detección de solapamientos funcione correctamente.

## 7. Transporte

### `Vehiculo`

Clase abstracta con:

- `id`
- `placa`
- `capacidad`
- servicios asociados

Declara:

```java
public abstract String getTipoTransporte();
public abstract String getEmpresaProveedora();
```

### `Aeronave`

Hereda de `Vehiculo`.

Atributos:

- `modelo`
- aerolínea asociada

Implementaciones:

- `getTipoTransporte()` → `"Aereo"`
- `getEmpresaProveedora()` → nombre de la aerolínea

### `Carro`

Hereda de `Vehiculo`.

Atributos:

- `marca`
- `modelo`
- hotel asociado

Implementaciones:

- `getTipoTransporte()` → `"Terrestre"`
- `getEmpresaProveedora()` → nombre del hotel

### `Aerolinea`

Contiene:

- `id`
- `nombre`
- lista de aeronaves

Métodos:

- `agregarAeronave`
- `buscarAeronave`
- `eliminarAeronave`

### `Trayecto`

Representa una ruta entre dos municipios.

Contiene:

- `id`
- `distanciaKm`
- municipio origen
- municipio destino
- servicios de transporte
- itinerarios

### `ServicioTransporte`

Representa la prestación de transporte.

Contiene:

- `id`
- fecha inicio
- fecha fin
- costo
- vehículo
- trayecto
- itinerarios relacionados

Implementa `Agendable` y `Facturable`.

Su costo no se calcula mediante `calcularCosto()`; se obtiene actualmente con `getCosto()`.

### `ItinerarioTransporte`

Representa el tramo concreto de un viaje.

Contiene:

- `id`
- `orden`
- viaje
- trayecto
- servicio de transporte
- reservas de habitaciones

## 8. Actividades y planes

### `ActividadTuristica`

Contiene:

- `id`
- `nombre`
- `descripcion`
- municipio
- asociaciones con planes
- asignaciones de guías

### `Plan`

Contiene:

- `id`
- `nombre`
- `personalizado`
- actividades incluidas
- planes contratados

### `PlanActividad`

Es una asociación entre un plan y una actividad.

Contiene:

- `orden`
- `fecha`
- `horaProgramada`
- plan
- actividad turística

### `PlanContratado`

Asocia un plan con un viaje.

Contiene:

- costo
- fecha de contratación
- viaje
- plan

Implementa `Facturable`, pero actualmente `calcularCosto()` retorna cero.

### `AsignacionTour`

Relaciona una actividad con un guía.

Contiene:

- fecha
- horario
- guía
- actividad

## 9. Viajes

### `Viaje`

Representa un viaje contratado.

Contiene:

- `id`
- fecha inicio
- fecha fin
- itinerarios de transporte
- participantes
- planes contratados

Implementa:

- `Agendable`
- `Facturable`

Actualmente delega la detección de cruces a `Agendable` y `calcularCosto()` retorna cero.

Para crear un viaje:

1. Se solicita el ID de un cliente existente.
2. Se solicitan las fechas.
3. Se crea el objeto `Viaje`.
4. Se crea un participante con rol `"Titular"`.
5. Se enlaza el participante con el viaje y el cliente.

## 10. Interfaces y polimorfismo

### `Agendable`

```java
public interface Agendable {
    LocalDateTime getFechaInicio();
    LocalDateTime getFechaFin();

    default boolean seCruzaCon(Agendable otro) {
        if (otro == null || getFechaInicio() == null || getFechaFin() == null
                || otro.getFechaInicio() == null || otro.getFechaFin() == null) {
            return false;
        }

        return getFechaInicio().isBefore(otro.getFechaFin())
                && otro.getFechaInicio().isBefore(getFechaFin());
    }
}
```

Detecta intervalos que se solapan.

Dos intervalos que se toquen exactamente en el extremo no se consideran superpuestos.

Implementado por:

- `Viaje`
- `ServicioTransporte`
- `ReservaHabitacion`

### `Facturable`

```java
public interface Facturable {
    double calcularCosto();
}
```

Implementado por:

- `Viaje`
- `ServicioTransporte`
- `ReservaHabitacion`
- `PlanContratado`

En el código actual todos retornan cero. Los reportes calculan directamente a partir de atributos `getCosto()`.

## 11. Polimorfismo

### Usuario

Una variable puede ser:

```java
Usuario usuario = new Cliente();
Usuario usuario = new Guia();
```

La colección es `LinkedList<Usuario>`, pero almacena diferentes subtipos.

El código usa `instanceof` para distinguirlos:

```java
// if (usuario instanceof Cliente) {}
// if (usuario instanceof Guia) {}
```

Esto permite ejecutar comportamiento específico sin duplicar toda la colección.

### Vehículo

Una referencia tipo `Vehiculo` puede contener:

- `Aeronave`
- `Carro`

Cuando se llama:

```java
// vehiculo.getTipoTransporte();
```

Java ejecuta la implementación correspondiente a la clase real.

Ejemplos:

- `Aeronave` → `"Aereo"`
- `Carro` → `"Terrestre"`

Lo mismo ocurre con `getEmpresaProveedora()`:

- Aeronave: nombre de la aerolínea.
- Carro: nombre del hotel.

Los reportes usan el tipo real para identificar qué transporte se utilizó.

## 12. Vistas

Las vistas utilizan `Scanner` y menús mediante números.

Todas reciben la misma instancia de `Agencia`.

### `VistaAgencia`

Menú principal:

1. Destinos, trayectos y transporte.
2. Hoteles.
3. Usuarios.
4. Planes y actividades.
5. Viajes.
6. Reportes.

### `VistaUsuario`

Permite:

- listar usuarios;
- buscar por ID;
- crear clientes o guías;
- actualizar nombres;
- eliminar usuarios.

### `VistaHotel`

Permite administrar hoteles.

Además incluye submenús para:

- habitaciones;
- carros.

Al crear habitaciones o carros establece las referencias hacia el hotel.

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
- actividades dentro de los planes;
- asignaciones de guías.

### `VistaViaje`

Permite administrar:

- viajes;
- participantes;
- tramos;
- reservas;
- planes contratados.

### `VistaReportes`

Contiene doce consultas calculadas sobre las colecciones del objeto `Agencia`.

## 13. Codificación de los reportes

Los reportes están implementados en `VistaReportes`.

### Función auxiliar `tieneAereoYTerrestre`

Recorre los itinerarios de un viaje.

Registra:

- `aereo = true` si encuentra una `Aeronave`.
- `terrestre = true` si encuentra un `Carro`.

Devuelve verdadero solamente si encuentra ambos tipos.

### Función auxiliar `viajesDeCliente`

Recorre todos los viajes.

Agrega un viaje si encuentra un participante cuyo cliente tenga el mismo ID.

Evita duplicar viajes mediante `!respuesta.contains(actual)`.

## Reporte 1 — Promedio de actividades por plan

Método:

```java
public double reporte1(){}
```

Procedimiento:

1. Examina todos los viajes.
2. Exige que el viaje tenga transporte aéreo y terrestre.
3. Recorre sus planes contratados.
4. Obtiene la cantidad de actividades del plan.
5. Suma las cantidades.
6. Cuenta los planes válidos.
7. Divide actividades entre planes.

Resultado:

```java
//sumaActividades / totalPlanes
```

Si no hay planes, devuelve `0`.

## Reporte 2 — Mínimo costo aéreo por aerolínea

Método:

```java
public double reporte2(int idAerolinea);
```

Procedimiento:

1. Recorre todos los servicios de transporte.
2. Exige que el vehículo sea `Aeronave`.
3. Obtiene su aerolínea.
4. Compara el ID de la aerolínea.
5. Conserva el costo menor.
6. Devuelve `0` si no encuentra coincidencias.

## Reporte 3 — Viajes con actividad y carro de un hotel

Método:

```java
public int reporte3(String nombreActividad){}
```

Procedimiento:

1. Busca el hotel con menos habitaciones.
2. Recorre todos los viajes.
3. Comprueba si tienen la actividad solicitada en algún plan contratado.
4. Comprueba si usan un carro perteneciente al hotel encontrado.
5. Cuenta el viaje si cumple ambas condiciones.

La comparación del nombre no distingue mayúsculas y minúsculas.

## Reporte 4 — Suma de costos aéreos de un cliente

Método:

```java
public double reporte4(int idCliente);
```

Procedimiento:

1. Busca el usuario.
2. Verifica que sea `Cliente`.
3. Obtiene sus viajes.
4. Recorre sus itinerarios.
5. Suma costos cuyo vehículo sea `Aeronave`.
6. Ignora costos nulos.

Aunque la descripción menciona “vuelos”, el filtro es exclusivamente `Aeronave`.

## Reporte 5 — Hoteles reservados en viajes con planes grandes

Método:

```java
public LinkedList<Hotel> reporte5(){}
```

Procedimiento:

1. Recorre los viajes.
2. Comprueba si tienen al menos un plan contratado con tres o más actividades.
3. Recorre los tramos del viaje.
4. Recorre las reservas.
5. Obtiene el hotel de cada habitación.
6. Agrega el hotel una sola vez.

## Reporte 6 — Promedio de trayectos por viaje

Método:

```java
public double reporte6(){}
```

Procedimiento:

1. Recorre clientes.
2. Obtiene sus viajes.
3. Solo procesa clientes con más de un viaje.
4. Suma el tamaño de `misItinerariosTransporte`.
5. Cuenta los viajes válidos.
6. Divide trayectos entre viajes.

## Reporte 7 — Máximo de actividades en viajes terrestres

Método:

```java
public int reporte7(){}
```

Procedimiento:

1. Recorre los viajes.
2. Busca al menos una instancia de `Carro`.
3. Recorre los planes contratados.
4. Obtiene la cantidad de actividades de cada plan.
5. Conserva el máximo.

## Reporte 8 — Conteo de clientes por aerolínea y municipio

Método:

```java
public int reporte8(int idAerolinea, int idMunicipio){}
```

Procedimiento:

1. Recorre todos los clientes.
2. Obtiene sus viajes.
3. Comprueba si usaron alguna aeronave de la aerolínea solicitada.
4. Comprueba si realizaron una actividad ubicada en el municipio solicitado.
5. Cuenta una vez al cliente si cumple ambas condiciones.

Las dos condiciones pueden cumplirse en viajes diferentes.

## Reporte 9 — Costo total de transporte de un viaje

Método:

```java
public double reporte9(int idViaje){}
```

Procedimiento:

1. Busca el viaje por ID.
2. Recorre todos sus itinerarios.
3. Suma los costos de sus servicios.
4. Ignora valores nulos.
5. Devuelve `0` si el viaje no existe.

No diferencia entre transporte aéreo y terrestre.

## Reporte 10 — Planes con actividad contratados por clientes frecuentes

Método:

```java
public LinkedList<Plan> reporte10(String nombreActividad){}
```

Procedimiento:

1. Recorre los viajes.
2. Determina si alguno de sus participantes pertenece a un cliente con más de un viaje.
3. Recorre los planes contratados del viaje.
4. Busca la actividad solicitada dentro del plan.
5. Agrega el plan sin repetirlo.

## Reporte 11 — Promedio de habitaciones por hotel

Método:

```java
public double reporte11(){}
```

Procedimiento:

1. Recorre viajes con transporte aéreo y terrestre.
2. Cuenta las reservas válidas.
3. Recoge los hoteles asociados sin repetirlos.
4. Divide reservas totales entre hoteles distintos.

El resultado representa reservas totales por hotel distinto, no reservas medias calculadas hotel por hotel.

## Reporte 12 — Carros usados por el cliente con más viajes

Método:

```java
public int reporte12(){}
```

Procedimiento:

1. Recuerda al cliente con mayor cantidad de viajes.
2. Si hay empate, conserva el primer cliente encontrado.
3. Recorre todos sus viajes.
4. Recoge objetos `Carro` distintos.
5. Devuelve la cantidad.

## 14. Asociación de objetos

Las clases usan referencias bidireccionales.

Ejemplos:

- `Viaje` → `Participante` y `Participante` → `Viaje`.
- `Hotel` → `Habitacion` y `Habitacion` → `Hotel`.
- `Plan` → `PlanActividad` y `PlanActividad` → `Plan`.
- `Viaje` → `ItinerarioTransporte` y el itinerario → `Viaje`.

Las vistas actualizan ambos extremos cuando crean asociaciones.

Al eliminar objetos, `Agencia` posee métodos para limpiar referencias cruzadas:

- `eliminarParticipante`
- `eliminarReserva`
- `eliminarTramo`
- `eliminarPlanContratado`
- `eliminarPlanActividad`
- `eliminarAsignacion`
- `eliminarViaje`
- `eliminarPlan`
- `eliminarActividad`
- `eliminarUsuario`

Esto intenta evitar que queden objetos huérfanos o referencias hacia entidades eliminadas.

## 15. Persistencia binaria

### `Almacenamiento`

```java
public interface Almacenamiento {
    void guardar(Agencia laAgencia) throws Exception;
    Agencia cargar() throws Exception;
}
```

### `AlmacenamientoBinario`

Usa:

- `ObjectOutputStream`
- `ObjectInputStream`
- `Serializable`

Guardar:

1. Escribe en `agencia.dat.tmp`.
2. Elimina el temporal si ocurre un error.
3. Reemplaza `agencia.dat`.

Cargar:

1. Deserializa `agencia.dat`.
2. Convierte el contenido a `Agencia`.
3. Ejecuta `reconstruirReferencias()`.

`Agencia` contiene `serialVersionUID` para mejorar compatibilidad entre versiones:

```java
private static final long serialVersionUID =
    -7999101915163033341L;
```

## 16. Persistencia JSON

### Implementación general

`AlmacenamientoJSON` utiliza Gson y escribe en UTF-8.

El proceso de guardado escribe primero:

```text
agencia.json.tmp
```

Después reemplaza:

```text
agencia.json
```

### Formato propio

El JSON puede incluir:

- `formato`
- `raiz`
- `objetos`

Cada objeto tiene:

- `id`
- `tipo`
- `campos`

Las referencias se representan como:

```json
{"ref": 12}
```

Así se evita duplicar objetos con relaciones circulares.

El cargador crea instancias, asigna campos por reflexión y luego reconstruye el grafo mediante `Agencia.reconstruirReferencias()`.

También contiene adaptadores para compatibilidad con JSON simple:

- `LocalDateTime`
- `Usuario`
- `Vehiculo`

El adaptador de usuarios distingue `Cliente` y `Guia`.

El adaptador de vehículos distingue `Carro` y `Aeronave`.

## 17. Limitaciones detectadas

### Cálculos pendientes

`calcularCosto()` está implementado, pero todas las clases concretas retornan cero.

Para completar el dominio deberían calcular:

- costo de viaje;
- costo de transporte;
- costo de reserva;
- costo de plan contratado.

### `ReservaHabitacion`

Las implementaciones de `getFechaInicio()` y `getFechaFin()` no utilizan las fechas reales:

```java
//return null;
```

Esto impide que `seCruzaCon()` funcione correctamente.

### JSON propio

El deserializador requiere construir objetos mediante un constructor vacío:

```java
//clase.getDeclaredConstructor(){}
```

Sin embargo, muchas clases solo poseen constructores con parámetros.

Por ello podría producir:

```text
NoSuchMethodException
```

al cargar el formato con `objetos` y `raiz`.

Conviene agregar constructores vacíos controlados o implementar una fábrica de objetos sin depender de construcción reflexiva.

### Validaciones

No siempre se valida:

- ID duplicado;
- fechas de inicio posteriores a fin;
- costos negativos;
- disponibilidad de habitaciones;
- disponibilidad de vehículos;
- eliminación de entidades relacionadas;
- nombres con espacios.

### Separación de responsabilidades

Las vistas realizan:

- entrada de datos;
- presentación;
- modificación de modelos;
- cálculos;
- búsquedas;
- asociaciones.

Sería recomendable separar:

- servicios;
- repositorios;
- controladores;
- capa de presentación.

### Cierre de recursos

`AlmacenamientoJSON.guardar()` cierra manualmente el `BufferedWriter`.

Usar `try-with-resources` reduciría fugas de recursos:

```java
/*try (BufferedWriter writer =
         Files.newBufferedWriter(...)) {
    gson.toJson(documento, writer);
}

 */
```

## 18. Ejecución

El proyecto no incluye Maven ni Gradle.

Desde la raíz del proyecto:

```bash
mkdir -p out

javac -cp Libs/gson-2.3.1.jar \
      -d out \
      $(find src -name "*.java")

java -cp "out:Libs/gson-2.3.1.jar" Main
```

En Windows, el separador del classpath es `;`:

```bat
javac -cp Libs/gson-2.3.1.jar -d out src/*.java src/Interfaces/*.java src/Modelos/*.java src/Persistencia/*.java src/Vistas/*.java
java -cp "out;Libs/gson-2.3.1.jar" Main
```

El proyecto también puede ejecutarse desde IntelliJ:

1. Abrir `AgenciaViajes.iml`.
2. Configurar `src` como source root.
3. Agregar `Libs/gson-2.3.1.jar` al classpath.
4. Ejecutar `src/Main.java`.

Los datos se leen y escriben desde el directorio desde el cual se ejecuta Java.

## 19. Recomendaciones de mejora

- Implementar los métodos `calcularCosto()`.
- Corregir fechas de inicio y fin en `ReservaHabitacion`.
- Reparar la deserialización JSON propia.
- Añadir constructores vacíos o una fábrica de instancias.
- Crear pruebas para los doce reportes.
- Crear pruebas de persistencia y reconstrucción de referencias.
- Validar fechas y rangos numéricos.
- Validar disponibilidad de habitaciones y vehículos.
- Evitar eliminar entidades sin limpiar todas sus asociaciones.
- Separar lógica de negocio de la capa de consola.
- Añadir mensajes de error más específicos.
- Crear una clase de reporte independiente de `VistaReportes`.
*/