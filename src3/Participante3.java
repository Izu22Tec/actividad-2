public class Participante3 {
    private String nombre;
    private double[] calificaciones; // array para 5 calificaciones

    // Constructor
    public Participante3(String nombre, double[] calificaciones) {
        this.nombre = nombre;
        if (calificaciones.length == 5) {
            this.calificaciones = calificaciones;
        } else {
            throw new IllegalArgumentException("Se requieren exactamente 5 calificaciones.");
        }
    }

    // Método 1: Calcular promedio
    public double calcularPromedio(double[] calificaciones) {
        double suma = 0;
        for (double calificacion : calificaciones) {
            suma += calificacion;
        }
        return suma / calificaciones.length;
    }

    // Método 2: Obtener calificación final en letra según promedio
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

    // Método 3: Imprimir resultados
    public void imprimirResultados(String nombre, double[] calificaciones, double promedio, char calificacion) {
        System.out.println("Nombre del estudiante: " + nombre);
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Calificación " + (i + 1) + ": " + calificaciones[i]);
        }
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
    }

    // Programa principal para probar
    public static void main(String[] args) {
        double[] notas = {85, 90, 78, 88, 92};
        Participante3 p1 = new Participante3("Raúl", notas); // ✅ ahora sí usa Participante3

        double promedio = p1.calcularPromedio(p1.getCalificaciones());
        char calificacionFinal = p1.obtenerCalificacionFinal(promedio);

        // Llamada al método para imprimir resultados
        p1.imprimirResultados(p1.getNombre(), p1.getCalificaciones(), promedio, calificacionFinal);
    }

    // Métodos de apoyo (getters)
    public String getNombre() {
        return nombre;
    }

    public double[] getCalificaciones() {
        return calificaciones;
    }
}
