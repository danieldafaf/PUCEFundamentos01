import java.util.Scanner;

public class Matricula {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("""
                ===========================================
                |   SISTEMA DE MATRÍCULA - PUCE TEC       |
                |      Carrera de Desarrollo de Software  |
                ===========================================
                """);

        String nombreEstudiante;
        String materiaPrerrequisito = "Fundamentos de Programación";
        double notaPrerrequisito = 0.0;

        System.out.println("Bienvenido al sistema de matrícula de la PUCE TEC.");

        System.out.print("Ingrese el nombre completo del estudiante: ");
        nombreEstudiante = scanner.nextLine();

        System.out.print("¿Es estudiante de reingreso o arrastre? (S/N): ");
        String opcionReingreso = scanner.nextLine();

        // Se inicializa como arreglo vacío para evitar NullPointerException.
        String[] historialMaterias = new String[0];

        if (opcionReingreso.equalsIgnoreCase("S")) {

            historialMaterias = new String[]{materiaPrerrequisito};

            System.out.print(
                    "Ingrese la nota final obtenida en '"
                    + materiaPrerrequisito
                    + "' (0-10): "
            );

            String inputNota = scanner.nextLine();
            notaPrerrequisito = Double.parseDouble(inputNota);

        } else {
            System.out.println(
                    "-> Registrando como estudiante de Primer Semestre..."
            );
        }

        System.out.println("\n--- MATERIA A SOLICITAR ---");

        System.out.println(
                "Materia destino: [ Estructuras de Datos ] "
                + "(Requisito: Haber aprobado Fundamentos con >= 7.0)"
        );

        System.out.print(
                "¿Desea solicitar el cupo para esta materia? (S/N): "
        );

        String solicitarCupo = scanner.nextLine();

        if (solicitarCupo.equalsIgnoreCase("S")) {

            boolean tienePrerrequisito = false;

            for (int i = 0; i < historialMaterias.length; i++) {

                if (historialMaterias[i].equals(materiaPrerrequisito)) {
                    tienePrerrequisito = true;
                    break;
                }
            }

            String resultadoMatricula;

            if (tienePrerrequisito) {

                if (notaPrerrequisito >= 7.0) {

                    resultadoMatricula =
                            "MATRÍCULA APROBADA: Cumple con el prerrequisito.";

                    if (notaPrerrequisito == 10.0) {
                        resultadoMatricula +=
                                "\n¡Felicidades! Ha sido seleccionado como "
                                + "Tutor de Programación del PUCE TEC "
                                + "para este semestre.";
                    }

                } else {

                    resultadoMatricula =
                            "MATRÍCULA RECHAZADA: Reprobó el prerrequisito con "
                            + notaPrerrequisito;
                }

            } else {

                resultadoMatricula =
                        "MATRÍCULA RECHAZADA: No cuenta con el prerrequisito "
                        + "en su historial.";
            }

            System.out.println("\n[RESULTADO]: " + resultadoMatricula);

        } else {

            System.out.println(
                    "\nProceso finalizado. "
                    + "No se solicitaron materias de segundo nivel."
            );
        }

        scanner.close();
    }
}
