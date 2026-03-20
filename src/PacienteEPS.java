public class PacienteEPS extends Paciente {
    private double aniosFidelidad;
    public PacienteEPS(double costoConsulta, String documento, String nombre, int aniosFidelidad) {
        super(costoConsulta, documento, nombre);
        this.aniosFidelidad = aniosFidelidad;
    }

    public double getAniosFidelidad() {
        return aniosFidelidad;
    }

    public void setAniosFidelidad(double aniosFidelidad) {
        this.aniosFidelidad = aniosFidelidad;
    }

    @Override
    public double calcularCostoFinal() {
        double porcentaje;

        if (aniosFidelidad >= 10) {
            porcentaje = 0.40;
        } else if (aniosFidelidad >= 5) {
            porcentaje = 0.30;
        } else {
            porcentaje = 0.20;
        }

        double total = mostrarDatos(porcentaje);

        if (total > 300000) {
            total = 300000;
        }

        return total;
    }

    @Override
    public double mostrarDatos(double costoFinal) {
        super.mostrarDatos(costoFinal);
        System.out.println("Años fidelidad: " + aniosFidelidad);
        return costoFinal;
    }
}


