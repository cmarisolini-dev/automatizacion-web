# 🌐 Automatización Web – Demoblaze

Framework de automatización de pruebas funcionales de extremo a extremo desarrollado con **Java 17, Maven, Serenity BDD, Cucumber, Selenium WebDriver y Screenplay**. Permite validar los principales flujos de interacción de la plataforma Demoblaze, incluyendo autenticación, navegación por categorías, consulta de productos, gestión del carrito de compras y proceso de compra.

**🌍 Aplicación bajo prueba:** [Demoblaze](https://www.demoblaze.com/)

---

## 🛠️ Tecnologías

| **Tecnología**          | **Versión**                 |
| ----------------------- | --------------------------- |
| Java JDK                | 17                          |
| Serenity BDD            | 4.0.3                       |
| Serenity Cucumber       | 4.0.3                       |
| Serenity Screenplay     | 4.0.3                       |
| Selenium WebDriver      | Gestionado por Serenity     |
| JUnit                   | 4.13.2                      |
| Maven                   | 3.x                         |
| Cucumber                | Integrado con Serenity BDD  |
| Google Chrome           | Navegador de ejecución      |

## 🛒 Funcionalidades automatizadas

| **Código** | **Funcionalidad**          | **Descripción**                                                        |
| ---------- | -------------------------- | ---------------------------------------------------------------------- |
| F01        | Inicio de sesión válido    | Verifica el acceso con credenciales correctas.                         |
| F02        | Inicio de sesión inválido  | Valida el rechazo de credenciales incorrectas y campos vacíos.         |
| F03        | Navegación por categorías  | Comprueba la visualización de productos en Phones, Laptops y Monitors. |
| F04        | Detalle de productos       | Verifica nombre, precio, descripción e imagen del producto.            |
| F05        | Agregar productos          | Comprueba la incorporación de productos al carrito.                    |
| F06        | Eliminar productos         | Verifica la eliminación de productos y la actualización del carrito.  |
| F07        | Proceso de compra          | Valida la compra simulada y el comportamiento ante campos obligatorios.|
| F08        | Cierre de sesión           | Comprueba el cierre de sesión y el retorno al estado de invitado.      |

## 🔎 Incidencias V1 y correcciones V2

Durante la ejecución V1 se obtuvieron los siguientes resultados:

- **20 casos ejecutados.**
- **14 casos aprobados.**
- **6 casos no aprobados.**
- **4 fallos y 2 errores reportados por Failsafe.**
- **1 fallo y 5 errores reportados por Serenity.**

El proyecto compiló correctamente. Las incidencias identificadas permitieron definir ajustes para mejorar el aislamiento y la sincronización durante la ejecución.

| **Incidencia V1** | **Diagnóstico / hipótesis** | **Corrección V2** |
| ----------------- | -------------------------- | ----------------- |
| F01, ejemplo 2: `element not interactable` en `signin2` | Posible sesión autenticada heredada del ejemplo anterior. | Reinicio del navegador por ejemplo y aislamiento de cookies y almacenamiento al iniciar cada caso. |
| F02, contraseña errónea: `User does not exist.` | No se confirmó que la cuenta recién registrada estuviera disponible. | Comprobar el acceso con credenciales válidas, cerrar sesión y luego probar la contraseña incorrecta. Verificar los campos antes de enviar. |
| F05, ejemplos 2 y 3 / F07, negativo ejemplo 2: timeout de carrito | Posible carrito heredado; el registro no muestra el contenido real. | Aislamiento por caso y recuperación de la última lectura completa al agotar la espera, permitiendo comparar los datos reales. |
| F06, conservar otro producto: `stale element reference` | Actualización asíncrona del catálogo. | Esperar la carga inicial, el reemplazo de la lista y la cantidad esperada por categoría. Volver a localizar el enlace cuando el DOM cambie. |

### Criterios de aceptación

- Se mantienen los 20 casos de prueba: 15 positivos y 5 negativos.
- No se modifican los mensajes de error ni los importes esperados.
- El registro original permanece excluido del Runner principal.
- No se modifica el POM ni se eliminan casos de prueba.
- Las correcciones V2 deben validarse mediante una ejecución real.

> **Importante:** Si se presenta una falla en el carrito, se debe revisar la comparación entre los valores esperados y obtenidos, junto con la captura final. Si falla la preparación de la cuenta, no se considera válido un mensaje de usuario inexistente como respuesta a una contraseña incorrecta.


## 🏷️ Tags utilizados

| **Tag** | **Propósito** |
| ------- | ------------- |
| `@SuiteWeb` | Identifica los escenarios incluidos en la suite principal de automatización web. |
| `@F01` | Inicio de sesión válido. |
| `@F02` | Inicio de sesión inválido. |
| `@F03` | Navegación por categorías. |
| `@F04` | Consulta del detalle de productos. |
| `@F05` | Agregar productos al carrito. |
| `@F06` | Eliminar productos del carrito. |
| `@F07` | Proceso de compra. |
| `@F08` | Cierre de sesión. |
| `@Positivo` | Identifica escenarios con resultados esperados exitosos. |
| `@Negativo` | Identifica escenarios que validan respuestas ante datos inválidos o incompletos. |
| `@RegistrarUsuario` | Identifica el escenario independiente de registro de usuario. |
| `@ReferenciaDocente` | Identifica el escenario de registro conservado como referencia, fuera de la suite principal. |

## 🏗️ Arquitectura

El proyecto utiliza el patrón **Screenplay** para organizar las interacciones del usuario con la aplicación web y separar las acciones de las validaciones.

| **Componente** | **Responsabilidad** |
| -------------- | ------------------- |
| `tasks` | Ejecuta las acciones del usuario, como iniciar sesión, seleccionar productos, agregar al carrito y realizar compras. |
| `questions` | Consulta el estado de la aplicación y obtiene información para verificar los resultados de las pruebas. |
| `home` | Contiene las clases que representan las páginas y los elementos de la interfaz web mediante localizadores. |
| `stepdefinition` | Vincula los pasos escritos en Gherkin con las acciones y validaciones implementadas en Java. |
| `features` | Define los escenarios de prueba utilizando lenguaje Gherkin. |
| `utils` | Proporciona utilidades para la generación de datos, sincronización, capturas y configuración de los escenarios. |
| `RunnerTest` | Configura y ejecuta la suite principal de pruebas automatizadas. |
| `RegistroClaseIT` | Ejecuta de forma independiente el escenario de registro de usuario. |


### 🔄 Flujo técnico

```text
                 FEATURE
              (Escenarios Gherkin)
                      │
                      ▼
              STEP DEFINITIONS
           (Definición de los pasos)
                      │
                      ▼
                   ACTOR
             (Patrón Screenplay)
                      │
                      ▼
                   TASKS
            (Acciones automatizadas)
                      │
                      ▼
                   HOME
          (Páginas y localizadores)
                      │
                      ▼
              SELENIUM WEBDRIVER
           (Interacción con el navegador)
                      │
                      ▼
                 DEMOBLAZE
              (Aplicación web)
                      │
                      ▼
                 QUESTIONS
            (Consulta de resultados)
                      │
                      ▼
                 ASSERTIONS
             (Validación esperada)
                      │
                      ▼
                SERENITY BDD
               (Reporte de pruebas)
```

## 📋 Criterios de prueba y datos

- Se generan nombres de usuario únicos para evitar conflictos entre registros de prueba.
- Se utilizan datos de prueba controlados para las operaciones de autenticación y compra.
- Cada escenario inicia con una sesión aislada mediante la limpieza de cookies y almacenamiento del navegador.
- Se verifica la información mostrada en pantalla antes de validar los resultados.
- Se utilizan esperas explícitas para sincronizar las interacciones con los elementos de la aplicación.
- Se comprueba el contenido del carrito y el importe total después de agregar o eliminar productos.
- Se validan las respuestas de la aplicación ante credenciales incorrectas y campos obligatorios vacíos.
- Se capturan evidencias durante la ejecución para facilitar el análisis de resultados.

> **Consideración:** Demoblaze es una plataforma pública de demostración. Las operaciones de registro y compra se utilizan exclusivamente para pruebas automatizadas y no representan transacciones comerciales reales.




## ▶️ Ejecución en Windows

**Requisitos:** JDK 17, Maven, Google Chrome, IntelliJ IDEA y conexión a Internet.

### 1. Abrir el proyecto

Abrir en IntelliJ IDEA la carpeta raíz del proyecto, donde se encuentra el archivo `pom.xml`.

### 2. Configurar RunnerTest

1. En la parte superior derecha de IntelliJ IDEA, hacer clic en **Current File**.
2. Seleccionar **Edit Configurations**.
3. Elegir **JUnit** y crear una nueva configuración.
4. Asignar el nombre `RunnerTest`.
5. En **Class**, seleccionar la clase `RunnerTest`.
6. Verificar que el **JRE** esté configurado con **JDK 17**.
7. Hacer clic en **Apply** y luego en **OK**.

> **Importante:** El proyecto debe ejecutarse con JDK 17 para mantener la compatibilidad con las dependencias configuradas.

### 3. Ejecutar las pruebas

Una vez guardada la configuración, seleccionar `RunnerTest` en la parte superior derecha de IntelliJ IDEA.

Hacer clic en el botón **Run (▶)** para iniciar la ejecución de los escenarios automatizados.

### 4. Generar el reporte Serenity

Una vez finalizada la ejecución:

1. Abrir la ventana **Maven**, ubicada en el lateral derecho de IntelliJ IDEA.
2. Seleccionar **Execute Maven Goal**.
3. Ingresar el siguiente comando:

   ```bash
   mvn serenity:aggregate
   ```

4. Presionar Enter para generar el reporte.

### 5. Consultar los resultados

El reporte generado se encuentra en:

```text
target/site/serenity/index.html
```

Abrir `index.html` en el navegador para visualizar los resultados de las pruebas automatizadas.

## 📊 Reporte Serenity

Serenity BDD genera un reporte HTML con el resumen de ejecución y el detalle de los escenarios automatizados.

El reporte permite consultar:

- **Overall Test Results:** resumen general de los resultados.
- **Test Results:** detalle de los casos ejecutados.
- **Requirements:** organización de las pruebas por funcionalidades.
- **Features:** resultados de los escenarios Gherkin.
- **Screenshots:** capturas asociadas a los pasos de ejecución.

**Ruta del reporte:**

`target/site/serenity/index.html`


## 📸 Evidencias de ejecución

Las evidencias permiten respaldar la ejecución de las pruebas y facilitar el análisis de los resultados.

- Serenity BDD registra capturas de pantalla durante la ejecución de los escenarios.
- Se generan evidencias para documentar el comportamiento de la aplicación.
- Las capturas complementarias se organizan en `docs/evidencias/`.
- Las evidencias deben corresponder a ejecuciones reales del proyecto.

> **Importante:** No se incluyen capturas ni resultados simulados. Las evidencias V2 se incorporarán después de validar la ejecución local.


---

**Proyecto:** Automatización Web – Demoblaze  
**Aplicación bajo prueba:** Demoblaze  
**Framework:** Serenity BDD + Cucumber + Selenium WebDriver + Screenplay

---

🌸✨ Developed by **Leydi Marisol Cruz Ulloa** 👩🏻‍💻💻🌸