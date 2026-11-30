# Ejercicio 2.E1.06 – Gestor de temas de una aplicación

## 1. Descripción

Este ejercicio implementa el patrón de diseño **Singleton** para administrar los temas visuales de una aplicación.

El problema planteado consiste en mantener una apariencia uniforme en las distintas secciones de un sistema. Para lograrlo, se utiliza un único gestor de temas que permite cambiar entre el modo claro y el modo oscuro, haciendo que todas las vistas compartan la misma configuración visual.

## 2. Objetivo

Implementar el patrón Singleton para garantizar que todas las vistas de la aplicación utilicen una única instancia del gestor de temas, manteniendo sincronizados los colores de fondo y texto.

## 3. Estructura del proyecto

| Clase | Responsabilidad |
|---|---|
| `GestorTemas` | Administra el tema actual, los colores y la cantidad de cambios realizados. Garantiza que exista una única instancia. |
| `VistaPrincipal` | Muestra los colores correspondientes al tema actual en la vista principal. |
| `VistaPerfil` | Consulta el gestor y muestra los colores correspondientes al tema seleccionado. |
| `VistaConfiguracion` | Permite seleccionar un tema y muestra su configuración visual. |
| `Main` | Ejecuta las pruebas y demuestra cómo las distintas vistas comparten la misma configuración. |

## 4. Funcionamiento

Al ejecutar el programa, se realizan las siguientes operaciones:

1. Se obtiene la instancia de `GestorTemas`, que inicialmente configura la aplicación con el tema claro.
2. Se muestran los colores de fondo y texto en las vistas principal, perfil y configuración.
3. Desde la vista de configuración se selecciona el tema oscuro.
4. Las distintas vistas consultan nuevamente el gestor y muestran los colores correspondientes al nuevo tema.
5. Se utiliza el método `alternarTema()` para volver a cambiar entre el modo claro y el oscuro.
6. Se intenta seleccionar un tema inexistente, llamado `Azul`. El sistema rechaza la operación y conserva el tema actual.
7. Finalmente, se obtienen dos referencias al gestor y se comprueba mediante el operador `==` que ambas corresponden al mismo objeto. También se muestra la cantidad de cambios de tema realizados.

## 5. Patrón de diseño aplicado: Singleton

La clase `GestorTemas` implementa el patrón Singleton mediante los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia de la clase.
- **Constructor privado:** impide que otras clases creen objetos directamente mediante `new`.
- **Método `obtenerInstancia()`:** crea el gestor la primera vez que se solicita y devuelve siempre la misma instancia.
- **Sincronización (`synchronized`):** protege los métodos que consultan o modifican la configuración visual frente a posibles accesos simultáneos.

De esta manera, todas las vistas acceden al mismo gestor y mantienen una configuración visual uniforme.

## 6. Administración de los temas

El gestor permite trabajar con dos temas:

| Tema | Color de fondo | Color del texto |
|---|---|---|
| Claro | `#FFFFFF` | `#000000` |
| Oscuro | `#121212` | `#FFFFFF` |

Para administrar la configuración se utilizan los siguientes métodos:

- `cambiarTema()`: permite seleccionar el tema claro u oscuro. No acepta valores diferentes.
- `alternarTema()`: cambia automáticamente del tema claro al oscuro o viceversa.
- `getTemaActual()`: devuelve el tema seleccionado.
- `getColorFondo()`: devuelve el color de fondo.
- `getColorTexto()`: devuelve el color del texto.
- `getCantidadCambios()`: devuelve la cantidad de cambios de tema realizados.
- `aplicarColores()`: método privado que establece los colores correspondientes al tema seleccionado.

## 7. Conceptos aplicados

- Patrón de diseño Singleton.
- Atributos y métodos estáticos.
- Constructor privado.
- Encapsulamiento.
- Métodos de acceso (*getters*).
- Validación de datos.
- Sincronización de métodos.
- Uso compartido de una única instancia entre distintas clases.

## 8. Aplicación del patrón Singleton

El uso de una única instancia permite que las diferentes vistas de la aplicación consulten y utilicen la misma configuración visual.

Por ejemplo, cuando el usuario selecciona el tema oscuro desde la vista de configuración, las vistas principal y perfil también reflejan ese cambio sin necesidad de crear nuevos gestores.

## 9. Ejecución

El proyecto puede ejecutarse desde IntelliJ IDEA abriendo la clase `Main` y seleccionando la opción **Run**.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E1.06](Compilado.2.E1.06.png)