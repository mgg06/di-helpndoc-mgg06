# Manual de GymFit Manager

## Contenido

- [Introducción](#Introduccion)
- [Requisitos e instalación](#Instalacion)
- [Primeros pasos](#PrimerosPasos)
- [Uso de la aplicación](#Uso)
  - [Dar de alta a un socio](#AltaSocio)
  - [Corregir un aviso](#Validaciones)
  - [Buscar y editar una ficha](#BuscarSocios)
  - [Bajas y reactivaciones](#Bajas)
  - [Eliminar y deshacer](#Deshacer)
- [Preguntas frecuentes](#FAQ)
- [Acerca de](#AcercaDe)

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

[Dar de alta a un socio](#AltaSocio) | [Buscar y editar una ficha](#BuscarSocios)

<a id="Uso"></a>

## Uso de la aplicación

En un turno de recepción puedes encontrarte tres situaciones. Para una primera inscripción, abre un alta. Si una persona cambia de cuota, busca y edita su ficha. Cuando deja el gimnasio, puedes darla de baja y conservar sus datos para cuando vuelva. La columna Estado permite comprobar qué ha pasado con la inscripción

[Dar de alta a un socio](#AltaSocio) | [Buscar y editar una ficha](#BuscarSocios) | [Bajas y reactivaciones](#Bajas) | [Eliminar y deshacer](#Deshacer)

<a id="AltaSocio"></a>

## Dar de alta a un socio

1. Pulsa Ctrl+N. Escribe Socio en el nombre y Ejemplo en los apellidos

2. Introduce 01/01/2000 como fecha de nacimiento o elígela en el calendario. Selecciona Sevilla en la lista de provincias

3. Elige la cuota Joven y marca Spinning. Solo puedes elegir una cuota, aunque puedes marcar varias clases. Para este ejemplo deja el IBAN vacío

4. Revisa el resumen y pulsa "Guardar socio". La aplicación quita el filtro de búsqueda, selecciona la nueva fila y muestra un aviso con el nombre guardado

![Dar de alta a un socio](../capturas/03-alta-guardada.png)

[Corregir un aviso](#Validaciones) | [Buscar y editar una ficha](#BuscarSocios)

<a id="Validaciones"></a>

## Corregir un aviso

Si una fecha como 31/02/2003 impide guardar el alta, corrige el día en el mismo formulario. También se rechazan fechas futuras. El nombre admite hasta 80 caracteres y los apellidos hasta 120. Si introduces un IBAN, debe ser español, tener 24 caracteres una vez retirados los espacios y superar la comprobación de los dígitos de control

Cuando coinciden el nombre completo y la fecha de nacimiento con los de otra ficha, busca esa persona antes de intentarlo otra vez. El programa reconoce el mismo nombre aunque cambies las mayúsculas o quites las tildes

![Corregir un aviso](../capturas/02-error-validacion.png)

[Dar de alta a un socio](#AltaSocio) | [Preguntas frecuentes](#FAQ)

<a id="BuscarSocios"></a>

## Buscar y editar una ficha

1. Pulsa Ctrl+F y escribe parte del nombre o de los apellidos. Para encontrar la ficha de Socio Ejemplo puedes buscar ejemplo

2. Haz doble clic en su fila o selecciónala y pulsa Intro. Verifica el nombre que aparece en el formulario

3. Cambia la cuota o las clases y pulsa "Guardar cambios". Si necesitas otra alta, pulsa Ctrl+N antes de introducir sus datos

4. Para copiar el nombre completo, abre el menú de la fila con el botón derecho y elige "Copiar nombre". Para volver a ver el listado completo, borra el texto del buscador

![Buscar y editar una ficha](../capturas/05-edicion.png)

[Bajas y reactivaciones](#Bajas) | [Eliminar y deshacer](#Deshacer)

<a id="Bajas"></a>

## Bajas y reactivaciones

1. Localiza la ficha y abre el menú de su fila. Elige "Dar de baja" y comprueba el nombre del aviso

2. Confirma la baja y revisa la columna Estado. La fila sigue en la tabla con el estado Baja

3. Si la persona vuelve al gimnasio, abre el menú de esa misma fila y elige "Reactivar socio". Comprueba que su estado vuelve a ser Activo

[Eliminar y deshacer](#Deshacer)

<a id="Deshacer"></a>

## Eliminar y deshacer

Selecciona la ficha y pulsa Supr. Antes de confirmar, lee el nombre que aparece en el aviso. "Volver" te devuelve al listado. Si confirmas, la fila desaparece

Si has eliminado una ficha por error, pulsa Ctrl+Z antes de guardar otro cambio o cerrar la aplicación. La ficha vuelve a la tabla y la recuperación también se guarda en el archivo de socios. Deshacer solo conserva la última operación guardada de esa sesión

[Buscar y editar una ficha](#BuscarSocios)

<a id="FAQ"></a>

## Preguntas frecuentes

¿Por qué me pide descartar cambios? Hay datos escritos en el formulario que todavía no has guardado. Pulsa "Volver" si quieres conservarlos, guarda la ficha y después cambia de tarea

¿Vaciar el formulario borra un socio? Las fichas de la tabla se conservan. Se pierden los cambios pendientes del formulario si confirmas que quieres limpiarlo

¿Por qué veo menos fichas? Revisa el buscador. Mientras tenga texto, la tabla solo muestra los nombres que contienen ese fragmento

¿Tengo que rellenar el IBAN? Puedes dejarlo vacío y añadirlo más adelante con "Editar ficha"

¿Qué hago si falla el guardado? Mantén abierto el formulario. Comprueba que queda espacio y que tienes permiso de escritura en la carpeta de datos. Después vuelve a pulsar Guardar

[Corregir un aviso](#Validaciones) | [Eliminar y deshacer](#Deshacer)

<a id="AcercaDe"></a>

## Acerca de

GymFit Manager se desarrolló para la práctica de Desarrollo de Interfaces de 2.º de DAM. La aplicación está pensada para practicar tareas de recepción con datos ficticios. El manual acompaña a la versión 1.0.0

Autora: Marta González González

Palabra del día:

GymFit Manager - 1.0.0

[Introducción](#Introduccion)
