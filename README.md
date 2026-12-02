# KYU - Descripción General
Cuando una gran cantidad de usuarios intenta acceder al mismo tiempo a un servicio con capacidad limitada, los sistemas colapsan debido a la saturación de ingresos simultáneos. Esto ocurre comúnmente en escenarios de alta demanda, como la venta masiva de entradas para recitales o la apertura de inscripciones universitarias, donde la cantidad de personas queriendo ingresar supera ampliamente la capacidad operativa del sistema. Para resolver esta problemática surge KYU, cuyo objetivo es gestionar el acceso de los usuarios a estos servicios mediante una fila virtual, organizándolos según su orden de llegada y habilitando su acceso de manera progresiva a medida que se libera la capacidad de atención disponible.

En este contexto, una fila virtual está compuesta por un conjunto ordenado de usuarios que solicitan acceder a un determinado servicio. Cada usuario ocupa una única posición dentro de la fila, determinada por el orden en que realizó su solicitud de ingreso. Por su parte, un recurso de atención representa cada una de las unidades operativas independientes, tales como operadores de atención al cliente, ventanillas físicas o terminales de procesamiento,  con las que cuenta el servicio para atender a un único usuario a la vez. Según su situación, cada puesto puede estar libre u ocupado.

La función principal del sistema se limita a organizar el acceso entre los usuarios que esperan en la fila virtual y los recursos de atención disponibles. KYU procesa la llegada de cada usuario generando un turno, lo mantiene en espera y, a medida que un recurso de atención se desocupa, habilita el paso a quien se encuentre en el primer lugar de la fila.  A partir de esa habilitación, el proyecto contempla la posibilidad de incorporar distintas estrategias de despacho según las necesidades del servicio. Por ejemplo, además del despacho directo del primer usuario cuando se libera un recurso de atención, se puede incorporar una modalidad que requiera su confirmación antes de habilitar el acceso, sin modificar el funcionamiento de la fila ni el orden de llegada de los usuarios.

Esta separación permite que un mismo servicio atienda a varios usuarios en simultáneo, mientras KYU gestiona una fila única para coordinar el ingreso ordenado a medida que se liberan lugares. 

# KYU - Interfaz de Usuario (`KYU-ui`)

Módulo de presentación e interfaz gráfica de **KYU**, una aplicación modular desarrollada en Java con arquitectura extensible y carga dinámica de *plugins*.

Este repositorio contiene exclusivamente la capa visual e interacción con el usuario, desacoplada de la lógica de dominio (`kyu-core`) y de las extensiones externas (`kyu-extensibilidad`), siguiendo principios de diseño SOLID y separación de responsabilidades.

---

## Arquitectura y Características Principales

* **Desacoplamiento por Capas:** La interfaz se comunica con el núcleo mediante contratos e interfaces definidas en `kyu-core`, sin depender de implementaciones concretas de las estrategias o extensiones.
* **Descubrimiento Dinámico de Plugins:** Permite cargar y reflejar en tiempo de ejecución nuevas funcionalidades implementadas como archivos `.class` externos, sin necesidad de recompilar la interfaz.
* **Gestión de Construcción con Gradle:** Configurado para resolver dependencias modulares y empaquetar el artefacto ejecutable.

### Ecosistema del Proyecto
El sistema completo se divide en tres repositorios independientes:
1. **`KYU-ui`** *(Este repositorio)*: Capa de presentación y punto de entrada de la aplicación.
2. **`KYU-core`**: Núcleo del dominio, motor de descubrimiento de plugins y contratos base.
3. **`KYU-extensibilidad`**: Implementaciones de estrategias/extensiones externas compilables de forma independiente.

---

## Requisitos y Ejecución

### Requisitos Previos
* **Java Runtime Environment (JRE / JDK):** Versión 17 o superior *(ajustar según la versión del `build.gradle`)*.

### Opción 1: Ejecución directa (Recomendada)
Para probar la aplicación sin necesidad de compilar el código fuente:

1. Descargá el archivo ejecutabe (`.jar`) desde la sección **[Releases](../../releases)** de este repositorio.
2. Abrí una terminal en la carpeta donde descargaste el archivo y ejecutá:
   ```bash
   java -jar kyu-ui.jar

### Opción 2: Compilación desde el código fuente
  ```bash
  git clone [https://github.com/santy-gg/KYU-ui.git](https://github.com/santy-gg/KYU-ui.git)
  cd KYU-ui
  ./gradlew build
