public class Participante {

    private String nombre;
    private double[] calificaciones;


    public Participante(String nombre, double[] calificaciones) {
        this.nombre = nombre;
        if (calificaciones.length == 5) {
            this.calificaciones = calificaciones;
        } else {
            throw new IllegalArgumentException("Se requieren exactamente 5 calificaciones.");
        }
    }

    public double calcularPromedio(double[] calificaciones) {
        double suma = 0;
        for (double calificacion : calificaciones) {
            suma += calificacion;
        }
        return suma / calificaciones.length;
    }


    public String getNombre() {
        return nombre;
    }


    public double[] getCalificaciones() {
        return calificaciones;
    }

    public static void main(String[] args) {
        double[] notas = {85, 90, 78, 88, 92};
        Participante p1 = new Participante("Raúl", notas);

        double promedio = p1.calcularPromedio(p1.getCalificaciones());
        System.out.println("Nombre del participante: " + p1.getNombre());
        System.out.println("Promedio: " + promedio);
    }
}
