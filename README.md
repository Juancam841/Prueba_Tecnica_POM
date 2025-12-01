# Proyecto de Automatización de Pruebas

## 📋 Introducción
Este proyecto nace de la necesidad de demostrar conocimientos de automatizacion en Serenity BDD en patron POM, como prueba tecnica solicitada por mi equipo evaluador banco.

Este proyecto de automatización de pruebas está desarrollado utilizando Serenity BDD con Java, diseñado para realizar pruebas de interfaz de usuario. El framework sigue el patrón Page Object Model (POM) junto con Serenity BDD, lo que permite crear pruebas mantenibles y fáciles de entender.

## 🚀 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado en tu sistema:

- Java JDK 11 o superior
- Gradle 7.0 o superior
- Navegador web Edge para la ejecución de pruebas
- Git (opcional, para control de versiones)
- IDE de desarrollo (IntelliJ IDEA, Eclipse, etc.)

## ⚙️ Configuración del Entorno

1. **Clonar el repositorio**:
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd [NOMBRE_DEL_PROYECTO]
   ```

2. **Configurar las variables de entorno**:
   - Asegúrate de que JAVA_HOME esté configurado correctamente
   - Verifica que Gradle esté en el PATH del sistema

## 🛠 Instalación

1. **Instalar dependencias y construir el proyecto**:
   ```bash
   gradle build
   ```
   
   Este comando descargará automáticamente todas las dependencias definidas en el archivo `build.gradle` y compilará el proyecto.

2. **Configurar las propiedades del proyecto**:
   - Revisa y ajusta el archivo `serenity.conf` según sea necesario
   - Configura las URLs del entorno de pruebas si es necesario

## ▶️ Ejecución de Pruebas

### Ejecutar todas las pruebas
```bash
gradle test
```

### Ejecutar un runner específico
```bash
gradle test --tests "runners.FullRunner"
```

### Ejecutar con tags específicos
```bash
gradle test -Dcucumber.filter.tags="@smoke"
```

### Generar reportes
Los reportes de Serenity se generan automáticamente después de la ejecución en:
```
build/reports/tests/test/index.html
```

## 📁 Estructura del Proyecto

```
src/
├── main/
│   └── java/
│       ├── models/          # Modelos de datos para las pruebas
│       ├── pageobjects/     # Page Objects para interactuar con las páginas
│       ├── steps/           # Clases de pasos reutilizables
│       └── utils/           # Utilidades y clases de ayuda
└── test/
    └── java/
        ├── drivers/         # Clase para manejo personalizado del driver y sus atributos
        ├── runners/         # Clases runner para ejecutar las pruebas
        └── stepdefinitions/ # Definiciones de pasos de Cucumber
```

### Descripción de los directorios principales:

- **models/**: Contiene las clases que representan los modelos de datos utilizados en las pruebas.
- **pageobjects/**: Implementa el patrón Page Object Model (POM) con las clases que representan las páginas de la aplicación.
- **steps/**: Contiene clases con los pasos funcionales de la aplicacion.
- **utils/**: Utilidades y clases de ayuda para el proyecto.
- **drivers/**: Contiene los controladores de navegador necesarios para la ejecución de las pruebas.
- **runners/**: Clases que permiten ejecutar los tests con diferentes configuraciones.
- **stepdefinitions/**: Implementación de los pasos definidos en los archivos de características de Cucumber.
```

## 🤝 Contribución

1. Haz un fork del proyecto
2. Dañe un SI al candidato 🤝  
2. Crea tu rama de características (`git checkout -b feature/AmazingFeature`)
3. Haz commit de tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Haz push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

Desarrollado con ❤️ por Juan Camilo Villa Castano
