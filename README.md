# Sistema de Gestión Hospitalaria (`HospitalPOO`)

Proyecto final de la experiencia educativa **Diseño y Programación Orientada a Objetos** — Universidad Veracruzana, campus Coatzacoalcos.

## Descripción y dominio
- **Dominio asignado:** Hospital (Equipo 4).
- **Propósito:** Modelar e implementar en Java un sistema de gestión hospitalaria basado en reglas reales de negocio para administrar pacientes, expedientes clínicos, personal médico, consultas, estudios de laboratorio y facturación de servicios.

## Integrantes
- **Jesús Manuel Gutiérrez Hipólito**
- **José Rubén Morales Olán**

---

## Conceptos de POO implementados

| Concepto | Implementación en `HospitalPOO` |
| :--- | :--- |
| **Encapsulamiento** | Atributos `protected` en clases base del dominio y `private` en colecciones de servicio, con acceso mediante constructores y *getters/setters*. |
| **Clases abstractas** | `Persona` (método concreto `obtenerFichaBasica()` y abstracto `obtenerResumenRol()`) y `PersonalMedico` (abstracto `calcularSalario()`). |
| **Herencia (3 niveles)** | `Persona` → `PersonalMedico` → `MedicoEspecialista` y `Enfermero`; además de `Persona` → `Paciente`. |
| **Interfaces** | `Facturable` implementada por `ConsultaMedica` y `EstudioLaboratorio`. |
| **Polimorfismo real (`@Override`)** | Colecciones `List<Persona>`, `List<PersonalMedico>` y `List<Facturable>` invocando `obtenerResumenRol()`, `calcularSalario()` y `calcularCosto()` con fórmulas distintas por subclase. |
| **Composición** | `Paciente` instancia y controla el ciclo de vida de su `ExpedienteClinico`. |
| **Agregación** | `HospitalServicio` agrupa colecciones de `Persona`, `ConsultaMedica` y `EstudioLaboratorio`. |
| **Asociación** | `ConsultaMedica` vincula a `Paciente` con `MedicoEspecialista`; `EstudioLaboratorio` se asocia con `Paciente`. |
| **Dependencia** | `GeneradorRecibo` utiliza objetos `Facturable` únicamente como parámetros momentáneos; `HospitalServicio` lanza `HospitalException`. |
| **Eliminación justificada** | **Baja lógica** (`activo = false`) en `Persona` para conservar expedientes clínicos por normativa hospitalaria, bloqueando bajas de médicos con consultas pendientes; y **eliminación física** (`remove()`) al cancelar consultas por folio. |

---

## Estructura del proyecto

```text
HospitalPOO/
├── .gitignore
├── README.md
├── docs/
│   ├── requisitos-funcionales.md
│   ├── diagrama-uml.png
│   └── casos-de-prueba.md
├── evidencias/
│   ├── 01-estructura-paquetes.png
│   ├── 02-ejecucion-consola.png
│   ├── 03-alta-paciente-y-estudio.png
│   ├── 04-polimorfismo-directorio-y-nomina.png
│   ├── 05-estado-cuenta-y-expediente.png
│   ├── 06-actualizacion-datos.png
│   └── 07-regla-negocio-baja-y-cancelacion.png
└── src/
    ├── app/Main.java
    ├── excepciones/HospitalException.java
    ├── interfaz/Facturable.java
    ├── modelo/
    │   ├── Persona.java
    │   ├── ExpedienteClinico.java
    │   ├── Paciente.java
    │   ├── PersonalMedico.java
    │   ├── MedicoEspecialista.java
    │   ├── Enfermero.java
    │   ├── ConsultaMedica.java
    │   └── EstudioLaboratorio.java
    └── servicio/
        ├── HospitalServicio.java
        └── GeneradorRecibo.java
```

---

## Diagrama de clases UML

![Diagrama de Clases UML - HospitalPOO](docs/diagrama-uml.png)

## Documentación y pruebas
- [Requisitos Funcionales y Reglas de Negocio (`RF-01` a `RF-10`)](docs/requisitos-funcionales.md)
- [Casos de Prueba Ejecutados (`CP-01` a `CP-12`)](docs/casos-de-prueba.md)
- Capturas de pantalla de los flujos CRUD, polimorfismo y reglas de negocio disponibles en la carpeta [`evidencias/`](evidencias/).

---

## Instrucciones de ejecución
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/JesusMGH-UV/HospitalPOO.git](https://github.com/JesusMGH-UV/HospitalPOO.git)
   ```
2. Abrir la carpeta `HospitalPOO` en **IntelliJ IDEA** (o cualquier IDE con JDK 17+).
3. Ejecutar la clase principal `src/app/Main.java`.
4. Utilizar el menú interactivo en consola (el sistema precarga datos iniciales para probar consultas, nómina, facturación y reglas de negocio de inmediato).

---

## Video explicativo
- **Enlace al video:** [Ver video explicativo de HospitalPOO](https://drive.google.com/file/d/1JDDZ32xAd8UUtyNLvUyMufLOdvi8UgE_/view?usp=sharing)
