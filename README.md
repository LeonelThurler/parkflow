# ParkFlow

Aplicación de consola desarrollada en Java para controlar la ocupación de un parqueadero de **10 espacios (P01–P10)** durante una sesión. Permite registrar la entrada y salida de vehículos mediante su placa, asignar y liberar espacios automáticamente, consultar la ubicación de un vehículo, revisar la ocupación y ver los movimientos de la sesión.

Los datos se mantienen únicamente en memoria y se descartan al cerrar la aplicación.

**Java 16+ · POO · MVC · Javadoc · sin dependencias externas**

## Funcionalidades

- **Registrar entrada:** valida la placa (formato `ABC-123`, se normaliza a mayúsculas), rechaza una placa que ya está estacionada y asigna el primer espacio libre (de P01 a P10).
- **Registrar salida:** libera el espacio, registra la hora de salida y marca el movimiento como completado.
- **Consultar ubicación:** dada una placa, indica en qué espacio está estacionada o avisa si no tiene una entrada activa.
- **Consultar ocupación:** muestra el estado de cada espacio (libre u ocupado con su placa) y los totales de libres y ocupados.
- **Consultar movimientos:** lista los movimientos de la sesión con su estado (`ACTIVO` / `COMPLETADO`), placa, espacio y horarios.
- **Cancelar operaciones:** en cualquier carga de datos se puede ingresar `0` para volver al menú sin modificar nada.
- **Validaciones:** placa inválida, doble entrada, salida de un vehículo que no está y parqueadero lleno se informan con mensajes de error claros.

## Ejemplo de uso

```text
================================================
           P A R K F L O W
    Control de ocupacion de parqueadero
================================================

Espacios libres: 10 / 10

1. Registrar entrada
2. Registrar salida
3. Consultar ubicacion de una placa
4. Consultar ocupacion
5. Consultar movimientos
0. Salir

------------------------------------------------
Seleccione una opcion: 1
Ingrese la placa (ej. ABC-123) (0 para volver al menu): ABC-123

✓ Entrada registrada:
  Placa:   ABC-123
  Espacio: P01
  Hora:    14:50:48

Seleccione una opcion: 1
Ingrese la placa (ej. ABC-123) (0 para volver al menu): XYZ-789

✓ Entrada registrada:
  Placa:   XYZ-789
  Espacio: P02
  Hora:    14:50:48

Seleccione una opcion: 3
Ingrese la placa que desea buscar (0 para volver al menu): ABC-123

Ubicacion del vehiculo encontrada:
  Placa:   ABC-123
  Espacio: P01

Seleccione una opcion: 4

Ocupacion del parqueadero:
P01: Ocupado - Placa: ABC-123
P02: Ocupado - Placa: XYZ-789
P03: Libre
...
P10: Libre

Espacios libres: 8
Espacios ocupados: 2

Seleccione una opcion: 2
Ingrese la placa a retirar (0 para volver al menu): ABC-123

✓ Salida registrada:
  Placa:   ABC-123
  Espacio: P01 (ahora libre)
  Entrada: 14:50:48
  Salida:  14:50:48

Seleccione una opcion: 5

Movimientos de la sesion:

Estado: COMPLETADO
Placa: ABC-123
Espacio: P01
Entrada: 14:50:48
Salida: 14:50:48

Estado: ACTIVO
Placa: XYZ-789
Espacio: P02
Entrada: 14:50:48

Seleccione una opcion: 0

Sesion finalizada. Los datos se descartaron.
```

## Arquitectura

El proyecto sigue el patrón **MVC** (Modelo–Vista–Controlador), con paquetes separados por responsabilidad:

```text
src/
├── Main.java                              # Punto de entrada: crea modelo, vista y controlador
├── controller/
│   └── ParqueaderoController.java         # Flujo del menú y coordinación entre vista y modelo
├── model/
│   ├── Parqueadero.java                   # Espacios, movimientos y reglas de entrada/salida
│   ├── Espacio.java                       # Estado de un espacio (libre u ocupado por una placa)
│   ├── Movimiento.java                    # Entrada/salida de un vehículo y su estado
│   ├── Placa.java                         # Validación y normalización de placas (ABC-123)
│   └── ParqueaderoException.java          # Excepción propia para errores del negocio
└── view/
    └── ConsolaView.java                   # Menú, mensajes y lectura de datos por consola
```

- **Modelo:** encapsula el estado del parqueadero y las reglas del negocio; no sabe nada de la consola.
- **Vista:** todo lo que se muestra o se lee por teclado; no contiene reglas del negocio.
- **Controlador:** interpreta la opción del menú y llama al modelo y a la vista.
- **Manejo de errores:** `IllegalArgumentException` para entradas inválidas y `ParqueaderoException` para reglas del negocio, capturadas en el controlador para mostrar un mensaje sin cerrar la aplicación.
- **Calidad:** documentación con Javadoc, métodos pequeños, nombres en camelCase y refactors aplicados durante los sprints.
- **Metodología:** Scrum, con historias de usuario trabajadas en ramas y fusionadas mediante merge requests (commits y merges visibles en el historial).

## Integrantes

Equipo **Codezilla** – Grupo 3:

- Franco Leonel Thurler.
- Fernando Haziel Quispe Valverde.
- Luis David Méndez Pérez.
- Luz María José Bustillo.

## Requisitos

- **Java JDK 16 o superior** (se recomienda JDK 17 LTS).
- **Git** para clonar el repositorio.
- **IntelliJ IDEA** u otro IDE compatible con Java (opcional).
- No se requieren frameworks, bases de datos ni herramientas de construcción como Maven o Gradle.

## Instrucciones de ejecución

### Opción 1: IntelliJ IDEA

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/LeonelThurler/parkflow.git
   ```
2. Abrir la carpeta `parkflow` en IntelliJ IDEA.
3. Configurar el SDK del proyecto con **JDK 16 o superior**.
4. Verificar que la carpeta `src` esté marcada como **Sources Root**.
5. Abrir `src/Main.java` y ejecutar el método `main`.

### Opción 2: consola

Desde la carpeta raíz del proyecto:

**Windows (PowerShell):**

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName })
java -cp out Main
```

**Linux o macOS:**

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

Al iniciar, la aplicación muestra el menú principal con **10 espacios libres**. Para salir, seleccionar la opción **0**.

## Versión final

| Dato | Valor |
|---|---|
| Versión | **v1.0.0** |
| Entrega | Proyecto Final – cierre del Sprint 3 |
| Fecha | 14/12/2026 |
| Commit de código | `6863de7` |
| Tag | `v1.0.0` |

La versión `v1.0.0` corresponde a la entrega final del proyecto y está identificada con el tag `v1.0.0` de este repositorio.

## Documentación adicional

El proyecto se desarrolló originalmente en el repositorio de la cursada en GitLab (equipo 3, Codezilla), donde están los requisitos, las decisiones de diseño, el seguimiento de sprints y las evidencias:

- Repositorio original: https://gitlab.com/jala-university1/cohort-8/ES.CSSD-113.GA.T2.26.M3/SB/capstone/team3/capstone-parkflow
- Wiki del proyecto: https://gitlab.com/jala-university1/cohort-8/ES.CSSD-113.GA.T2.26.M3/SB/capstone/team3/capstone-parkflow/-/wikis/home

Esta copia en GitHub es la versión pública de portfolio; este README resume lo necesario para entender y ejecutar el proyecto.

## Alcance y limitaciones

- Interfaz de consola, sin interfaz gráfica ni aplicación web o móvil.
- Capacidad fija de 10 espacios (P01–P10).
- Placas con formato `ABC-123`.
- Sin base de datos, persistencia en archivos, autenticación, roles, pagos, reservas ni integraciones externas.
- La información se conserva únicamente durante la ejecución y se descarta al cerrar la aplicación.

## Contexto académico

Proyecto grupal de **Desarrollo de Software 1** — Ingeniería en Software Comercial, Jala University (2026).
