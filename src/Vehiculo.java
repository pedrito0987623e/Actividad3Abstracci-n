public abstract class Vehiculo {

    // Atributo encapsulado (privado)
    private String matricula;

    // Constructor de la clase
    public Vehiculo(String matricula) {
        this.matricula = matricula;
    }

    // para obtener matricula
    public String getMatricula() {
        return matricula;
    }

    // método abstracto (no tiene código aquí, se define en las clases hijas)
    public abstract double calcularTiempoViaje(double distanciaKm);

}
