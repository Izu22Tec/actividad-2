public class Participante2 {
    private String nombre;
    private double[] calificaciones;

    public Participante2(String nombre, double[] calificaciones) {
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


    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    public String getNombre() {
        return nombre;
    }

    public double[] getCalificaciones() {
        return calificaciones;
    }

    public static void main(String[] args) {
        double[] notas = {85, 90, 78, 88, 92};
        Participante2 p1 = new Participante2("Raúl", notas);

        double promedio = p1.calcularPromedio(p1.getCalificaciones());
        char calificacionFinal = p1.obtenerCalificacionFinal(promedio);

        System.out.println("Nombre del participante: " + p1.getNombre());
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación final: " + calificacionFinal);}

    }