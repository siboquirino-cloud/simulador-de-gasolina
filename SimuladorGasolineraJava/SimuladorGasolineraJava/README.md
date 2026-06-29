# Simulador de Gasolinera en Java

Este proyecto es una aplicacion sencilla en Java que simula una carga de gasolina y genera un ticket con el total a pagar.

## Conceptos aplicados

- Creacion de clases.
- Atributos privados.
- Constructores.
- Metodos.
- Instanciacion de objetos.
- Uso de objetos dentro de otros objetos.
- Calculo de subtotal, descuento y total.

## Estructura

```text
SimuladorGasolineraJava/
└── src/
    ├── Main.java
    ├── Cliente.java
    ├── BombaGasolina.java
    └── TicketGasolina.java
```

## Clases usadas

### Cliente
Guarda el nombre del cliente y su forma de pago.

### BombaGasolina
Guarda el tipo de gasolina, precio por litro y litros cargados.

### TicketGasolina
Calcula el subtotal, aplica descuento y muestra el ticket final.

### Main
Crea los objetos y prueba el funcionamiento del programa.

## Como ejecutar

Desde la carpeta del proyecto:

```bash
javac src/*.java
java -cp src Main
```

## Resultado esperado

El programa muestra en consola un ticket con datos del cliente, tipo de gasolina, litros cargados, subtotal, descuento y total a pagar.
