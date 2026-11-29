# Sistema de Gestión Hospitalaria (`HospitalPOO`)

Proyecto final de la experiencia educativa **Diseño y Programación Orientada a Objetos** (Universidad Veracruzana, campus Coatzacoalcos).

## Descripción y dominio
- **Dominio asignado:** Hospital (Equipo 4).
- **Objetivo:** Modelar e implementar en Java un sistema de gestión hospitalaria que administre pacientes, expedientes clínicos, personal médico y facturación de consultas aplicando los principios de abstracción, encapsulamiento, herencia, polimorfismo y relaciones entre clases.

## Integrantes
- Jesús Manuel Gutiérrez Hipólito
- Rubén Morales Olán

## Estado actual del proyecto
- **Fase actual:** Fase 2 — Modelado y fundamentos técnicos (en transición a Fase 3).
- **Conceptos implementados hasta el momento:**
  - Organización por paquetes (`app`, `modelo`, `servicio`, `interfaz`, `excepciones`).
  - Encapsulamiento mediante atributos `protected`, constructores y *getters/setters*.
  - Clases abstractas (`Persona`, `PersonalMedico`) y herencia de 3 niveles (`Persona` → `PersonalMedico` → `MedicoEspecialista`).
  - Interfaz (`Facturable`) y polimorfismo real con `@Override` (`calcularSalario()`, `obtenerResumenRol()`).
  - Composición (`Paciente` → `ExpedienteClinico`), agregación (`HospitalServicio`) y asociación (`ConsultaMedica`).
  - Baja lógica justificada con excepción personalizada (`HospitalException`).

## Instrucciones de ejecución
1. Clonar el repositorio:
   ```bash
   git clone <https://github.com/JesusMGH-UV/HospitalPOO.git>
