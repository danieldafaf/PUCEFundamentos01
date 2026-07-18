Fase 1
Para que sirve esta aplicacion 
Esta aplicacion sirve para poder validar las matriculas de los estudiantes para la carrera de desarrollo de software esta busca como objetivo verificar si un estudiante cumple con los requisitos academicos para poder matricularse en la asignatura 
Este sistema solicita la informacion del estudiante ademas identifica si es un alumno de reingreso o de primer semestre cuando respondemos la calificacion este programa "revisa" la calificacion que obtuvimos en Fundamentos de Programacion para determinar si se puede continuar con el proceso de matricula
 Resolucion de problema 
 La aplicacion busca automatizar la validacion del prerrequisito academico para la asignatura asi en vez de revisar manualmente el historial y la calificacion del estudiante, el sistema realiza la comprobacion de forma automatica y determina si se puede continuar con el proceso de la matricula 
 Flujo de datos

Asi funciona el sistema:

Primero se muestra el encabezado del sistema de matrícula.
Despues se solicita el nombre del estudiante.
Nos pregunta si el estudiante es de reingreso o arrastre.
Respondemos Sí (S):
Entonces se registra la materia Fundamentos de Programación en su historial.
Y se solicita la calificación obtenida en dicha materia.
Si se responde No (N):
El estudiante se registra como estudiante de primer semestre.
El sistema muestra la materia que el estudiante desea cursar (Estructuras de Datos) e informa el prerrequisito necesario.
El estudiante decide si desea solicitar el cupo.
Si solicita el cupo, el sistema verifica si el estudiante posee el prerrequisito en su historial académico.
Si cumple el prerrequisito, se evalúa la nota obtenida:
Si la nota es mayor o igual a 7.0, la matrícula es aprobada.
Si la nota es 10.0, además se muestra un mensaje de reconocimiento como Tutor de Programación.
Si la nota es menor a 7.0, la matrícula es rechazada.
Si el estudiante no posee el prerrequisito, la matrícula también es rechazada.
Finalmente, el sistema muestra el resultado del proceso.