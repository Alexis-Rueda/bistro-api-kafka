<!--
Sync Impact Report
- Version change: scaffold (unratified) → 1.0.0
- Modified principles: none (initial ratification from template scaffold)
- Added sections:
  - Core Principles: I. Calidad del Código y Diseño por Capas
  - Core Principles: II. Monolito Modular
  - Core Principles: III. Convenciones de Código y API
  - Core Principles: IV. Convenciones de Repositorio
  - Stack Tecnológico
  - Flujo de Desarrollo
  - Governance
- Removed sections: none (template placeholders all replaced)
- Added templates' unfilled slots: none
- TODOs deferred: none
-->

# Bistro Constitution

## Core Principles

### I. Calidad del Código y Diseño por Capas

- Todo el código MUST aplicar SOLID y clean code: responsabilidades únicas,
  baja acoplamiento, alta cohesión y funciones pequeñas.
- La lógica MUST separarse por capas: `controller` (HTTP), `service` (reglas de
  negocio) y `repository` (acceso a datos). Ninguna capa MUST saltarse a otra.
- El manejo de errores MUST ser global, mediante `@RestControllerAdvice` y
  `ProblemDetail` (RFC 7807). Las respuestas de error MUST ser consistentes.
- Toda entrada de datos MUST validarse con Bean Validation en los DTOs, antes de
  llegar a la capa de servicio.

Razón: separar responsabilidades y centralizar errores hace el código
testable, mantenible y con contratos de error predecibles para el cliente.

### II. Monolito Modular

- El proyecto MUST ser un monolito modular: un solo deployable con módulos
  con fronteras fuertes.
- Los módulos MUST organizarse como sub-packages: `reservations`, `tables`,
  `notifications`.
- Cada módulo MUST poseer su propio dominio, su repositorio y sus interfaces
  públicas. Un módulo MUST NOT acceder al interior de otro módulo; la
  comunicación MUST hacerse solo por sus interfaces públicas.

Razón: fronteras fuertes permiten evolucionar cada módulo de forma
independiente dentro de un único deployable.

### III. Convenciones de Código y API

- Identificadores, clases y métodos MUST estar en inglés.
- Comentarios, logs, mensajes de excepción y textos al cliente MUST estar en
  español.
- Los endpoints MUST versionarse bajo `/api/v1/`.
- Las APIs MUST usar DTOs para request y response; las entidades JPA MUST NOT
  exponerse nunca al exterior.
- El mapeo entre entidades y DTOs MUST realizarse con MapStruct.

Razón: convenciones uniformes reducen fricción de lectura y evitan fugas de
detalles de persistencia a los consumidores.

### IV. Convenciones de Repositorio

- Los commits MUST seguir el formato `clase-NN-slug`.
- El repositorio MUST mantener un `README.md` con instrucciones para arrancar
  el proyecto.

Razón: historial de commits legible y arranque documentado minimizan el coste
de onboarding y de revisión.

## Stack Tecnológico

- Stack adoptado: Spring Boot, Kafka, MapStruct y Bean Validation.
- Cualquier cambio de stack MUST proponerse como enmienda a la constitución
  antes de su adopción.
- Dependencias nuevas MUST justificarse frente a lo ya disponible en el stack.

## Flujo de Desarrollo

- Cada cambio MUST respetar los principios anteriores: capas respetadas,
  validación en DTOs, errores via `ProblemDetail`, DTOs + MapStruct, endpoints
  versionados.
- Los Pull Requests MUST verificarse contra esta constitución (formato de
  commit, idioma, exposición de entidades, fronteras de módulos).
- La complejidad añadida MUST justificarse; se prefiere la solución más simple
  que cumpla el requisito.

## Governance

- Esta constitución suprema sobre cualquier otra práctica o convención del
  proyecto en caso de conflicto.
- Enmiendas: editar `.specify/memory/constitution.md`, incrementar
  `CONSTITUTION_VERSION` según semver (MAJOR: principios eliminados o
  redefinidos de forma incompatible; MINOR: principio/sección nuevo o expansión
  material; PATCH: clarificaciones y correcciones de redacción) y actualizar
  `LAST_AMENDED_DATE`. Cada enmienda MUST incluir reporte de impacto.
- Revisión de cumplimiento: toda revisión de código MUST comprobar el
  cumplimiento de los principios; los desvíos MUST justificarse o corregirse
  antes de fusionar.

**Version**: 1.0.0 | **Ratified**: 2026-11-26 | **Last Amended**: 2026-11-26
