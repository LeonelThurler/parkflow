# ParkFlow

Aplicación de consola desarrollada en Java para controlar la ocupación de un parqueadero de **10 espacios (P01–P10)** durante una sesión.

ParkFlow permite registrar la entrada y salida de vehículos mediante su placa, asignar y liberar espacios, consultar la ubicación de un vehículo, revisar la ocupación del parqueadero y consultar los movimientos activos y completados. Los datos se mantienen únicamente en memoria y se descartan al cerrar la aplicación.

## Integrantes

Equipo **Codezilla** — Grupo 3:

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
   git clone https://gitlab.com/jala-university1/cohort-8/ES.CSSD-113.GA.T2.26.M3/SB/capstone/team3/capstone-parkflow.git
   ```
2. Abrir la carpeta `capstone-parkflow` en IntelliJ IDEA.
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

## Documentación

La documentación del proyecto, los requisitos, las decisiones de diseño, el seguimiento de los sprints, las pruebas y las evidencias están disponibles en la Wiki de GitLab:

**Wiki:** https://gitlab.com/jala-university1/cohort-8/ES.CSSD-113.GA.T2.26.M3/SB/capstone/team3/capstone-parkflow/-/wikis/home

## Versión final

| Dato | Valor |
|---|---|
| Versión | **v1.0.0** |
| Entrega | Proyecto Final — cierre del Sprint 3 |
| Fecha | 14/12/2026 |
| Commit de código | `6863de7` |
| Tag | `v1.0.0` |

La versión `v1.0.0` corresponde a la entrega final del proyecto y puede identificarse mediante el tag del repositorio y su Release en GitLab.

## Alcance y limitaciones

- Interfaz de consola, sin interfaz gráfica ni aplicación web o móvil.
- Capacidad fija de 10 espacios (P01–P10).
- Placas con formato `ABC-123`.
- Sin base de datos, persistencia en archivos, autenticación, roles, pagos, reservas ni integraciones externas.
- La información se conserva únicamente durante la ejecución y se descarta al cerrar la aplicación.
