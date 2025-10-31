# 🏆 Sistema de Gestión de Torneos Deportivos - Patrón Facade

## 📚 Información Académica
- **Estudiante:** Juan Pablo Gallardo Rojas
- **Materia:** Patrones de Software
- **Semestre:** 4to Semestre
- **Patrón Implementado:** Facade (Fachada)
- **Fecha:** Octubre 2025

---

## 📖 Descripción del Proyecto

Sistema de gestión de torneos deportivos que implementa el **Patrón de Diseño Facade** para simplificar la interacción con múltiples subsistemas complejos relacionados con la organización, administración y seguimiento de competencias deportivas.

El patrón Facade proporciona una interfaz unificada que oculta la complejidad de cinco subsistemas independientes, permitiendo al cliente realizar operaciones complejas con simples llamadas a métodos.

---

## 🎯 Objetivo del Patrón Facade

Proporcionar una interfaz simplificada a un conjunto de interfaces en un subsistema, haciendo que el subsistema sea más fácil de usar.

---

## 🏗️ Arquitectura del Sistema

### Subsistemas Implementados:

1. **TeamManagement** - Gestión y registro de equipos
2. **FixtureGenerator** - Generación de calendario de partidos
3. **StatisticsCalculator** - Cálculo de estadísticas y puntos
4. **NotificationSystem** - Sistema de notificaciones
5. **ReportGenerator** - Generación de reportes y tablas

### Facade:
- **TournamentFacade** - Interfaz unificada que coordina todos los subsistemas

---

## 📁 Estructura del Proyecto
```
SportsTournamentFacade/
├── src/
│   ├── com.tournament.model/
│   │   ├── Team.java
│   │   ├── Match.java
│   │   └── Statistics.java
│   ├── com.tournament.subsystems/
│   │   ├── TeamManagement.java
│   │   ├── FixtureGenerator.java
│   │   ├── StatisticsCalculator.java
│   │   ├── NotificationSystem.java
│   │   └── ReportGenerator.java
│   ├── com.tournament.facade/
│   │   └── TournamentFacade.java
│   └── com.tournament.client/
│       └── Main.java
```

---

## 🚀 Funcionalidades Principales

- ✅ Crear torneos con múltiples equipos
- ✅ Generar fixture automático (todos contra todos)
- ✅ Registrar resultados de partidos
- ✅ Calcular estadísticas en tiempo real
- ✅ Consultar tabla de posiciones
- ✅ Generar reportes finales del torneo
- ✅ Sistema de notificaciones integrado

---

## 💻 Cómo Ejecutar

1. Abrir el proyecto en Eclipse IDE
2. Compilar el proyecto
3. Ejecutar `Main.java` (com.tournament.client)
4. Observar la salida en consola

---

## 📊 Ejemplo de Uso
```java
TournamentFacade tournament = new TournamentFacade();

// Crear torneo
tournament.createTournament("Copa Universitaria 2025",
    "Real Madrid", "Barcelona", "Bayern Munich", "PSG");

// Registrar resultado
tournament.registerMatchResult("Real Madrid", 3, "Barcelona", 2);

// Consultar tabla
tournament.consultStandings();

// Generar reporte final
tournament.generateFinalReport();
```

---

## ✨ Ventajas del Patrón Implementado

- **Simplicidad:** Interfaz unificada para operaciones complejas
- **Desacoplamiento:** El cliente no depende de los subsistemas internos
- **Mantenibilidad:** Fácil modificar subsistemas sin afectar al cliente
- **Legibilidad:** Código más limpio y comprensible

---

## 🔧 Tecnologías Utilizadas

- **Lenguaje:** Java
- **IDE:** Eclipse
- **Patrón:** Facade (Estructural)

---

## 📝 Notas Adicionales

Este proyecto fue desarrollado como práctica académica para comprender e implementar el patrón de diseño Facade, demostrando cómo simplificar sistemas complejos mediante una interfaz unificada.

---

## 👨‍💻 Autor

**Juan Pablo Gallardo Rojas**  
Universidad Cooperativa de Colombia  
Patrones de Software - 4to Semestre  
Octubre 2025