import java.util.ArrayList;
import java.util.List;

public class CompraService {
    private final List<Compra> compras = new ArrayList<>();

    public String registrarCompra(
            String nombre,
            String apellido,
            String cedula,
            Evento evento,
            int cantidad,
            String metodoPago
    ) {
        if (nombre == null || nombre.isBlank()
                || apellido == null || apellido.isBlank()
                || cedula == null || cedula.isBlank()) {
            return "Completa nombre, apellido y cédula.";
        }

        if (evento == null) {
            return "Selecciona un evento.";
        }

        if (cantidad < 1 || cantidad > 3) {
            return "La cantidad debe estar entre 1 y 3.";
        }

        if (metodoPago == null) {
            return "Selecciona débito o crédito.";
        }

        int boletasAnteriores = 0;

        for (Compra compra : compras) {
            if (compra.getCedula().equals(cedula.trim())) {
                boletasAnteriores += compra.getCantidad();
            }
        }

        if (boletasAnteriores + cantidad > 3) {
            return "Esta cédula ya tiene " + boletasAnteriores
                    + " boleta(s). El máximo acumulado es 3.";
        }

        Compra nuevaCompra = new Compra(
                nombre.trim(),
                apellido.trim(),
                cedula.trim(),
                evento,
                cantidad,
                metodoPago
        );

        compras.add(nuevaCompra);

        return "Compra registrada correctamente.\n\n" + nuevaCompra;
    }
}