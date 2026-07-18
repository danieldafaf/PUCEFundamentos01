import java.util.Scanner;

public class Matrícula {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
        ===========================================
        |   SISTEMA DE MATRÍCULA - PUCE TEC       |
        |      Carrera de Desarrollo de Software  |
        ===========================================

        """);

    String nombreEstudiante = "";
    String materiaPrerequisito = "Fundamentos de Programación";
    double notaPrerequisito  = 0.0;
    
    System.out.println("Bienvenido al sistema de matrícula de la PUCE TEC.");
    
    System.out.print("Ingrese el nombre completo del estudiante: ");
    nombreEstudiante = scanner.nextLine();
    
    System.out.print("¿Es estudiante de reingreso o arrastre? (S/N): ");
    String opcionReingreso = scanner.nextLine();

    String[] historialMaterias = new String[0]; 

    if (opcionReingreso.equalsIgnoreCase("S")) {

        historialMaterias = new String[]{ materiaPrerequisito };

        System.out.print("Ingrese la nota final obtenida en '" + materiaPrerequisito + "' (0-10): ");
        String inputNota = scanner.nextLine();

        notaPrerequisito = Double.parseDouble(inputNota);
        
    } else {
        System.out.println("-> Registrando como estudiante de Primer Semestre...");
    }

    System.out.println("\n--- MATERIA A SOLICITAR ---");

    System.out.println("Materia destino: [ Estructuras de Datos ] (Requisito: Haber aprobado Fundamentos con >= 7.0)");

    System.out.print("¿Desea solicitar el cupo para esta materia? (S/N): ");
    String solicitarcupo = scanner.nextLine();

    if (solicitarcupo.equalsIgnoreCase("S")) {

        boolean tienelosPrerrequisitos = false;

        for (int i = 0; i < historialMaterias.length; i++) {

            if (historialMaterias[i].equals(materiaPrerequisito)) {

                tienelosPrerrequisitos = true;
            }
        }

        String resultadoMatricula = switch (String.valueOf(tienelosPrerrequisitos)) {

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

        System.out.println("\n[RESULTADO]");
        println(resultadoMatricula);


    } else {
        println("\nProceso finalizado. No se solicitaron materias de segundo nivel.");
    }
}
