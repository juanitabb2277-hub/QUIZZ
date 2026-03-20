public class PacienteVIP extends Paciente{
    private int aniosFidelidad;

    public PacienteVIP(double costoConsulta, String documento, String nombre, int aniosFidelidad) {
        super(costoConsulta, documento, nombre);
        this.aniosFidelidad = aniosFidelidad;
    }

    @Override
    public double calcularCostoFinal() {
        double total = aplicarDescuento(0.50);
        return total;
    }

    @Override
    public double mostrarDatos(double costoFinal) {
        super.mostrarDatos(costoFinal);
        System.out.println("Paciente VIP - Años fidelidad: " + aniosFidelidad);
        return costoFinal;
    }
}
