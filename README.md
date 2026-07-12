# EcoRecycle Tech S.A. - Panel de Control de Planta de Reciclaje

Este proyecto implementa un sistema automatizado para la gestión y clasificación de residuos en una planta de reciclaje, desarrollado en Java utilizando programación orientada a objetos (POO) y el patrón de diseño estructural **MVC (Modelo-Vista-Controlador)**.

## Datos del Autor
* **Nombre:** Marcos Minero Lorenzo
* **Asignatura:** Programación Orientada a Objetos
* **Fecha:** Julio 2026

## Características del Proyecto
* **Estructura MVC:** Separación estricta entre la lógica de negocio (`modelo`), la interfaz gráfica Swing (`vista`) y la gestión de eventos (`controlador`).
* **Patrón Factory:** Generación dinámica y aleatoria de residuos mediante una factoría creacional.
* **Cumplimiento SOLID:** Extensibilidad garantizada mediante el principio de Abierto/Cerrado (OCP), añadiendo soporte para **Residuos Electrónicos** sin alterar el núcleo del sistema.
* **Persistencia de Datos:** Guardado automático del estado de los contenedores en formato JSON (`estado_planta.json`) y registro histórico de operaciones en un archivo de traza (`recycle.log`).

## Instrucciones de Ejecución
1. Clonar el repositorio localmente.
2. Abrir el proyecto en tu IDE favorito (IntelliJ IDEA, Eclipse o VS Code).
3. Compilar y ejecutar la clase principal `Main.java` ubicada en `src/main/java/Main.java`.