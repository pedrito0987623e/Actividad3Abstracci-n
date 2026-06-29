public class Camion extends Vehiculo {

    // Constructor que llama al constructor de la clase padre usando "super"
    public Camion(String matricula) {
        super(matricula);
    }

    // Aquí simplementamos el método abstracto del padre

    @Override
    public double calcularTiempoViaje(double distanciaKm) {
        double tiempo = distanciaKm / 80.0;
        return tiempo;
    }

}