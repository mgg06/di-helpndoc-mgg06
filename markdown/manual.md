# Manual de GymFit Manager

## Contenido

- [Introducción](#Introduccion)
- [Requisitos e instalación](#Instalacion)
- [Primeros pasos](#PrimerosPasos)
- [Uso de la aplicación](#Uso)
  - [Dar de alta a un socio](#AltaSocio)

<a id="Introduccion"></a>

## Introducción

GymFit Manager reúne el alta y el listado de socios en la misma ventana. En recepción puedes abrir una ficha, cambiar su cuota y comprobar el resultado en la tabla. Este manual corresponde a la versión 1.0.0. Para practicar, utiliza nombres y datos de ejemplo: las fichas se guardan en el ordenador

GymFit Manager - 1.0.0

![Introducción](../capturas/principal.png)

[Requisitos e instalación](#Instalacion) | [Primeros pasos](#PrimerosPasos)

<a id="Instalacion"></a>

## Requisitos e instalación

1. Descomprime el proyecto en una carpeta donde puedas guardar archivos. Al abrirla encontrarás pom.xml, src y mvnw.cmd

2. En IntelliJ IDEA, abre pom.xml como proyecto Maven. Selecciona un JDK 17 o superior y deja que Maven cargue las dependencias de JavaFX. Para la primera descarga necesitas conexión

3. En la ventana Maven, despliega Plugins, después javafx y ejecuta javafx:run. También puedes abrir PowerShell en la carpeta de pom.xml y escribir .\mvnw.cmd javafx:run con JAVA_HOME configurada para el JDK

4. Comprueba que se abre la ventana "GymFit Club | Recepción". En la primera ejecución aparecen cuatro fichas de demostración. Si vuelves otro día, abre el proyecto desde la misma carpeta para seguir usando su archivo datos/socios.xml

[Primeros pasos](#PrimerosPasos)

<a id="PrimerosPasos"></a>

## Primeros pasos

Antes de rellenar el formulario, busca al socio con Ctrl+F. Prueba a escribir solo parte de un apellido. Si aparece su ficha, haz doble clic en la fila para editarla. Si vas a registrar a otra persona, pulsa Ctrl+N y comprueba que el botón dice "Guardar socio". Cuando dice "Guardar cambios", todavía estás editando la ficha anterior

Pulsa F1 con el cursor en el buscador para abrir la ayuda de búsqueda. Si estás en el campo IBAN, F1 abre la explicación de los avisos de validación

GymFit Manager - 1.0.0

![Primeros pasos](../capturas/04-formulario.png)

[Dar de alta a un socio](#AltaSocio)

<a id="Uso"></a>

## Uso de la aplicación

En un turno de recepción puedes encontrarte tres situaciones. Para una primera inscripción, abre un alta. Si una persona cambia de cuota, busca y edita su ficha. Cuando deja el gimnasio, puedes darla de baja y conservar sus datos para cuando vuelva. La columna Estado permite comprobar qué ha pasado con la inscripción

[Dar de alta a un socio](#AltaSocio)

<a id="AltaSocio"></a>

## Dar de alta a un socio

1. Pulsa Ctrl+N. Escribe Socio en el nombre y Ejemplo en los apellidos

2. Introduce 01/01/2000 como fecha de nacimiento o elígela en el calendario. Selecciona Sevilla en la lista de provincias

3. Elige la cuota Joven y marca Spinning. Solo puedes elegir una cuota, aunque puedes marcar varias clases. Para este ejemplo deja el IBAN vacío

4. Revisa el resumen y pulsa "Guardar socio". La aplicación quita el filtro de búsqueda, selecciona la nueva fila y muestra un aviso con el nombre guardado

![Dar de alta a un socio](../capturas/03-alta-guardada.png)
