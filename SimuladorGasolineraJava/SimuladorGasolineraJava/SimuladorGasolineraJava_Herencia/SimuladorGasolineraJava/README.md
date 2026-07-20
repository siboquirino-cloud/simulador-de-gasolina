# Simulador de Gasolinera en Java

Este proyecto es una aplicacion sencilla en Java que simula una carga de gasolina,
genera un ticket y demuestra el uso de herencia entre diferentes tipos de clientes.

## Conceptos aplicados

- Creacion de clases.
- Atributos privados.
- Constructores.
- Metodos.
- Instanciacion de objetos.
- Uso de objetos dentro de otros objetos.
- Calculo de subtotal, descuento y total.
- Herencia mediante `extends`.
- Reutilizacion de constructores y metodos con `super`.
- Sobrescritura mediante `@Override`.
- Polimorfismo con referencias de la clase base.

## Estructura

```text
SimuladorGasolineraJava/
└── src/
    ├── Main.java
    ├── Cliente.java
    ├── ClienteFrecuente.java
    ├── ClienteEmpresa.java
    ├── BombaGasolina.java
    └── TicketGasolina.java
```

## Clases usadas

### Cliente
Es la clase base y guarda el nombre del cliente y su forma de pago.

### ClienteFrecuente
Hereda de Cliente y agrega numero de socio, puntos acumulados y el metodo para acumular puntos.

### ClienteEmpresa
Hereda de Cliente y agrega nombre de empresa, RFC y el metodo para solicitar una factura.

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
