# ICC-Practica03-EGalicia

# ICC-Practica03-EGalicia

- Autor: Galicia Rosas Emanuel Tonahuayoltzin
- Introducción a Ciencias de la Computación
- Profesor: Salvador López Mendoza
- Ayudante: Yanahí Demerio Torres
- Ayudante de Laboratorio: Rosa Victoria Villa Padilla

Fecha de entrega: 7 de Diciembre del 2026.

---

Se elaboraron dos clases. La clase Mensaje.java representa un mensaje de voz y la clase Contestadora.java es un programa que simula una contestadora telefonica.

## Estructura del Proyecto

```shell
.
├── EGalicia
│   └── practica03
│       └── src
│           └── icc
│               ├── Mensaje.java
│               └── Contestadora.java
└── README.md
```

---

## Clase Mensaje.java

La clase Mensaje representa un mensaje de la contestadora. Guarda el texto del mensaje y si este ya fue escuchado o no.

### Metodos

- Constructores: Incluye dos constructores (con el texto del mensaje como parametro y sin parametros, que pide el texto al usuario por teclado). En ambos casos el mensaje se crea como no escuchado.
- Acceso: `obtenerMensaje`, `obtenerEscuchado`, `cambiarMensaje` y `cambiarEscuchado`.
- Escucha: `escuchar` (regresa el texto y marca el mensaje como escuchado) y `fueEscuchado`. Para mas informacion revisar [Documentacion javadoc](#documentacion).

### Caracteristicas

- Un mensaje nuevo siempre inicia como no escuchado.
- `obtenerMensaje` no marca el mensaje como escuchado, solo `escuchar` lo hace.

### Compilar y Ejecutar

- Compilar: `javac Mensaje.java`
- Ejecutar: no tiene `main()`, se utiliza desde la clase Contestadora.

---

## Clase Contestadora.java

Esta clase es un simulador de contestadora telefonica. Guarda una cantidad fija de mensajes (10 por defecto) y muestra un menu en consola para agregarlos y escucharlos.

### Metodos

- Constructores: Incluye dos constructores (sin parametros, con capacidad de 10 mensajes, y con la capacidad como parametro). Si la capacidad no es positiva, se le pide al usuario otro valor hasta que sea valido.
- Mensajes: `agregarMensaje`, `escucharMensaje` (el mensaje reciente) y `escucharMensajes` (todos los mensajes sin escuchar).
- Menu: `opciones` muestra el menu y regresa la opcion elegida. Para mas informacion revisar [Documentacion javadoc](#documentacion).

### Caracteristicas

- Para funcionar es necesario tener la clase Mensaje.
- Un mensaje nuevo se guarda en la primera posicion vacia o en la primera que tenga un mensaje ya escuchado (lo reemplaza). Si no hay espacio, se avisa que la contestadora esta llena.
- El mensaje reciente es el ultimo mensaje sin escuchar segun su posicion en la contestadora.
- Se asume que las opciones del menu se introducen como numeros enteros.
- Para salir del programa se elige la opcion 4.

### Compilar y Ejecutar

Para compilar `javac Contestadora.java` es necesario tener `Mensaje.java`

- Compilar: `javac Contestadora.java`
- Ejecutar: `java Contestadora`

### Demo

```shell
javac Contestadora.java && java Contestadora
El número de mensajes ingresado no es valido, ingrese un numero valido
5
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1

Introduce Mensaje --> Hola, llamo mas tarde

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 2

Mensaje: Hola, llamo mas tarde

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 4
```

## Documentacion

El codigo esta documentado con el formato javadoc.
Para obtener la documentacion de las tres clases se utiliza el siguiente comando en el directorio donde estan los archivos `Mensaje.java` y `Contestadora.java`:
`javadoc -d docs Contestadora.java Mensaje.java`

- Ese comando crea un nuevo directorio `docs` en donde se guardará la documentacion.
- Para ver la documentacion utilizamos un navegador y abrimos el `index.html` con el navegador de preferencia. Ejemplo: `zen docs/index.html`
