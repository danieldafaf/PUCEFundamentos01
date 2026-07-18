void main() {
    println("""
        ===========================================
        |   SISTEMA DE MATRÍCULA - PUCE TEC       |
        |      Carrera de Desarrollo de Software  |
        ===========================================
        """);

    String nombreEstudiante = "";
    String materiaPrerequisito = "Fundamentos de Programación";
    double notaPrerequisito  = 0.0;
    
    nombreEstudiante = readln("Ingrese el nombre del estudiante: ");
    String opcionReingreso = readln("¿Es estudiante de reingreso o arrastre? (S/N): ");

    String[] historialMaterias = new String[0]; 

    if (opcionReingreso.equalsIgnoreCase("S")) {
        historialMaterias = new String[]{ materiaPrerequisito };
        String inputNota = readln("Ingrese la nota final obtenida en '" + materiaPrerequisito + "' (0-10): ");
        notaPrerequisito = Double.parseDouble(inputNota);
    } else {
        println("-> Registrando como estudiante de Primer Semestre...");
    }

    println("\n--- MATERIA A SOLICITAR ---");
    println("Materia destino: [ Estructuras de Datos ] (Requisito: Haber aprobado Fundamentos con >= 7.0)");
    String reqCupo = readln("¿Desea solicitar el cupo para esta materia? (S/N): ");

    if (reqCupo.equalsIgnoreCase("S")) {
        boolean p1 = false;

        for (int i = 0; i < historialMaterias.length; i++) {
            if (historialMaterias[i].equals(materiaPrerequisito)) {
                p1 = true;
            }
        }

        String resultadoMatricula = switch (String.valueOf(p1)) {
            case "true" -> {
                if (notaPrerequisito >= 7.0) {
                    yield "MATRÍCULA APROBADA: Cumple con el prerrequisito.";
                } else {
                    yield "MATRÍCULA RECHAZADA: Reprobó el prerrequisito con " + notaPrerequisito;
                }
            }
            case "false" -> "MATRÍCULA RECHAZADA: No cuenta con el prerrequisito en su historial.";
            default -> "Error del sistema.";
        };

        println("\n[RESULTADO]: " + resultadoMatricula);

    } else {
        println("\nProceso finalizado. No se solicitaron materias de segundo nivel.");
    }
}
