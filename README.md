## Getting Started

# Gestor de Reservas - Marta Peluquería

## Descripción

Este proyecto es una aplicación de consola desarrollada en Java para gestionar las reservas de una peluquería.

El programa permite:

* Agendar una reserva.
* Listar todas las reservas registradas.
* Cancelar una reserva.
* Ver el reporte del día con el total de citas y el dinero facturado.
* Salir del programa.

## Requisitos

* Java JDK 8 o superior.

## Archivos del proyecto

* `App.java` → Contiene el método `main` y ejecuta el menú principal.
* `Menu.java` → Muestra el menú y lee la opción del usuario.
* `Validador.java` → Valida el nombre del cliente, la hora y el servicio.
* `Operaciones.java` → Gestiona las reservas mediante arreglos paralelos.

## Cómo ejecutar el programa

1. Abrir una terminal en la carpeta donde se encuentran los archivos `.java`.

2. Compilar el proyecto:

```bash
javac *.java
```

3. Ejecutar el programa:

```bash
java App
```

## Funcionalidades

1. Crear una reserva.
2. Listar las reservas registradas.
3. Cancelar una reserva.
4. Mostrar el reporte del día.
5. Salir del programa.

## Autor

Dilson Rivera Gutiérrez.
