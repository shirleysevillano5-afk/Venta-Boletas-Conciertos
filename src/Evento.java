public class Evento {
    private final String nombre;
    private final String fecha;
    private final String lugar;

    public Evento(String nombre, String fecha, String lugar) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " | " + fecha + " | " + lugar;
    }
}
    

