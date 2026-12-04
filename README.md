# Reloj Digital con Alarma

## Descripción

Proyecto desarrollado en Java Swing que implementa un componente gráfico reutilizable de reloj digital con función de alarma.

El componente se puede incorporar a otras interfaces Java Swing y permite consultar la hora actual, cambiar el formato horario y programar una alarma.

## Funcionalidades

- Mostrar la hora actual y actualizarla cada segundo.
- Elegir entre formato de 12 o 24 horas.
- Activar o desactivar la alarma.
- Configurar la hora y los minutos de la alarma.
- Personalizar el mensaje que aparece cuando se activa la alarma.
- Generar un evento cuando llega la hora programada.

**Importante:** La alarma utiliza el formato de 24 horas (de 0 a 23), independientemente del formato visual del reloj.

## Estructura del proyecto

```text
kartibou_mohamed_amine_SPDVI_UD03/
└── src/main/java/
    └── cat/paucasesnovescifp/ifc32a/
        ├── componentes/
        │   ├── RelojDigital.java
        │   ├── AlarmaEvent.java
        │   └── AlarmaListener.java
        └── prova/
            └── FrmProva.java
```

## Clases principales

| Clase | Descripción |
|---|---|
| `RelojDigital` | Componente Swing que muestra la hora y gestiona la alarma. |
| `AlarmaEvent` | Evento que contiene el mensaje de la alarma. |
| `AlarmaListener` | Interfaz para recibir los eventos de alarma. |
| `FrmProva` | Ventana de prueba para comprobar el funcionamiento del componente. |

## Tecnologías utilizadas

- Java 24
- Java Swing
- Maven
- Apache NetBeans

## Cómo ejecutar el proyecto

1. Abrir el proyecto en Apache NetBeans.
2. Esperar a que Maven cargue las dependencias.
3. Ejecutar la clase `FrmProva`.
4. Probar los formatos horarios y programar una alarma.

## Generar el JAR

Para generar el archivo JAR, ejecutar en la terminal del proyecto:

```bash
mvn clean package
```

El archivo generado se encuentra en la carpeta `target`.

## Autor

**Mohamed Amine Kartibou**

Proyecto realizado como práctica de desarrollo de componentes Java Swing.
