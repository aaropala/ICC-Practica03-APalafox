# 📚 ICC - Práctica 03 | APalafox
## 📝 Descripción

Repositorio correspondiente a la **Práctica 03** de la asignatura de Introducción a las Ciencias de la Computación (ICC).
Profesor: Salvador López Mendoza
Ayudante de laboratorio: Rosa Victoria Villa Padilla
Ayudante: Yanahí Demetrio Torres

El proyecto contiene dos clases desarrolladas en Java enfocadas en la manipulación de arreglos de objetos mediante la simulación de una contestadora telefónica con capacidad para almacenar, consultar y marcar mensajes como escuchados.

## 🚀 Contenido

### 1. ✉️ Clase `Mensaje`

Modela un mensaje telefónico individual, almacenando su contenido textual y el estado que indica si ya fue reproducido.

**Funcionalidades principales:**
- Inicialización de mensajes mediante constructor por omisión o recibiendo el contenido textual.
- Consulta y modificación del contenido y del estado de lectura del mensaje.
- Reproducción del mensaje devolviendo su cuerpo de texto y marcándolo automáticamente como escuchado.
- Verificación del estado actual de lectura mediante `fueEscuchado()`.

### 2. 📞 Clase `Contestadora`

Simula el funcionamiento de una contestadora telefónica utilizando un arreglo de objetos `Mensaje`.

**Funcionalidades principales:**
- Inicialización con capacidad por omisión para 10 mensajes o con una capacidad personalizada.
- Almacenamiento de nuevos mensajes en la primera casilla disponible (nula o ya escuchada).
- Notificación cuando la contestadora se encuentra llena.
- Consulta y reproducción del mensaje más reciente sin escuchar.
- Consulta y reproducción secuencial de todos los mensajes pendientes, indicando el total de mensajes escuchados.
- Menú interactivo en consola para gestionar la contestadora.

## 📂 Estructura del proyecto

```text
ICC-Practica03-APalafox/
│
├── APalafox/
│   └── practica03/
│       └── src/
│           └── icc/
│               ├── Mensaje.java
│               └── Contestadora.java
│
└── README.md
```

## ⚙️ Tecnologías utilizadas

- **Lenguaje:** Java
- **Entrada de datos:** `Scanner`
- **Paradigma:** Programación orientada a objetos.
- **Entorno de ejecución:** Java Virtual Machine (JVM).

## ▶️ Ejecución

Es necesario contar con el JDK de Java instalado.

Desde la carpeta `src/icc/`, compilar los archivos:

```bash
javac Mensaje.java Contestadora.java
```

Ejecutar la clase `Contestadora`:

```bash
java Contestadora
```
Ejecutado en openjdk 21.0.13 2026-10-20

## 📐 Fundamentos aplicados

Durante el desarrollo se utilizaron conceptos fundamentales de programación:

- Arreglos unidimensionales de objetos.
- Clases y objetos.
- Atributos y métodos.
- Encapsulamiento.
- Sobrecarga de constructores.
- Estructuras condicionales.
- Ciclos de repetición.
- Validación de datos y control de estados.

## 👨‍💻 Autor

**Aarón Palafox Solís**

Estudiante de la Universidad Nacional Autónoma de México (UNAM).

---

<p align="center">
  <i>UNAM · Introducción a las Ciencias de la Computación</i>
  <br/>
  <b>Práctica 03</b>
</p>