public class Main {
    public static void main(String[] args) {

        // Creamos los objetos
        Camion miCamion = new Camion("CAM-1234");
        AvionCarga miAvion = new AvionCarga("AVI-9999");

        // Definimos una distancia de prueba en kilómetros
        double distanciaPrueba = 1200.0;

        // Mostramos los resultados en consola
        System.out.println("Para una distancia de " + distanciaPrueba + " km:");

        System.out.println("El camión con matrícula " + miCamion.getMatricula() +
                " tardará: " + miCamion.calcularTiempoViaje(distanciaPrueba) + " horas.");

        System.out.println("El avión con matrícula " + miAvion.getMatricula() +
                " tardará: " + miAvion.calcularTiempoViaje(distanciaPrueba) + " horas.");
    }
}