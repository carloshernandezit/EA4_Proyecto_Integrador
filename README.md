# Cafetería: calculadora de descuentos

Esta es una aplicación de escritorio hecha en Java para una cafetería. El usuario escribe el total de su compra o elige un producto de la lista, luego oprime el botón Calcular Descuento y el programa muestra cuánto debe pagar. Si el total es mayor que 10 dólares se aplica un descuento del 15 %, y si no, se cobra el valor completo.

Al abrirse, la aplicación también intenta conectarse a una base de datos MySQL y escribe en pantalla si la conexión funcionó o si falló.

Este proyecto es la Evidencia de aprendizaje 4 del curso Programación Orientada a Objetos II, Institución Universitaria Digital de Antioquia. y Docente Jorge Armando Julio Cruz.

## Cómo está organizado

El código está separado en tres carpetas para que la lógica del descuento no dependa de la ventana.

```
CafeteriaJava/
├── Main.java
├── lib/                  conector de MySQL con un archivo .jar
├── modelo/               productos y reglas de descuento
│   ├── Producto.java
│   ├── Bebida.java
│   ├── Comida.java
│   ├── ReglaDescuento.java
│   ├── CalculadorDescuento.java
│   └── DescuentoPorMonto.java
├── persistencia/         conexión a la base de datos
│   └── BaseDatos.java
└── vista/                ventana hecha con Swing
    └── VentanaPrincipal.java
```

Producto es la clase base, y Bebida y Comida heredan de ella. ReglaDescuento es una interfaz, y DescuentoPorMonto la cumple usando una expresión lambda que viene de la interfaz funcional CalculadorDescuento. Si se quiere agregar otro descuento, se crea una clase nueva que cumpla ReglaDescuento y no hay que cambiar nada de lo anterior.

## Requisitos para ejecutarlo

Java 17 o superior, MySQL funcionando en el computador y el conector de MySQL (mysql-connector-j) dentro de la carpeta lib. No se usa ningún framework.

## Preparar la base de datos

Abre MySQL Workbench, entra a tu conexión local y ejecuta esta línea:

```sql
CREATE DATABASE cafeteria;
```

Después abre el archivo persistencia/BaseDatos.java y cambia el texto INGRESA_TU_CLAVE por la contraseña de tu usuario de MySQL. Si tu usuario o tu puerto son distintos de root y 3306, cámbialos ahí mismo.

## Compila y ejecuta el archivo Main.java