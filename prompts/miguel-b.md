# Prompt logbook — Miguel Ángel Bazaco González


FianzApp is our Android group project for Smart Application Programming at CUNEF. It documents the condition of a rented flat at move-in and move-out, keeps the evidence by room, allows both parties to sign reports and calculates the deposit deadline.

My recorded work includes preparing the slides and defence, running the app in Android Studio, troubleshooting the emulator, taking real screenshots and reviewing the main user flow. I also reported working with Jaime in class using his computer and AI account. Since those interactions were not sent from my own account, I cannot reproduce them as my own. After the feedback, my focus is the A8 camera permission problem and the visual identity, including the theme and launcher icon.

## Collaborative development — retrospective cross-reference
Jaime's `prompts/jaime-m.md`, JM-01, describes an estimated session on 6 November 2026 between 16:56 and 17:27 and names commit `79d8b71` for A5 checklist loading, A7 deposit deadline and navigation. Darío's DV-01 also refers to Jaime's earlier contribution in those areas. These sources identify the relevant work but do not name me as a co-author or establish the date of our shared session. I report the in-class collaboration as my own account; Jaime should confirm the exact date, entry and tasks before any joint attribution is made. JM-02 concerns Gradle changes and is not attributed to me without evidence. I have not edited either teammate's logbook.


## Original AI interactions


- **Date and time:** 2026-11-24 00:26
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (claude.ai; new conversation)
- **Files touched:** none in the repository (the AI read the public repository and made a slide deck outside it)
- **Result:** accepted with changes
- **How I checked it:** I opened the slide deck it made and read it.
## Phase 1 — Planning and foundation

### P01 — Translate the assignment into an implementation plan

**Prompt:**

> Tenemos que desarrollar FianzApp, una aplicación Android que ayude a inquilinos y propietarios a documentar el estado de una vivienda alquilada y gestionar la devolución de la fianza. Lee el enunciado y los criterios A1–A10 antes de escribir código. Convierte cada requisito en un flujo de usuario, una tarea de implementación y al menos una comprobación de aceptación. Identifica las dependencias entre requisitos, acuerda el reparto con el grupo y separa las tareas de integración compartidas de las aportaciones individuales. Propón una estructura de paquetes con Kotlin y Jetpack Compose, almacenamiento local, acceso remoto a informes y soporte de cámara. No inventes requisitos ni añadas funcionalidades ajenas al enunciado. Explica qué pasos deben completarse antes de la presentación, las pruebas y la publicación firmada.

**Acceptance target:** A traceable requirement-to-task plan and an agreed division of work.

### P02 — Establish the Android project and architecture

**Prompt:**

> Configura el proyecto Android de FianzApp para que podamos desarrollar funcionalidades en paralelo sin duplicar código. Revisa la configuración existente de Gradle antes de cambiar versiones. Utiliza MainActivity como punto de entrada de Compose, un tema Material compartido y navegación con rutas tipadas. Organiza las pantallas, ViewModels, acceso a datos, cálculos de dominio y tareas en segundo plano en paquetes claros. Añade únicamente las dependencias necesarias: Compose, Navigation, Room con KSP, DataStore, Retrofit, Firebase Auth/Firestore, WorkManager, CameraX y soporte de imágenes y ubicación cuando corresponda. Explica por qué es necesaria cada dependencia y cómo compilar el proyecto desde una copia limpia. No incluyas credenciales ni claves de firma en Git.

**Acceptance target:** A clean buildable foundation with documented dependencies and package responsibilities.

### P03 — Define the lease, room, photo and report data model (A4)

**Prompt:**

> Antes de implementar las pantallas, define cómo almacenará FianzApp los contratos de alquiler, habitaciones, fotografías de inspección e informes firmados. Utiliza entidades y DAO de Room en data/db/Entities.kt y data/db/Daos.kt. Guarda la fianza en céntimos enteros en lugar de números decimales de coma flotante, permite que la fecha de entrega de llaves sea opcional, vincula las habitaciones al contrato y las fotos a las habitaciones, y distingue entre entrada y salida. Decide si los informes necesitan una clave compuesta por contrato y fase. Utiliza Flow para listas observables y funciones suspend para escrituras. Explica qué sucede al eliminar una habitación o repetir una foto, diferenciando el borrado de registros de la base de datos del borrado de archivos JPEG locales. Escribe el esquema y las consultas antes de conectar la interfaz.

**Acceptance target:** Consistent relationships, observable data and an explicit file-cleanup policy.

### P04 — Design a consistent visual identity before building screens

**Prompt:**

> Crea la identidad visual de FianzApp en ui/theme/Color.kt y Theme.kt. La aplicación debe transmitir confianza y profesionalidad, con azul marino y verde azulado como colores principales. Define esquemas completos de colores Material para modo claro y oscuro, con sus colores de contenido correspondientes, y desactiva los colores dinámicos por defecto para mantener la identidad en distintos dispositivos. Evita introducir colores aislados en las pantallas. Explica qué roles del tema deben utilizarse para tarjetas, avisos, errores, firmas y elementos superpuestos de cámara. Mantén una tipografía sencilla y comprueba el contraste antes de aplicar la paleta.

**Acceptance target:** Reusable theme roles and readable light/dark palettes before screen implementation.

## Phase 2 — Core user flows

### P05 — Implement and validate the lease form (A1)

**Prompt:**

> Desarrolla el formulario de alquiler en Compose y conéctalo al modelo de Room. Valida las fechas del calendario, que la fianza sea numérica y positiva y la relación entre las fechas de entrada y entrega de llaves antes de habilitar Guardar. Conserva los datos sin guardar durante la rotación mediante un estado guardable adecuado o un ViewModel. Muestra errores específicos en cada campo e impide que lleguen valores inválidos a la base de datos. Prueba una fecha imposible, letras en la fianza, una fianza de cero, entrega de llaves anterior a la entrada y rotación con el formulario incompleto. Muestra el código y explica la separación entre el estado de la interfaz y la validación.

**Acceptance target:** Invalid forms cannot be saved and valid in-progress input survives rotation.

### P06 — Implement typed navigation and room access (A2)

**Prompt:**

> Diseña las rutas de ui/FianzappNavHost.kt para que el usuario pueda ir desde la pantalla principal a sus habitaciones y después a una habitación concreta o a la cámara. Pasa un identificador Long de habitación en lugar de una entidad mutable completa. Incluye en CameraRoute el ID de habitación, el ID del elemento de inspección, la fase y una nota de daños opcional; define cómo representar una captura dedicada únicamente a daños. Utiliza SavedStateHandle en CameraViewModel cuando corresponda. Gestiona explícitamente las habitaciones desconocidas y vuelve a la misma habitación tras guardar una foto sin perder el contexto de inspección. Revisa cada callback y prueba la navegación hacia atrás, la rotación y un ID de habitación inexistente. Mantén explícito el alcance de un único contrato salvo que el enunciado exija varios.

**Acceptance target:** Correct route arguments and stable return navigation, including invalid-room handling.

### P07 — Store reminder preferences (A3)

**Prompt:**

> Implementa el interruptor de recordatorios de fianza y el número de días de aviso mediante DataStore en lugar de estado temporal de Compose. Expón los ajustes mediante un ViewModel para que la interfaz de configuración, DeadlineScreen y DepositReminderWorker lean los mismos valores. Rechaza valores de días inválidos y explica cuándo solicitar permiso de notificaciones. Comprueba que los ajustes se conservan al cerrar y reabrir la aplicación y que desactivar los recordatorios impide que el worker envíe avisos. No solicites permiso de notificaciones al iniciar la app si el usuario no ha activado la función.

**Acceptance target:** Persistent, validated preferences shared by the UI and background worker.

### P08 — Load the room inspection checklist (A5)

**Prompt:**

> Colabora con el compañero responsable de A5 para implementar el origen del listado de inspección en data/ChecklistRepository.kt. Admite tanto el endpoint de Retrofit como el archivo JSON guardado mediante un único interruptor documentado USE_RECORDED_CHECKLIST. Mantén un comportamiento de análisis JSON consistente, realiza las operaciones de disco y red fuera del hilo de interfaz, cierra los lectores de recursos y muestra estados de carga, error y reintento en RoomScreen.kt. El modelo debe admitir un trastero sin elementos y un elemento sin pista, sin provocar fallos. Añade casos en ChecklistParsingTest para tipos de habitaciones, IDs únicos, listas vacías y pistas nulas. Explica cómo verificar ambos orígenes sin modificar la navegación ajena a esta tarea.

**Acceptance target:** Reliable loading from either source, including empty and incomplete checklist data.

### P09 — Build room inspection and photo sharing (A2/A4)

**Prompt:**

> Conecta RoomScreen.kt a los Flow de Room para que los elementos de inspección, fotos de entrada y salida y notas de daños se actualicen automáticamente tras las escrituras. Muestra claramente los estados vacíos y distingue entrada de salida. Utiliza la foto más reciente cuando se repita una captura sin asumir que el JPEG anterior se ha eliminado. Implementa el uso compartido mediante un FileProvider no exportado con permiso temporal de URI, en lugar de exponer rutas internas. Gestiona imágenes ausentes, habitaciones desconocidas y la ausencia de aplicaciones compatibles para compartir. Mantén los parámetros de navegación y el almacenamiento local coherentes con los modelos acordados por el grupo.

**Acceptance target:** Reactive room content, clear inspection phases and safe photo sharing.

## Phase 3 — Domain logic and remote access

### P10 — Calculate the deposit deadline and schedule reminders (A7)

**Prompt:**

> Implementa el cálculo del plazo de devolución de la fianza en domain/DepositDeadline.kt como un mes natural desde la entrega de llaves, utilizando LocalDate.plusMonths(1), no un intervalo fijo de 30 días. Conecta DeadlineScreen.kt al contrato almacenado y a las preferencias de recordatorios. Utiliza DepositReminderWorker.kt para comprobaciones periódicas, con registros separados que eviten duplicar avisos previos y de vencimiento. Gestiona la ausencia de contrato o fecha de entrega, recordatorios desactivados y permiso de notificaciones denegado. Añade casos en DepositDeadlineTest para finales de mes, años bisiestos, cambios de año y días de aviso omitidos. Mantén la lógica de fechas comprobable independientemente de Android y coordina los cambios con el responsable de A7.

**Acceptance target:** Correct calendar calculation and non-duplicated reminders under normal and edge conditions.

### P11 — Implement authentication and signed report access (A6)

**Prompt:**

> Diseña la integración de Firebase Auth y Firestore en data/remote/Firestore.kt y firestore.rules. El inquilino debe poder publicar un informe de inspección firmado y el propietario vinculado debe poder consultarlo en tiempo real. Incluye datos del alquiler, habitaciones, metadatos de inspección y firmas, pero mantén los archivos binarios de fotos en local si así lo exige el enunciado. No dependas únicamente de comprobaciones de roles en el cliente. Diseña un sistema de invitaciones para que el propietario pueda incorporarse desde la app sin introducir manualmente un UID en la consola de Firebase. Garantiza que los usuarios solo puedan vincular su propio UID autenticado y no puedan sobrescribir roles ajenos ni acceder a contratos no relacionados. Prueba los accesos del inquilino, propietario vinculado y usuario ajeno con el emulador de Firebase si está disponible. Acuerda los cambios de reglas con el compañero responsable.

**Acceptance target:** In-app membership and role-restricted report access, with negative authorization tests.

### P12 — Create the signature component and report flow

**Prompt:**

> Implementa un componente reutilizable SignaturePad.kt para los informes de inspección. Mantén los trazos como estado gestionado por el componente superior y expón callbacks para que la pantalla del informe controle el guardado y borrado. Asegúrate de que el gestor de gestos utiliza los callbacks actuales y de que los trazos codificados pueden restaurarse tras cambios de configuración. Muestra las firmas existentes en modo de solo lectura y gestiona coordenadas mal formadas sin provocar fallos. Utiliza los colores Material para el fondo, borde y trazos manteniendo un contraste legible. Vincula las firmas de ambas partes al contrato y fase correspondientes y verifica que el informe remoto coincide con el guardado localmente.

**Acceptance target:** Correct capture, restoration, clearing and display of signatures with consistent report data.

## Phase 4 — Camera, lifecycle and evidence

### P13 — Implement camera permissions as an explicit state machine (A8)

**Prompt:**

> Antes de conectar CameraX, diseña el flujo de permisos en ui/camera/CameraScreen.kt. Solicita acceso únicamente cuando se abra la pantalla de cámara. Representa como estados distintos la primera solicitud, el acceso concedido, la denegación con explicación y la denegación que requiere acudir a Ajustes. Obtén el permiso real de Android y conserva únicamente el historial de solicitudes necesario tras la recreación. Evita combinar un estado de permiso con remember y un indicador de solicitud con rememberSaveable de forma incoherente, ya que puede dejar un indicador de carga tras la rotación. Vuelve a comprobar los permisos al reanudarse el ciclo de vida, incluyendo concesiones y revocaciones desde Ajustes. Extrae la decisión a una función Kotlin pura como resolveCameraPermission y prueba todas las combinaciones de permiso, historial y explicación. Separa la inicialización de CameraX de las decisiones sobre permisos.

**Acceptance target:** No indefinite loading after denial or recreation; granted access and Settings changes are handled correctly.

### P14 — Capture and persist photos with CameraX (A8)

**Prompt:**

> Conecta la interfaz de cámara a CameraX únicamente cuando se haya concedido el permiso. Vincula la vista previa e ImageCapture al ciclo de vida y libera los casos de uso al salir de la pantalla. Guarda el JPEG capturado en el almacenamiento privado de la aplicación y pasa su ruta, ID de habitación, ID de elemento, fase, fecha y nota opcional a CameraViewModel. Vuelve atrás únicamente cuando el almacenamiento haya finalizado correctamente. Gestiona los errores de captura e inserción en la base de datos sin dejar registros engañosos ni archivos huérfanos. Prueba capturas correctas y fallidas, repetición de fotos, navegación hacia atrás y rotación con la cámara abierta. No cambies el esquema de Room ni el contrato de navegación sin consultarlo con el grupo.

**Acceptance target:** A successful capture appears in the correct room and phase; failures are recoverable.

### P15 — Add optional location and image labels (A9/A10)

**Prompt:**

> Amplía el flujo de evidencia fotográfica para adjuntar ubicación opcional y etiquetas de ML Kit sin que ninguna sea obligatoria para capturar. Define cómo representar ubicaciones ausentes, permisos denegados, etiquetas no disponibles y resultados de baja confianza. En domain/PhotoChecks.kt compara las ubicaciones de las fotos usando el umbral de distancia del enunciado y avisa únicamente cuando la distancia sea estrictamente superior. Para comparar imágenes, filtra etiquetas genéricas y utiliza el umbral de confianza exigido; cuando no sea posible una comparación útil, devuelve CANNOT_TELL en lugar de afirmar que las fotos son distintas. No presentes la comparación de etiquetas como detección automática de daños. Añade pruebas de datos ausentes, etiquetas genéricas, distancias límite y etiquetas relevantes coincidentes, y muestra indicadores comprensibles en RoomScreen.

**Acceptance target:** Useful evidence when available, honest uncertainty when missing, and no blocked capture due to optional metadata.

## Phase 5 — Integration and quality

### P16 — Review Compose state across the app

**Prompt:**

> Revisa MainActivity.kt, FianzappNavHost.kt, CameraScreen.kt, RoomScreen.kt, DeadlineScreen.kt y SignaturePad.kt para analizar la gestión de estados y los cambios de configuración. Identifica si cada estado importante debe estar en remember, rememberSaveable, un ViewModel, Room, DataStore o el sistema operativo. Comprueba los borradores de formularios, habitación seleccionada, fase de inspección, permiso de cámara, diálogos abiertos, explicación del plazo y trazos de firmas. Identifica restauraciones incoherentes y efectos secundarios repetidos. Propón únicamente correcciones localizadas, con una prueba de rotación o ciclo de vida para cada una. Evita reescribir pantallas que funcionan solo para imponer otra arquitectura.

**Acceptance target:** A state-ownership map and targeted fixes supported by lifecycle checks.

### P17 — Apply the shared theme and design the launcher icon

**Prompt:**

> Aplica el tema Material azul marino y verde azulado existente a HomeScreen.kt, RoomScreen.kt, DeadlineScreen.kt, CameraScreen.kt y SignaturePad.kt. Sustituye los colores blancos, negros y específicos de pantalla innecesariamente fijos por roles del tema correspondientes, conservando el significado de los avisos y la legibilidad de los elementos de cámara. Crea un icono adaptativo con una casa y un símbolo de verificación. Inspecciona AndroidManifest.xml, los recursos drawable de fondo y primer plano y los XML mipmap normales y redondos antes de editarlos. Proporciona una silueta monocromática para iconos temáticos y un icono de notificación adecuado para DepositReminderWorker. Comprueba las máscaras normales y redondas, modo claro y oscuro, visibilidad de firmas y navegación sin cambios. No alteres la lógica de negocio.

**Acceptance target:** Consistent brand identity and correct resource references, with device rendering checks.

### P18 — Build the regression test matrix

**Prompt:**

> Revisa todas las pruebas existentes de FianzApp frente a A1–A10. Ejecuta las pruebas unitarias desde una copia limpia y registra el comando real, número de pruebas, fallos y salida relevante. Añade pruebas específicas del gestor de permisos de cámara, validación de fechas, análisis del JSON de inspección y otra lógica Kotlin pura sin cobertura, solo cuando sea necesario. Separa las pruebas unitarias de las comprobaciones de ciclo de vida Android, CameraX, autorización Firebase y notificaciones que necesiten un emulador o dispositivo. Crea una matriz de pruebas manuales con condiciones iniciales, acciones, resultados esperados y observados. Incluye denegar cámara y girar, conceder desde Ajustes, revocar, repetir fotos, compartir, modo oscuro y comprobaciones repetidas de recordatorios. No marques ninguna prueba como superada antes de ejecutarla.

**Acceptance target:** Reproducible results and clearly identified pending integration checks.

### P19 — Review Git commits and maintain the AI logbook throughout development

**Prompt:**

> Antes de cada tarea de desarrollo, crea la siguiente entrada de mi bitácora individual siguiendo el formato de prompts/README.md. Registra el prompt exacto que envío, fecha, autor, herramienta y tarea. Tras revisar la respuesta, registra lo que realmente sucedió, si la acepté o rechacé, qué archivos cambiaron y cómo comprobé el resultado. Si el primer enfoque falla, registra el fallo y la corrección posterior en lugar de sustituir el prompt original. Compara git diff con el campo Files touched e incluye el ID de entrada en el commit correspondiente según la convención del proyecto. Para el trabajo realizado en el ordenador de Jaime, acuerda una referencia cruzada con él en vez de copiar su prompt en mi historial. Mantén las credenciales, compilaciones generadas y claves de firma fuera de Git.

**Acceptance target:** Complete chronological entries aligned with actual changes and checks.

## Phase 6 — Demonstration and delivery

### P20 — Run the complete app and collect authentic evidence

**Prompt:**

> Guíame para abrir FianzApp en Android Studio en mi Mac, sincronizar Gradle y seleccionar un dispositivo virtual Android compatible. Si falla el emulador, distingue los problemas de imagen del sistema o recursos de los errores de compilación antes de modificar código. Una vez funcione la aplicación, utiliza datos de alquiler ficticios para probar el formulario, listado de inspección, cámara, fotos de entrada y salida, firmas, plazo de devolución y uso compartido de informes. Obtén capturas reales de las pantallas que funcionan e identifica requisitos que no puedan demostrarse. Registra los errores y correcciones exactos y no sustituyas la evidencia de funcionamiento por imágenes de interfaz generadas.

**Acceptance target:** Real app screenshots and a recorded walkthrough with observed behavior.

### P21 — Prepare the four-minute presentation and defence

**Prompt:**

> Utilizando el repositorio real de FianzApp, el enunciado y las capturas obtenidas, prepara una presentación breve de cinco diapositivas en inglés para una defensa de cuatro minutos. Explica el problema de la fianza, el flujo principal, cómo desarrollamos la aplicación, las decisiones de diseño y los resultados verificados. Utiliza pantallas reales, no maquetas inventadas, y distingue el almacenamiento local de Room del acceso remoto a informes con Firestore, la carga de listas con Retrofit, los recordatorios con WorkManager y la captura con CameraX. Divide el guion entre Jaime y yo según las aportaciones acordadas. Prepara posibles preguntas técnicas y respuestas breves que pueda entender, incluyendo por qué usamos un mes natural para el plazo y cómo se mantienen los permisos de cámara tras la rotación. No afirmes funcionalidades ni resultados que no hayamos demostrado.

**Acceptance target:** A timed, evidence-based presentation and understandable technical defence notes.

### P22 — Prepare the final submission and signed bundle

**Prompt:**

> Revisa el repositorio final frente al enunciado y las instrucciones de entrega. Confirma que el README cubre los temas exigidos, que las bitácoras individuales coinciden con commits reales y que el grupo ha revisado todos los cambios. Ejecuta ./gradlew :app:assembleDebug :app:testDebugUnitTest y registra la salida real. Guíanos para generar un Android App Bundle firmado desde Android Studio utilizando la propia clave de publicación del grupo; nunca solicites ni expongas su contraseña. Comprueba si la presentación, el vídeo demostrativo y el archivo .aab firmado deben entregarse por separado en Canvas y prepara una lista que distinga archivos subidos de los pendientes. No afirmes que se ha hecho un push a GitHub o una entrega en Canvas si no ha sucedido realmente.

**Acceptance target:** Verified build, documented checks and confirmed required submission files.

---

## How to use this sequence

- P01–P04 establish the project before feature development.
- P05–P15 cover the internal application and its functional requirements.
- P16–P19 cover integration, quality and traceability.
- P20–P22 cover real demonstration and delivery.

