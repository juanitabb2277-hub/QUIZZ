import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Paciente> lstpacientes = new ArrayList<>();

        int opcion;

        do {
            System.out.println("--- MENU ---");
            System.out.println("1. Registrar Particular");
            System.out.println("2. Registrar EPS");
            System.out.println("3. Registrar VIP");
            System.out.println("4. Buscar por documento");
            System.out.println("5. Mostrar todos");
            System.out.println("6. Mostrar por tipo");
            System.out.println("7. Calcular costo");
            System.out.println("8. Consultas costosas");
            System.out.println("9. Mayor pago");
            System.out.println("10. Salir");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("===BIENVENIDOS A REGISTRAR PACIENTE PARTICULAR====");
                    System.out.print("Nombre: ");
                    String n1 = teclado.nextLine();
                    System.out.print("Documento: ");
                    String d1 = teclado.nextLine();
                    System.out.print("Costo: ");
                    double c1 = teclado.nextDouble();

                    lstpacientes.add(new PacienteParticular(c1, d1, n1));
                    break;

                case 2:
                    System.out.println("====BIENVENIDOS A REGISTRAR PACIENTE POR EPS====");
                    System.out.print("Nombre: ");
                    String n2 = teclado.nextLine();
                    System.out.print("Documento: ");
                    String d2 = teclado.nextLine();
                    System.out.print("Costo: ");
                    double c2 = teclado.nextDouble();
                    System.out.print("Años fidelidad: ");
                    int af2 = teclado.nextInt();

                    lstpacientes.add(new PacienteEPS(c2, d2, n2, af2));
                    break;

                case 3:
                    System.out.println("===BIENVENIDOS A REGISTRAR PACIENTE VIP======");
                    System.out.print("Nombre: ");
                    String n3 = teclado.nextLine();
                    System.out.print("Documento: ");
                    String d3 = teclado.nextLine();
                    System.out.print("Costo: ");
                    double c3 = teclado.nextDouble();
                    System.out.print("Años fidelidad: ");
                    int af3 = teclado.nextInt();

                    lstpacientes.add(new PacienteVIP(c3, d3, n3, af3));
                    break;

                case 4:
                    System.out.println("======BIENVENIDOS A BUSCAR PACIENTE POR DOCUMENTO======");
                    System.out.print("Documento: ");
                    String buscar = teclado.nextLine();

                    boolean encontrado = false;

                    for (Paciente p : lstpacientes) {
                        if (p.getDocumento().equalsIgnoreCase(buscar)) {
                            p.mostrarDatos(p.calcularCostoFinal());
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("No encontrado");
                    }
                    break;

                case 5:
                    System.out.println("-----LISTA DE PACIENTES------");
                    for (Paciente p : lstpacientes) {
                        p.mostrarDatos(p.calcularCostoFinal());
                    }
                    break;

                case 6:
                    System.out.println("----LISTA POR TIPOS DE PACIENTES");
                    System.out.println("Selccione cual desea buscar");
                    System.out.println("1.Paciente particular 2. Paciente por EPS 3.Paciente VIP");
                    int tipo = teclado.nextInt();

                    for (Paciente p : lstpacientes) {
                        if ((tipo == 1 && p instanceof PacienteParticular) ||
                                (tipo == 2 && p instanceof PacienteEPS) ||
                                (tipo == 3 && p instanceof PacienteVIP)) {

                            p.mostrarDatos(p.calcularCostoFinal());
                        }
                    }
                    break;

                case 7:
                    System.out.println("=====BIENVENIDO A CALCULAR COSTO=====");
                    System.out.println("Primero ingrese su documento: ");
                    System.out.print("Documento: ");
                    String doc = teclado.nextLine();

                    for (Paciente p : lstpacientes) {
                        if (p.getDocumento().equalsIgnoreCase(doc)) {
                            System.out.println("Costo final: " + p.calcularCostoFinal());
                        }
                    }
                    break;

                case 8:
                    System.out.println("====BIENVENIDO A CONSULTAS COSTOSAS======");
                    for (Paciente p : lstpacientes) {
                        if (p.esConsultaCostosa()) {
                            p.mostrarDatos(p.calcularCostoFinal());
                        }
                    }
                    break;

                case 9:
                    System.out.println("=====BIENVENIDO A MAYOR PAGO======");
                    Paciente mayor = null;
                    double max = 0;

                    for (Paciente p : lstpacientes) {
                        double total = p.calcularCostoFinal();
                        if (total > max) {
                            max = total;
                            mayor = p;
                        }
                    }

                    if (mayor != null) {
                        mayor.mostrarDatos(max);
                    }
                    break;
            }

        } while (opcion != 10);
    }
}