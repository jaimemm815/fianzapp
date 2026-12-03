# Prompt logbook — Miguel Ángel Bazaco González

## Scope and evidence

FianzApp is our Android group project for Smart Application Programming at CUNEF. It documents the condition of a rented flat at move-in and move-out, keeps the evidence by room, allows both parties to sign reports and calculates the deposit deadline.

My recorded work includes preparing the slides and defence, running the app in Android Studio, troubleshooting the emulator, taking real screenshots and reviewing the main user flow. I also reported working with Jaime in class using his computer and AI account. Since those interactions were not sent from my own account, I cannot reproduce them as my own. After the feedback, my focus is the A8 camera permission problem and the visual identity, including the theme and launcher icon.


## Collaborative development — retrospective cross-reference

Jaime's `prompts/jaime-m.md`, JM-01, describes an estimated session on 6 November 2026 between 16:56 and 17:27 and names commit `79d8b71` for A5 checklist loading, A7 deposit deadline and navigation. Darío's DV-01 also refers to Jaime's earlier contribution in those areas. These sources identify the relevant work but do not name me as a co-author or establish the date of our shared session. I report the in-class collaboration as my own account; Jaime should confirm the exact date, entry and tasks before any joint attribution is made. JM-02 concerns Gradle changes and is not attributed to me without evidence. I have not edited either teammate's logbook.

## Original AI interactions

## MB-01

- **Date and time:** 2026-11-24 00:26
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (claude.ai; new conversation)
- **Files touched:** none in the repository (the AI read the public repository and made a slide deck outside it)
- **Result:** accepted with changes
- **How I checked it:** I opened the slide deck it made and read it.

### Prompt

Hemos desarrollado una aplicación llamada FianzApp. Revisa nuestro repositorio de GitHub y prepara una presentación que explique el objetivo de la aplicación, sus funcionalidades y el trabajo realizado: https://github.com/jaimemm815/fianzapp

### What happened

The AI read the README, the prompts folder and the code, and made a 13-slide deck about the
app. It also pointed out that the logbooks had entries still marked "pending" and "[TODO]".

## MB-02

- **Date and time:** 2026-11-24 00:30
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation as MB-01)
- **Files touched:** none in the repository
- **Result:** accepted with changes
- **How I checked it:** I looked at the new version of the deck.

### Prompt

Adapta la presentación a un formato más visual y conciso y reduce el número de diapositivas y la cantidad de texto.

### What happened

It cut the deck to 8 slides with less text and added a slide with empty frames for
screenshots of the app.

## MB-03

- **Date and time:** 2026-11-24 00:32
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none in the repository
- **Result:** accepted with changes
- **How I checked it:** I looked at the new version of the deck.

### Prompt (edited for clarity; retrospective)

Mejora el contenido y el diseño de la presentación, completa las diapositivas pendientes y establece un procedimiento para obtener capturas de FianzApp durante su ejecución.

### What happened

It rebuilt the deck with 9 fuller slides and drew mock-ups of the app's screens from the code,
because I could not take screenshots yet. Later (MB-16) we replaced the mock-ups with real
screenshots.

## MB-04

- **Date and time:** 2026-11-25 10:17
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none in the repository
- **Result:** accepted
- **How I checked it:** I compared its list with the teacher's message.

### Prompt (edited for clarity; retrospective)

Revisa el recordatorio del profesor sobre la entrega y explícame qué requisitos debemos cumplir y qué elementos nos faltan.

### What happened

It explained each item of the submission and checked the repository against it: the logbooks
with "pending" and "[TODO]", the demo video and the .pptx still to do.

## MB-05

- **Date and time:** 2026-11-25 10:25
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none in the repository
- **Result:** accepted
- **How I checked it:** I read the study document it made.

### Prompt (edited for clarity; retrospective)

Organiza la preparación de la defensa de FianzApp con Jaime. Sintetiza el desarrollo, las funcionalidades y las posibles preguntas del profesor en función del tiempo disponible.

### What happened

It made a study document for the defence: a study plan, a script split between Jaime and me,
each feature A1–A10 explained, the three design decisions, likely questions with answers and
a glossary.

## MB-06

- **Date and time:** 2026-11-25 10:28
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none in the repository
- **Result:** accepted
- **How I checked it:** I looked at the 5-slide version.

### Prompt (edited for clarity; retrospective)

Valora la incorporación de los contenidos teóricos de la asignatura a la defensa. Ajusta la presentación a cuatro minutos y aproximadamente cinco diapositivas, destacando los conceptos principales.

### What happened

It cut the deck to 5 slides and updated the script. I never attached the course notes, so it
did not add a theory section.

## MB-07

- **Date and time:** 2026-11-25 10:29
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none in the repository
- **Result:** accepted
- **How I checked it:** I read the answer.

### Prompt (edited for clarity; retrospective)

Revisa de nuevo el correo del profesor y comprueba si exige incluir un vídeo demostrativo de la aplicación en la presentación o entregarlo por separado.

### What happened

It explained that the demo video is a separate backup file, not part of the slides, and
listed how to record it and what to show.

## MB-08

- **Date and time:** 2026-11-25 10:30
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none (I cloned the repository in Android Studio)
- **Result:** accepted
- **How I checked it:** I followed the steps in Android Studio.

### Prompt (edited for clarity; retrospective)

Define un procedimiento de ejecución y validación de FianzApp en Android Studio mediante el emulador.

### What happened

It gave me the steps to clone the repository, sync Gradle, create a virtual device and run
the app.

## MB-09

- **Date and time:** 2026-11-25 10:40
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none
- **Result:** accepted
- **How I checked it:** I waited for the emulator, as it said.

### Prompt (edited for clarity; retrospective)

Analiza el estado de la sesión de Android Studio a partir de la captura adjunta e identifica el siguiente paso del proceso de ejecución.

### What happened

It said the project was open and the emulator was still booting, and told me what to do next.

## MB-10

- **Date and time:** 2026-11-25 11:10
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none
- **Result:** accepted
- **How I checked it:** I created a new virtual device.

### Prompt (edited for clarity; retrospective)

Ha aparecido un error en Android Studio. Revisa la captura adjunta e indícame cómo resolverlo.

### What happened

It said the warnings shown were only spelling and table format in README.md, and that the real
problem was my virtual device, which showed "API 0" (no system image). It told me to create a
new one.

## MB-11

- **Date and time:** 2026-11-25 11:12
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none
- **Result:** accepted
- **How I checked it:** I clicked Finish and the system image started downloading.

### Prompt (edited for clarity; retrospective)

Revisa las opciones de configuración del dispositivo virtual y recomienda un perfil compatible con la ejecución de FianzApp.

### What happened

It confirmed the API 37 Google Play ARM 64 system image was the right choice.

## MB-12

- **Date and time:** 2026-11-25 11:14
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none
- **Result:** accepted
- **How I checked it:** I waited for the download.

### Prompt (edited for clarity; retrospective)

Comprueba que la descarga de la imagen del sistema corresponde al proceso de configuración del dispositivo virtual.

### What happened

It told me to wait for the download, select the new device and press Run.

## MB-13

- **Date and time:** 2026-11-25 11:20
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none
- **Result:** accepted
- **How I checked it:** I pressed Run and the app opened on the emulator.

### Prompt (edited for clarity; retrospective)

Detalla la secuencia de lanzamiento de FianzApp en el dispositivo virtual ya iniciado como parte de la comprobación de la aplicación.

### What happened

It told me to press Run and gave me test data to try each screen.

## MB-14

- **Date and time:** 2026-11-25 11:30
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none
- **Result:** accepted
- **How I checked it:** I used the app on the emulator with the mouse and keyboard.

### Prompt (edited for clarity; retrospective)

Documenta el recorrido funcional por las pantallas de FianzApp tras su lanzamiento, identificando las principales interacciones de usuario.

### What happened

It explained how to use the emulator (click, type, back button, screenshot) and the order to
test the app.

## MB-15

- **Date and time:** 2026-11-25 11:34
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none
- **Result:** accepted
- **How I checked it:** I closed other programs and the emulator responded again.

### Prompt (edited for clarity; retrospective)

Los elementos de la interfaz no parecen responder cuando interactúo con ellos y el ordenador se ralentiza. Ayúdame a identificar si el problema está en el emulador o en el funcionamiento de la aplicación.

### What happened

It said the computer was probably short of memory, and told me to close other apps, wait and
click once, or do a cold boot.

## MB-16

- **Date and time:** 2026-11-25 11:56
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none in the repository
- **Result:** accepted
- **How I checked it:** I looked at the English deck with the screenshots.

### Prompt (edited for clarity; retrospective)

La presentación debe estar en inglés y durar cuatro minutos. Utiliza las nueve capturas reales que adjunto para ilustrar las funcionalidades, manteniendo un formato visual y conciso.

### What happened

It translated the deck and the script into English and replaced its mock-ups with my real
screenshots of the app.

## MB-17

- **Date and time:** 2026-11-25 12:01
- **Author:** Miguel Ángel Bazaco
- **Tool:** Claude chat (same conversation)
- **Files touched:** none in the repository
- **Result:** accepted
- **How I checked it:** I looked at the cover and the icons.

### Prompt (edited for clarity; retrospective)

Completa la portada con los nombres Miguel Ángel Bazaco, Darío Valdemar y Jaime Martínez. Sustituye los marcadores de iconos que siguen pendientes, conserva las capturas y revisa que la presentación no tenga errores.

### What happened

It added our names to the cover and replaced icons that showed as text with drawn icons. I
also moved some elements of the cover by hand in the slide editor.


