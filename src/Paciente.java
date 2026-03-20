public class Paciente {
        protected String nombre;
        protected String documento;
        protected double costoConsulta;

        public Paciente() {}

        public Paciente(double costoConsulta, String documento, String nombre) {
            this.costoConsulta = costoConsulta;
            this.documento = documento;
            this.nombre = nombre;
        }

        public String getDocumento() {
            return documento;
        }

        public double calcularCostoFinal() {
            return costoConsulta;
        }

        public double mostrarDatos(double costoFinal) {
            System.out.println("Nombre: " + nombre);
            System.out.println("Documento: " + documento);
            System.out.println("Costo final: " + costoFinal);
            return costoFinal;
        }

        public double aplicarDescuento(double porcentaje) {
            return costoConsulta - (costoConsulta * porcentaje);
        }

        public double aplicarRecargo(double porcentaje) {
            return costoConsulta + (costoConsulta * porcentaje);
        }

        public boolean esConsultaCostosa() {
            return costoConsulta > 300000;
        }
    }

