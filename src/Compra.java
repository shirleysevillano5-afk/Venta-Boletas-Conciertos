public class Compra {
    private final String nombre;
    private final String apellido;
    private final String cedula;
    private final Evento evento;
    private final int cantidad;
    private final String metodoPago;

    public Compra(
            String nombre,
            String apellido,
            String cedula,
            Evento evento,
            int cantidad,
            String metodoPago
    ) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.evento = evento;
        this.cantidad = cantidad;
        this.metodoPago = metodoPago;
    }

    public String getCedula() {
        return cedula;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " " + apellido
                + "\nCédula: " + cedula
                + "\nEvento: " + evento.getNombre()
                + "\nBoletas: " + cantidad
                + "\nPago: " + metodoPago;
    }
}