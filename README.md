# 💱 Conversor de Monedas 

Este es un conversor de monedas desarrollado en Java como parte del Challenge de Alura Latam y el programa Oracle Next Education (ONE). 
La aplicación permite a los usuarios convertir valores entre diferentes divisas utilizando tasas de cambio obtenidas en tiempo real a 
través de una API externa.

![Conversor_Monedas](Conversor_Monedas.jpg)

## ✨ Características Principales

-   **Conversión de Divisas:** Realiza conversiones entre un amplio listado de monedas.
-   **Tasas de Cambio Reales:** Utiliza la API de [ExchangeRate-API](https://www.exchangerate-api.com/) para obtener datos actualizados.
-   **Interfaz de Consola:** Aplicación interactiva y fácil de usar directamente desde la terminal.
-   **Listado de Monedas:** Muestra una tabla con todos los códigos de moneda disponibles para la conversión.
-   **Configuración Externa:** Gestiona la API Key de forma segura a través de un archivo de propiedades, sin exponerla en el código fuente.

## 🛠️ Tecnologías Utilizadas

-   **Java 17+**
-   **Gson:** Para la manipulación y parseo de objetos JSON.
-   **Java HTTP Client:** Para realizar las peticiones a la API.
-   **ExchangeRate-API:** Como proveedor de los datos de tasas de cambio.

## 📂 Estructura del Proyecto

El proyecto sigue una arquitectura limpia y organizada para separar responsabilidades:

└── Conversor_de_monedas/
├── lib/
│   └── gson-2.13.1.jar
├── Resources/
│   ├── config.properties
│   └── Listado.json
└── src/
└── com/
└── conversor/
├── config/      (Lógica para cargar configuración)
├── model/       (Clases que representan los datos)
├── service/     (Lógica de negocio y comunicación con la API)
├── ui/          (Manejo de la interfaz de usuario)
└── Main.java    (Punto de entrada de la aplicación)

## 🚀 Cómo Empezar

Sigue estos pasos para configurar y ejecutar el proyecto en tu máquina local.

### Prerrequisitos

-   Tener instalado un **JDK (Java Development Kit)**, versión 17 o superior.
-   Tener [Git](https://git-scm.com/) instalado.
-   Un IDE de Java como [IntelliJ IDEA](https://www.jetbrains.com/idea/) o [Eclipse](https://www.eclipse.org/).

### Instalación y Configuración

1.  **Clona el repositorio:**
    ```bash
    git clone [https://github.com/tu-usuario/tu-repositorio.git](https://github.com/tu-usuario/tu-repositorio.git)
    ```

2.  **Abre el proyecto** en tu IDE preferido (se recomienda IntelliJ IDEA).

3.  **Configura tu API Key:**
    -   Regístrate en [ExchangeRate-API](https://www.exchangerate-api.com/) para obtener una clave gratuita.
    -   Ve a la carpeta `Resources`, abre el archivo `config.properties`.
    -   Reemplaza el valor de `api.key` con tu clave personal.
    ```properties
    api.key=405f772ac7fd658d03a93e16
    api.url=https://v6.exchangerate-api.com/v6/
    ```

4.  **Configura las dependencias en tu IDE:**
    -   Asegúrate de que la carpeta `lib` (con el archivo `gson-2.13.1.jar`) esté añadida como una librería en la estructura del proyecto.
    -   Asegúrate de que la carpeta `src` esté marcada como "Sources Root" y la carpeta `Resources` como "Resources Root".

## ▶️ Cómo Ejecutar la Aplicación

Una vez configurado, simplemente busca el archivo `Main.java` dentro de `src/com/conversor/` y ejecútalo. ¡La aplicación se iniciará en la consola!

---