public class AvionCarga extends Vehiculo {

    // Constructor que llama al constructor de la clase padre
    public AvionCarga(String matricula) {
        super(matricula);
    }

    // Aquí implementamos el método abstracto del padre con la fórmula del avión

    @Override
    public double calcularTiempoViaje(double distanciaKm) {
        double tiempo = distanciaKm / 600.0;
        return tiempo;
    }

}