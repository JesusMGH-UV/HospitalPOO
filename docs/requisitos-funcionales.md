# Requisitos Funcionales y Reglas de Negocio — HospitalPOO

**Dominio:** Hospital (Equipo 4)  
**Integrantes:** Jesús Manuel Gutiérrez Hipólito, Rubén Morales Olán

## Reglas de Negocio del Dominio
1. **Conservación del historial clínico:** Por normativa hospitalaria, un `Paciente` no se elimina físicamente del sistema; su egreso o inactivación se maneja mediante **baja lógica** (`activo = false`) para preservar su `ExpedienteClinico`.
2. **Integridad de citas y personal:** No se puede dar de baja lógica a un médico si todavía tiene consultas activas pendientes de atención.
3. **Ciclo de vida del expediente:** Todo `Paciente` genera automáticamente su `ExpedienteClinico` al ser registrado (composición); un expediente no puede existir sin paciente.
4. **Cálculo diferenciado de nómina y servicios:** Cada tipo de `PersonalMedico` calcula su salario con reglas propias (bono por guardias en especialistas vs. horas extra y turno nocturno en enfermería), y cada servicio `Facturable` aplica su propia fórmula de cobro más IVA (16%).

## Requisitos Funcionales (RF)
- **RF-01 (Alta de paciente):** El sistema debe permitir registrar un nuevo paciente con ID, nombre, teléfono, CURP y tipo de sangre, creando automáticamente su expediente clínico.
- **RF-02 (Alta de personal médico):** El sistema debe permitir registrar personal médico de distintos roles (`MedicoEspecialista` y `Enfermero`) con su cédula profesional, salario base y datos propios del puesto.
- **RF-03 (Consulta de directorio polimórfico):** El sistema debe listar todas las personas activas del hospital invocando polimórficamente `obtenerResumenRol()` sobre una colección de tipo `Persona`.
- **RF-04 (Cálculo polimórfico de nómina):** El sistema debe calcular y mostrar el salario total de cada miembro del personal médico mediante el método sobreescrito `calcularSalario()`, aplicando reglas distintas según la subclase.
- **RF-05 (Registro de servicios médicos):** El sistema debe permitir registrar consultas médicas (`ConsultaMedica`) y estudios de laboratorio (`EstudioLaboratorio`), agregando automáticamente la nota correspondiente al expediente clínico del paciente.
- **RF-06 (Facturación polimórfica y recibos):** El sistema debe calcular el costo total de cualquier servicio que implemente la interfaz `Facturable` y emitir un recibo consolidado mediante `GeneradorRecibo`.
- **RF-07 (Consulta de expediente clínico):** El sistema debe permitir consultar el historial de notas médicas de un paciente a partir de su ID.
- **RF-08 (Actualización de datos):** El sistema debe permitir actualizar los datos de contacto (teléfono) de una persona registrada y actualizar datos operativos del personal (como guardias u horas extra).
- **RF-09 (Baja lógica de personas):** El sistema debe permitir dar de baja lógica (`activo = false`) a un paciente o miembro del personal validando las reglas de negocio y lanzando `HospitalException` si el ID no existe.
- **RF-10 (Cancelación/eliminación de consulta):** El sistema debe permitir cancelar y eliminar una consulta médica pendiente de la colección de consultas mediante su folio.