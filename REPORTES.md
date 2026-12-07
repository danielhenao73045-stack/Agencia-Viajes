# Documentación detallada de los reportes

Este documento explica el funcionamiento y la codificación de los doce reportes implementados en [`src/Vistas/VistaReportes.java`](https://github.com/danielhenao73045-stack/Agencia-Viajes/blob/master/src/Vistas/VistaReportes.java). Todos los reportes trabajan directamente sobre las colecciones de la clase `Agencia`; no ejecutan consultas SQL ni usan una base de datos.

## Arquitectura general

`VistaReportes` recibe la instancia principal de `Agencia` mediante su constructor:

```java
public VistaReportes(Agencia laAgencia) {
    this.laAgencia = laAgencia;
}
```

El método `menu()` muestra las doce opciones, solicita los parámetros necesarios y presenta el resultado por consola. Los cálculos están implementados en métodos públicos llamados `reporte1()` hasta `reporte12()`.

Conceptos utilizados en varios reportes:

- `Aeronave` representa transporte aéreo.
- `Carro` representa transporte terrestre.
- `Viaje` contiene participantes, itinerarios y planes contratados.
- `PlanActividad` relaciona un plan con una actividad turística.
- `ReservaHabitacion` relaciona un itinerario con una habitación.
- `LinkedList` almacena resultados sin repeticiones en varios reportes.

---

## Reporte 1 — Promedio de actividades por plan en viajes mixtos

### Resultado

Devuelve el promedio de actividades contenidas en los planes contratados de los viajes que utilizan transporte aéreo y terrestre.

### Codificación

```java
public double reporte1() {
    int sumaActividades = 0;
    int totalPlanes = 0;

    for (Viaje actual : this.laAgencia.getMisViajes()) {
        if (this.tieneAereoYTerrestre(actual)) {
            for (PlanContratado pc : actual.getMisPlanesContratados()) {
                if (pc.getMiPlan() != null) {
                    sumaActividades += pc.getMiPlan().getMisPlanActividades().size();
                    totalPlanes++;
                }
            }
        }
    }

    if (totalPlanes == 0) return 0;
    return (double) sumaActividades / totalPlanes;
}
```

### Funcionamiento

1. Recorre todos los viajes de la agencia.
2. Comprueba si el viaje tiene al menos una `Aeronave` y al menos un `Carro` mediante `tieneAereoYTerrestre()`.
3. Recoge cada `Plan` contratado en esos viajes.
4. Suma la cantidad de actividades de cada plan.
5. Divide la suma entre la cantidad de planes válidos.

Si no existen planes válidos, devuelve `0` para evitar una división entre cero.

### Fórmula

```text
suma de actividades de los planes contratados
------------------------------------------------ = promedio
cantidad de planes contratados válidos
```

---

## Reporte 2 — Costo mínimo de una aerolínea

### Resultado

Recibe el identificador de una aerolínea y devuelve el costo mínimo de sus servicios de transporte aéreo registrados.

### Codificación

```java
public double reporte2(int idAerolinea) {
    double menor = Double.MAX_VALUE;

    for (ServicioTransporte actual : this.laAgencia.getMisServiciosTransporte()) {
        if (actual.getMiVehiculo() instanceof Aeronave) {
            Aeronave aux = (Aeronave) actual.getMiVehiculo();

            if (aux.getMiAerolinea() != null
                    && aux.getMiAerolinea().getId() == idAerolinea) {
                if (actual.getCosto() != null && actual.getCosto() < menor) {
                    menor = actual.getCosto();
                }
            }
        }
    }

    if (menor == Double.MAX_VALUE) return 0;
    return menor;
}
```

### Funcionamiento

1. Inicializa `menor` con el valor máximo posible de `double`.
2. Recorre todos los servicios de transporte.
3. Descarta los vehículos que no sean `Aeronave`.
4. Comprueba que la aeronave pertenezca a la aerolínea indicada por ID.
5. Reemplaza `menor` cuando encuentra un costo inferior.
6. Si no encuentra coincidencias o costos válidos, devuelve `0`.

El costo debe ser distinto de `null` antes de compararlo.

---

## Reporte 3 — Viajes con una actividad y el carro de un hotel específico

### Resultado

Recibe el nombre de una actividad y cuenta los viajes que la incluyen y que utilizan un carro asociado al hotel que tiene menos habitaciones.

### Codificación resumida

```java
public int reporte3(String nombreActividad) {
    Hotel hotelMenor = null;
    int menorHabitaciones = Integer.MAX_VALUE;

    for (Hotel actual : this.laAgencia.getMisHoteles()) {
        if (actual.getMishabitaciones().size() < menorHabitaciones) {
            menorHabitaciones = actual.getMishabitaciones().size();
            hotelMenor = actual;
        }
    }

    if (hotelMenor == null) return 0;

    int contador = 0;

    for (Viaje actual : this.laAgencia.getMisViajes()) {
        boolean tieneActividad = false;
        // Busca la actividad en los planes contratados.

        boolean usoCarroHotelMenor = false;
        // Busca carros cuyo hotel sea hotelMenor.

        if (tieneActividad && usoCarroHotelMenor) {
            contador++;
        }
    }

    return contador;
}
```

### Funcionamiento

1. Recorre todos los hoteles y determina cuál tiene la menor cantidad de habitaciones.
2. La comparación usa `getMishabitaciones().size()`.
3. Recorre cada viaje.
4. Examina todas las actividades de sus planes contratados.
5. Compara el nombre con `equalsIgnoreCase()`, por lo que no diferencia mayúsculas de minúsculas.
6. Examina los itinerarios para determinar si usan un `Carro` asociado al hotel seleccionado.
7. Incrementa el contador cuando ambas condiciones son verdaderas.

Cada viaje se cuenta una sola vez, aunque tenga la actividad repetida o varios carros del hotel seleccionado.

---

## Reporte 4 — Suma de costos aéreos de un cliente

### Resultado

Recibe el ID de un usuario y suma los costos de todos los trayectos aéreos de los viajes en los que participa el cliente correspondiente.

### Codificación

```java
public double reporte4(int idCliente) {
    Usuario u = this.laAgencia.buscarUsuario(idCliente);
    if (!(u instanceof Cliente)) return 0;

    double suma = 0;

    for (Viaje actual : this.viajesDeCliente((Cliente) u)) {
        for (ItinerarioTransporte it : actual.getMisItinerariosTransporte()) {
            if (it.getMiServicioTransporte() != null
                    && it.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave
                    && it.getMiServicioTransporte().getCosto() != null) {
                suma += it.getMiServicioTransporte().getCosto();
            }
        }
    }

    return suma;
}
```

### Funcionamiento

1. Busca al usuario por su ID.
2. Comprueba que sea una instancia de `Cliente`; si es un guía o no existe, devuelve `0`.
3. Obtiene los viajes mediante `viajesDeCliente()`.
4. Recorre todos los itinerarios de esos viajes.
5. Selecciona servicios cuyo vehículo sea una `Aeronave`.
6. Suma el costo almacenado en `ServicioTransporte`.

No utiliza `calcularCosto()`: suma directamente el atributo `getCosto()`.

---

## Reporte 5 — Hoteles de viajes con planes de al menos tres actividades

### Resultado

Devuelve una lista de hoteles vinculados a habitaciones reservadas en viajes que contienen al menos un plan con tres o más actividades.

### Codificación

```java
public LinkedList<Hotel> reporte5() {
    LinkedList<Hotel> respuesta = new LinkedList<>();

    for (Viaje actual : this.laAgencia.getMisViajes()) {
        boolean cumplePlan = false;

        for (PlanContratado pc : actual.getMisPlanesContratados()) {
            if (pc.getMiPlan() != null
                    && pc.getMiPlan().getMisPlanActividades().size() >= 3) {
                cumplePlan = true;
            }
        }

        if (cumplePlan) {
            for (ItinerarioTransporte it : actual.getMisItinerariosTransporte()) {
                for (ReservaHabitacion res : it.getMisReservas()) {
                    if (res.getMiHabitacion() != null
                            && res.getMiHabitacion().getMiHotel() != null) {
                        Hotel h = res.getMiHabitacion().getMiHotel();

                        if (!respuesta.contains(h)) {
                            respuesta.add(h);
                        }
                    }
                }
            }
        }
    }

    return respuesta;
}
```

### Funcionamiento

1. Inicializa una lista vacía de hoteles.
2. Recorre los viajes.
3. Marca `cumplePlan` si algún plan contratado tiene al menos tres actividades.
4. Para los viajes válidos recorre sus itinerarios y reservas.
5. Obtiene el hotel asociado a cada habitación reservada.
6. Agrega el hotel solamente si todavía no está en la respuesta.

La igualdad usada por `contains()` depende de la implementación de `equals()` de `Hotel` o de su identidad si no sobrescribe el método.

---

## Reporte 6 — Promedio de trayectos de clientes frecuentes

### Resultado

Calcula el promedio de itinerarios/transporte de todos los viajes pertenecientes a clientes que tienen más de un viaje.

### Codificación

```java
public double reporte6() {
    int sumaTrayectos = 0;
    int totalViajes = 0;

    for (Usuario actual : this.laAgencia.getMisUsuarios()) {
        if (actual instanceof Cliente) {
            LinkedList<Viaje> viajes = this.viajesDeCliente((Cliente) actual);

            if (viajes.size() > 1) {
                for (Viaje v : viajes) {
                    sumaTrayectos += v.getMisItinerariosTransporte().size();
                    totalViajes++;
                }
            }
        }
    }

    if (totalViajes == 0) return 0;
    return (double) sumaTrayectos / totalViajes;
}
```

### Funcionamiento

1. Recorre todos los usuarios.
2. Descarta elementos que no sean `Cliente`.
3. Busca todos los viajes del cliente.
4. Solo considera al cliente si tiene más de un viaje.
5. Suma la cantidad de itinerarios de transporte de cada viaje.
6. Cuenta cada viaje válido.
7. Divide la suma entre el número de viajes.

Si no hay clientes frecuentes, devuelve `0`.

### Fórmula

```text
cantidad total de itinerarios de viajes frecuentes
----------------------------------------------------
cantidad de viajes de clientes con más de un viaje
```

---

## Reporte 7 — Máximo de actividades en viajes terrestres

### Resultado

Devuelve la mayor cantidad de actividades encontrada en los planes contratados por viajes que incluyen transporte terrestre.

### Codificación

```java
public int reporte7() {
    int maximo = 0;

    for (Viaje actual : this.laAgencia.getMisViajes()) {
        boolean tieneTerrestre = false;

        for (ItinerarioTransporte it : actual.getMisItinerariosTransporte()) {
            if (it.getMiServicioTransporte() != null
                    && it.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                tieneTerrestre = true;
            }
        }

        if (tieneTerrestre) {
            for (PlanContratado pc : actual.getMisPlanesContratados()) {
                if (pc.getMiPlan() != null) {
                    int cantidad = pc.getMiPlan().getMisPlanActividades().size();
                    if (cantidad > maximo) {
                        maximo = cantidad;
                    }
                }
            }
        }
    }

    return maximo;
}
```

### Funcionamiento

1. Inicializa el máximo en cero.
2. Recorre los viajes.
3. Marca el viaje como terrestre si encuentra al menos un servicio realizado por un `Carro`.
4. Recorre los planes contratados de ese viaje.
5. Obtiene la cantidad de actividades de cada plan.
6. Actualiza el máximo si encuentra un valor mayor.

Un viaje puede combinar transporte aéreo y terrestre; el reporte lo incluye por tener al menos un carro.

---

## Reporte 8 — Conteo de clientes por aerolínea y municipio

### Resultado

Recibe el ID de una aerolínea y el ID de un municipio. Cuenta los clientes que cumplen ambas condiciones:

- usaron un servicio de transporte de esa aerolínea;
- realizaron al menos una actividad turística ubicada en ese municipio.

### Codificación

```java
   public int reporte8(int idAerolinea, int idMunicipio) {
    int conteo = 0;
    for (Usuario actual : this.laAgencia.getMisUsuarios()) {
        if (actual instanceof Cliente) {
            boolean usoAerolinea = false;
            boolean hizoActividadMunicipio = false;
            for (Viaje v : this.viajesDeCliente((Cliente) actual)) {
                for (ItinerarioTransporte actual1 : v.getMisItinerariosTransporte()) {
                    if (actual1.getMiServicioTransporte() != null && actual1.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave) {
                        Aeronave aux = (Aeronave) actual1.getMiServicioTransporte().getMiVehiculo();
                        if (aux.getMiAerolinea() != null && aux.getMiAerolinea().getId() == idAerolinea) {
                            usoAerolinea = true;
                        }
                    }
                }
                for (PlanContratado pc : v.getMisPlanesContratados()) {
                    if (pc.getMiPlan() != null) {
                        for (PlanActividad pa : pc.getMiPlan().getMisPlanActividades()) {
                            if (pa.getMiActividadTuristica() != null
                                    && pa.getMiActividadTuristica().getMiMunicipio() != null
                                    && pa.getMiActividadTuristica().getMiMunicipio().getId() == idMunicipio) {
                                hizoActividadMunicipio = true;
                            }
                        }
                    }
                }
            }
            if (usoAerolinea && hizoActividadMunicipio) {
                conteo++;
            }
        }
    }
    return conteo;
}
```

### Funcionamiento

1. Recorre todos los usuarios y procesa únicamente clientes.
2. Obtiene todos los viajes del cliente.
3. Revisa los itinerarios y busca una `Aeronave` cuya aerolínea coincida con `idAerolinea`.
4. Revisa las actividades de los planes contratados y busca el municipio indicado por `idMunicipio`.
5. Cuenta al cliente una sola vez si ambas banderas quedan en `true`.

Las dos condiciones pueden darse en viajes diferentes del mismo cliente.

---

## Reporte 9 — Costo total de transporte de un viaje

### Resultado

Recibe el ID de un viaje y suma el costo de todos sus servicios de transporte.

### Codificación

```java
public double reporte9(int idViaje) {
    Viaje encontrado = this.laAgencia.buscarViaje(idViaje);
    if (encontrado == null) return 0;

    double suma = 0;

    for (ItinerarioTransporte it : encontrado.getMisItinerariosTransporte()) {
        if (it.getMiServicioTransporte() != null
                && it.getMiServicioTransporte().getCosto() != null) {
            suma += it.getMiServicioTransporte().getCosto();
        }
    }

    return suma;
}
```

### Funcionamiento

1. Busca el viaje mediante `buscarViaje(idViaje)`.
2. Si no existe, devuelve `0`.
3. Recorre sus itinerarios.
4. Comprueba que haya un servicio asociado y que tenga costo.
5. Suma los costos de todos los servicios.

Incluye servicios aéreo, terrestre o cualquier otro vehículo asociado al viaje.

---

## Reporte 10 — Planes usados por clientes frecuentes

### Resultado

Recibe el nombre de una actividad y devuelve una lista de planes que contienen esa actividad y fueron contratados en viajes cuyos participantes incluyen al menos un cliente con más de un viaje.

### Codificación

```java
public LinkedList<Plan> reporte10(String nombreActividad) {
    LinkedList<Plan> respuesta = new LinkedList<>();

    for (Viaje actual : this.laAgencia.getMisViajes()) {
        boolean clienteMasDeUnViaje = false;

        for (Participante part : actual.getMisParticipantes()) {
            if (part.getMiCliente() != null
                    && this.viajesDeCliente(part.getMiCliente()).size() > 1) {
                clienteMasDeUnViaje = true;
            }
        }

        if (clienteMasDeUnViaje) {
            for (PlanContratado pc : actual.getMisPlanesContratados()) {
                Plan plan = pc.getMiPlan();

                if (plan != null) {
                    for (PlanActividad pa : plan.getMisPlanActividades()) {
                        if (pa.getMiActividadTuristica() != null
                                && pa.getMiActividadTuristica().getNombre()
                                    .equalsIgnoreCase(nombreActividad)) {
                            if (!respuesta.contains(plan)) {
                                respuesta.add(plan);
                            }
                        }
                    }
                }
            }
        }
    }

    return respuesta;
}
```

### Funcionamiento

1. Recorre todos los viajes.
2. Examina sus participantes.
3. Marca el viaje si al menos uno de los participantes es un cliente que tiene más de un viaje.
4. Examina los planes contratados del viaje.
5. Busca la actividad por nombre sin distinguir mayúsculas de minúsculas.
6. Agrega el plan a la respuesta una sola vez.

El resultado se presenta en el menú mostrando el ID y el nombre de cada plan.

---

## Reporte 11 — Reservas por hotel en viajes mixtos

### Resultado

Calcula el promedio de reservas de habitaciones por hotel distinto en los viajes que utilizan transporte aéreo y terrestre.

### Codificación

```java
public double reporte11() {
    LinkedList<Hotel> hoteles = new LinkedList<>();
    int totalReservas = 0;

    for (Viaje actual : this.laAgencia.getMisViajes()) {
        if (this.tieneAereoYTerrestre(actual)) {
            for (ItinerarioTransporte it : actual.getMisItinerariosTransporte()) {
                for (ReservaHabitacion res : it.getMisReservas()) {
                    if (res.getMiHabitacion() != null
                            && res.getMiHabitacion().getMiHotel() != null) {
                        totalReservas++;

                        Hotel h = res.getMiHabitacion().getMiHotel();
                        if (!hoteles.contains(h)) {
                            hoteles.add(h);
                        }
                    }
                }
            }
        }
    }

    if (hoteles.isEmpty()) return 0;
    return (double) totalReservas / hoteles.size();
}
```

### Funcionamiento

1. Inicializa una lista de hoteles distintos y un contador de reservas.
2. Solo procesa viajes con transporte aéreo y terrestre.
3. Recorre los itinerarios y todas sus reservas.
4. Cuenta cada reserva válida.
5. Agrega cada hotel asociado a la lista una sola vez.
6. Divide el total de reservas entre la cantidad de hoteles distintos.

### Fórmula

```text
reservas válidas en viajes mixtos
------------------------------------
cantidad de hoteles distintos reservados
```

Si no existen reservas válidas ni hoteles, devuelve `0`.

---

## Reporte 12 — Carros distintos usados por el cliente con más viajes

### Resultado

Identifica al cliente que participa en el mayor número de viajes y cuenta los carros distintos utilizados en esos viajes.

### Codificación

```java
public int reporte12() {
    Cliente clienteMasViajes = null;
    int maxViajes = 0;

    for (Usuario actual : this.laAgencia.getMisUsuarios()) {
        if (actual instanceof Cliente) {
            int cantidad = this.viajesDeCliente((Cliente) actual).size();

            if (cantidad > maxViajes) {
                maxViajes = cantidad;
                clienteMasViajes = (Cliente) actual;
            }
        }
    }

    if (clienteMasViajes == null) return 0;

    LinkedList<Carro> carrosDiferentes = new LinkedList<>();

    for (Viaje v : this.viajesDeCliente(clienteMasViajes)) {
        for (ItinerarioTransporte it : v.getMisItinerariosTransporte()) {
            if (it.getMiServicioTransporte() != null
                    && it.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                Carro carro = (Carro) it.getMiServicioTransporte().getMiVehiculo();

                if (!carrosDiferentes.contains(carro)) {
                    carrosDiferentes.add(carro);
                }
            }
        }
    }

    return carrosDiferentes.size();
}
```

### Funcionamiento

1. Recorre todos los usuarios.
2. Para cada cliente obtiene su cantidad de viajes.
3. Conserva el primer cliente que supera el máximo anterior.
4. Si hay empate, conserva el primer cliente encontrado.
5. Si no encuentra clientes, devuelve `0`.
6. Recorre los viajes del cliente ganador.
7. Recorre sus itinerarios y selecciona vehículos de tipo `Carro`.
8. Agrega cada carro una sola vez a una lista.
9. Devuelve el tamaño de esa lista.

---

## Métodos auxiliares

### `tieneAereoYTerrestre(Viaje)`

Revisa los vehículos usados por los itinerarios de un viaje:

- activa `aereo` si encuentra una `Aeronave`;
- activa `terrestre` si encuentra un `Carro`;
- devuelve `true` solamente si ambas banderas son verdaderas.

Es usado por los reportes 1 y 11.

### `viajesDeCliente(Cliente)`

Busca los viajes en los que participa el cliente comparando el ID del cliente de cada participante.

Evita incluir el mismo viaje dos veces mediante:

```java
if (participa && !respuesta.contains(actual)) {
    respuesta.add(actual);
}
```

Es usado por los reportes 4, 6, 8 y 12.

## Resumen técnico

| Reporte | Entrada | Operación principal | Tipo de resultado |
|---|---|---|---|
| 1 | Ninguna | Promedio de actividades por plan | `double` |
| 2 | ID de aerolínea | Mínimo costo aéreo | `double` |
| 3 | Nombre de actividad | Conteo de viajes que cumplen dos condiciones | `int` |
| 4 | ID de cliente | Suma de costos aéreos | `double` |
| 5 | Ninguna | Lista de hoteles únicos | `LinkedList<Hotel>` |
| 6 | Ninguna | Promedio de trayectos de viajes frecuentes | `double` |
| 7 | Ninguna | Máximo de actividades en viajes terrestres | `int` |
| 8 | Aerolínea y municipio | Conteo de clientes que cumplen ambas condiciones | `int` |
| 9 | ID de viaje | Suma de costos de transporte | `double` |
| 10 | Nombre de actividad | Lista de planes únicos | `LinkedList<Plan>` |
| 11 | Ninguna | Reservas promedio por hotel distinto | `double` |
| 12 | Ninguna | Cantidad de carros distintos del cliente máximo | `int` |

## Consideraciones de codificación

- Los reportes leen datos cargados previamente en memoria desde `agencia.json` o `agencia.dat`.
- No realizan validaciones exhaustivas de datos duplicados o relaciones incompletas.
- Varias búsquedas son sensibles a que las relaciones internas hayan sido reconstruidas correctamente después de cargar los datos.
- Las comparaciones por nombre usan `equalsIgnoreCase()` en los reportes 3 y 10.
- Las listas que representan resultados únicos usan `LinkedList` y `contains()`.
- Los resultados numéricos pueden devolver `0` cuando no existen datos o no se encuentra una coincidencia.
- Los cálculos monetarios leen directamente `getCosto()`; no dependen de `calcularCosto()`.
