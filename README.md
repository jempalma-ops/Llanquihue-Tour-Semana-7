![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Semana 7 - Aplicando polimorfismo y colecciones genéricas

## Desarrollo Orientado a Objetos I

## Sistema de Gestión de Servicios Turísticos - Llanquihue Tour

## 👤 Autor del proyecto

- **Nombre completo:** Jemima Palma Lillo
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad de la Semana 7 de la asignatura *Desarrollo Orientado a Objetos I*.

Consiste en la continuación del desarrollo del sistema para la agencia de turismo "Llanquihue Tour", utilizando el lenguaje Java y los principios de la programación orientada a objetos.

El objetivo principal es extender la jerarquía de clases implementada en la Semana 6, incorporando los conceptos de **polimorfismo, colecciones genéricas y sobrescritura de métodos**.

Para ello, se utiliza una colección genérica de tipo `List<ServicioTuristico>`, que permite almacenar diferentes objetos de las subclases `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` en una misma lista.

Además, se implementa el método `mostrarInformacion()` en la superclase y se sobrescribe en cada subclase mediante la anotación `@Override`, permitiendo mostrar la información general y los atributos específicos de cada servicio turístico.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 LlanquihueTourApp/
│
└── src/
    │
    ├── data/
    │   └── GestorServicios.java
    │
    ├── model/
    │   ├── ServicioTuristico.java
    │   ├── RutaGastronomica.java
    │   ├── PaseoLacustre.java
    │   └── ExcursionCultural.java
    │
    └── ui/
        └── Main.java
```

### Clases implementadas

El proyecto contiene seis clases principales:

**1. ServicioTuristico**

Es la superclase que representa los servicios turísticos. Contiene los atributos comunes `nombre` y `duracionHoras`, heredados por las subclases. Además, implementa el método `mostrarInformacion()`, que devuelve la información general de cada servicio.

**2. RutaGastronomica**

Es una subclase de `ServicioTuristico` que representa las rutas gastronómicas. Hereda los atributos de la clase padre e incorpora el atributo `numeroDeParadas`. Sobrescribe el método `mostrarInformacion()` para incluir la cantidad de paradas de cada ruta.

**3. PaseoLacustre**

Es una subclase de `ServicioTuristico` que representa los paseos lacustres. Hereda los atributos comunes e incorpora `tipoEmbarcacion`. Sobrescribe el método `mostrarInformacion()` para mostrar el tipo de embarcación utilizada.

**4. ExcursionCultural**

Es una subclase de `ServicioTuristico` que representa las excursiones culturales. Hereda los atributos de la clase padre e incorpora `lugarHistorico`. Sobrescribe el método `mostrarInformacion()` para identificar el lugar histórico asociado a la excursión.

**5. GestorServicios**

Es la clase encargada de gestionar la colección polimórfica de servicios turísticos. Declara una lista `List<ServicioTuristico>` e incorpora cinco objetos de prueba correspondientes a las distintas subclases.

Además, implementa los métodos `cargarServiciosIniciales()`, para crear y agregar los objetos a la colección; `getListaServicios()`, para retornar la lista; y `mostrarServicios()`, para recorrer la colección mediante un bucle `for-each` e invocar el método `mostrarInformacion()` de cada objeto.

**6. Main**

Es la clase principal encargada de ejecutar el programa. Crea un objeto de tipo `GestorServicios` y llama al método `mostrarServicios()` para visualizar la información de los servicios turísticos en la consola.

---

## 🔗 Relaciones entre clases

El proyecto mantiene la relación de **herencia** implementada en la Semana 6 entre la superclase `ServicioTuristico` y sus tres subclases.

Las clases `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` utilizan la palabra reservada `extends` para heredar los atributos y comportamientos de la clase padre.

En esta actividad se incorpora el **polimorfismo**, utilizando referencias del tipo `ServicioTuristico` para almacenar y recorrer objetos de diferentes subclases dentro de una misma colección.

Asimismo, se implementa la sobrescritura del método `mostrarInformacion()` mediante `@Override`, permitiendo que cada subclase entregue información específica según el tipo de servicio turístico que representa.

---

## ⚙️ Funcionalidades implementadas

- Mantención de la jerarquía de clases mediante herencia.
- Implementación del método `mostrarInformacion()` en la superclase.
- Sobrescritura del método `mostrarInformacion()` en las tres subclases mediante `@Override`.
- Declaración de una colección genérica `List<ServicioTuristico>`.
- Inicialización de la colección mediante `ArrayList`.
- Creación de cinco objetos de prueba combinando las distintas subclases.
- Incorporación de objetos a la colección mediante el método `add()`.
- Implementación de un método para cargar los servicios turísticos iniciales.
- Uso de un bucle `for-each` para recorrer la colección.
- Aplicación de polimorfismo mediante referencias de la superclase.
- Visualización de la información general y específica de cada servicio turístico por consola.

---

## 🖥️ Ejecución del programa

Al ejecutar la clase `Main`, el sistema muestra en consola los cinco servicios turísticos almacenados en la colección.

Los resultados corresponden a las siguientes categorías:

- Rutas gastronómicas.
- Paseos lacustres.
- Excursiones culturales.

Cada servicio muestra su nombre, duración y los atributos específicos correspondientes a su subclase.

El recorrido se realiza mediante un bucle `for-each`, invocando el método sobrescrito `mostrarInformacion()` desde una referencia de tipo `ServicioTuristico`.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clonar el repositorio desde GitHub.
2. Abrir el proyecto en IntelliJ IDEA.
3. Verificar que la carpeta `src` contenga los paquetes `data`, `model` y `ui`.
4. Verificar que las clases estén ubicadas en sus respectivos paquetes.
5. Ubicar el archivo `Main.java` dentro del paquete `ui`.
6. Ejecutar el método `main`.
7. Visualizar en la consola la información de los cinco servicios turísticos.

---

**Repositorio GitHub:** (https://github.com/jempalma-ops/Llanquihue-Tour-Semana-7.git)

**Fecha de entrega:** 07/12/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Semana 7 - Actividad Formativa 5
