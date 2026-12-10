# Miniproducto de patrones de diseño · Hospedaje "Bombonaje"

Aplicación pequeña del Tema 2 (Unidad IV, Diseño Detallado de Software, UNAS). Toma tres funciones del
sistema de gestión del Hospedaje Bombonaje y en ellas aplica un patrón de cada categoría, con MVC en la
presentación:

| Función | Qué hace | Patrones |
|---|---|---|
| Reglas de tarifa | Registra recargos y descuentos por temporada o por día de la semana | Factory, Strategy |
| Disponibilidad y precios | Cotiza las habitaciones libres para un rango de fechas, noche por noche | Decorator (y Strategy) |
| Check-out y limpieza | Registra el check-out y avisa a limpieza | Observer (y Singleton) |

## Patrones aplicados

Cada patrón está señalado en el código con un comentario `PATRÓN ...` que indica el problema que resuelve.
Para encontrarlos todos, busque el texto `PATRÓN` en el proyecto.

| Patrón | Categoría | Dónde está | Problema que resuelve |
|---|---|---|---|
| Factory | Creacional | `modelo/tarifa/FabricaCriterioTarifa` | Un solo lugar decide qué criterio crear para cada tipo de regla; antes era un if/else repetido. |
| Singleton | Creacional (lo aplica Spring) | `observador/AvisoLimpiezaObservador` y demás beans | Una sola lista de avisos para todas las peticiones; su riesgo, el estado compartido entre hilos, se cubre con `CopyOnWriteArrayList`. |
| Decorator | Estructural | `servicio/CotizadorConMemoria` | Las habitaciones del mismo tipo reutilizan la cotización, sin modificar el cotizador real. |
| Strategy | Comportamiento | `modelo/tarifa/CriterioTarifa`, `CriterioTemporada`, `CriterioDiaSemana` | Cada criterio decide si la regla aplica en una fecha; un criterio nuevo es una clase nueva. |
| Observer | Comportamiento | `servicio/CheckOutService` (sujeto), `observador/*` (observadores) | El check-out publica un evento y no conoce a quienes reaccionan (aviso de limpieza y bitácora). |
| MVC | Presentación | `controlador/*`, `templates/*`, `modelo/*` | La vista solo muestra datos; el controlador recibe la petición y el modelo tiene las reglas. |

## Requisitos

- JDK 17 o superior
- Maven 3.9 o superior

No hace falta instalar una base de datos: usa H2 en memoria, que se crea al iniciar con `schema.sql`
(un subconjunto del diseño de datos del sistema) y `data.sql` (datos de ejemplo). Cada vez que se inicia,
los datos vuelven a su estado original.

## Cómo ejecutarlo

```bash
mvn spring-boot:run
```

Luego abrir http://localhost:8085

- Pruebas automáticas: `mvn test` (33 pruebas).
- Consola de la base de datos: http://localhost:8085/h2-console con JDBC URL `jdbc:h2:mem:bombonaje`,
  usuario `sa` y sin contraseña.

## Recorrido sugerido

1. **Inicio**: resumen de las habitaciones por estado y las tres funciones con sus patrones.
2. **Reglas de tarifa**: registrar la temporada "Semana Santa" del 28/03/2027 al 04/04/2027 con 15 % de recargo.
   Después intentar una regla de "Día de la semana" sin elegir el día: la fábrica la rechaza.
3. **Disponibilidad y precios**: consultar del 18/12/2026 al 22/12/2026 y abrir "Ver noches". El viernes y el
   sábado tienen recargo, y desde el domingo 20 manda "Fiestas de fin de año", que tiene mayor prioridad.
   El aviso azul indica cuántas cotizaciones calculó el decorador y cuántas reutilizó.
4. **Check-out y limpieza**: registrar el check-out de la habitación 102. Aparecen el aviso para limpieza
   (observador 1) y la línea de la bitácora (observador 2), que también se escribe en la consola.

## Estructura

```
src/main/java/com/bombonaje/mini
├── controlador/    MVC – Controladores (uno por pantalla)
├── modelo/         MVC – Modelo: entidades JPA
│   └── tarifa/     Strategy (criterios) y Factory (fábrica de criterios)
├── observador/     Observer: evento y observadores
├── repositorio/    Capa de datos (Spring Data JPA)
└── servicio/       Capa de negocio: Decorator (cotizadores) y Observer (sujeto)
src/main/resources
├── templates/      MVC – Vistas Thymeleaf
├── static/css/     Estilos (misma línea visual del sistema)
├── schema.sql      Tablas tipos_habitacion, habitaciones y reglas_tarifa
└── data.sql        Datos de ejemplo
```

## Equipo

| Integrante | Aporte |
|---|---|
| Darikson Anyelo Enrique Debarbiere | Proyecto base: capa de datos, presentación MVC, inicio, integración y README |
| Miguel Andy Quispe Chavez | Strategy: criterios de tarifa |
| Zahir Kevin Flores Juanan | Factory: fábrica de criterios y pantalla de reglas de tarifa |
| Joswald Cristian Perez Morales | Decorator: cotizador con memoria y pantalla de disponibilidad |
| Reynaldo Villanueva Flores | Observer: check-out, aviso de limpieza y bitácora |
