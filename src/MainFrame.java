import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private final CompraService compraService = new CompraService();

    private final List<Evento> eventos = List.of(
            new Evento("Noche de Rock", "15 de enero de 2027", "Cali"),
            new Evento("Festival Pop", "22 de enero de 2027", "Bogotá"),
            new Evento("Concierto Latino", "5 de febrero de 2027", "Medellín")
    );

    private int indiceEvento = 0;

    public MainFrame() {
        setTitle("Caliventas - Venta de boletas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        JTabbedPane pestañas = new JTabbedPane();
        pestañas.addTab("Eventos", crearPanelEventos());
        pestañas.addTab("Comprar boletas", crearPanelCompra());

        JPanel cerrarPanel = new JPanel(new GridBagLayout());
        JButton cerrarButton = new JButton("Cerrar sesión");
        cerrarButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        cerrarPanel.add(cerrarButton);
        pestañas.addTab("Cerrar sesión", cerrarPanel);

        add(pestañas);
    }

    private JPanel crearPanelEventos() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Conciertos próximos", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel eventoLabel = new JLabel("", SwingConstants.CENTER);
        eventoLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        actualizarEvento(eventoLabel);

        JButton anterior = new JButton("Anterior");
        JButton siguiente = new JButton("Siguiente");

        anterior.addActionListener(e -> {
            indiceEvento = (indiceEvento - 1 + eventos.size()) % eventos.size();
            actualizarEvento(eventoLabel);
        });

        siguiente.addActionListener(e -> {
            indiceEvento = (indiceEvento + 1) % eventos.size();
            actualizarEvento(eventoLabel);
        });

        JPanel controles = new JPanel();
        controles.add(anterior);
        controles.add(siguiente);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(eventoLabel, BorderLayout.CENTER);
        panel.add(controles, BorderLayout.SOUTH);

        return panel;
    }

    private void actualizarEvento(JLabel etiqueta) {
        Evento evento = eventos.get(indiceEvento);
        etiqueta.setText(
                "<html><div style='text-align:center;'>"
                        + "<h2>" + evento.getNombre() + "</h2>"
                        + "<p>" + evento.toString() + "</p>"
                        + "</div></html>"
        );
    }

    private JPanel crearPanelCompra() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.fill = GridBagConstraints.HORIZONTAL;

        JTextField nombreField = new JTextField(20);
        JTextField apellidoField = new JTextField(20);
        JTextField cedulaField = new JTextField(20);
        JComboBox<Evento> eventoCombo = new JComboBox<>(eventos.toArray(new Evento[0]));
        JSpinner cantidadSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 3, 1)
        );

        JRadioButton debito = new JRadioButton("Tarjeta débito");
        JRadioButton credito = new JRadioButton("Tarjeta de crédito");
        ButtonGroup metodosPago = new ButtonGroup();
        metodosPago.add(debito);
        metodosPago.add(credito);

        int fila = 0;
        agregarFila(panel, c, fila++, "Primer nombre:", nombreField);
        agregarFila(panel, c, fila++, "Primer apellido:", apellidoField);
        agregarFila(panel, c, fila++, "Cédula:", cedulaField);
        agregarFila(panel, c, fila++, "Evento:", eventoCombo);
        agregarFila(panel, c, fila++, "Cantidad:", cantidadSpinner);

        JPanel pagosPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pagosPanel.add(debito);
        pagosPanel.add(credito);
        agregarFila(panel, c, fila++, "Método de pago:", pagosPanel);

        JButton comprarButton = new JButton("Confirmar compra");
        c.gridx = 0;
        c.gridy = fila;
        c.gridwidth = 2;
        panel.add(comprarButton, c);

        comprarButton.addActionListener(e -> {
            String metodoPago = null;

            if (debito.isSelected()) {
                metodoPago = "Débito";
            } else if (credito.isSelected()) {
                metodoPago = "Crédito";
            }

            String resultado = compraService.registrarCompra(
                    nombreField.getText(),
                    apellidoField.getText(),
                    cedulaField.getText(),
                    (Evento) eventoCombo.getSelectedItem(),
                    (Integer) cantidadSpinner.getValue(),
                    metodoPago
            );

            boolean compraExitosa = resultado.startsWith("Compra registrada");

            JOptionPane.showMessageDialog(
                    this,
                    resultado,
                    compraExitosa ? "Compra" : "Validación",
                    compraExitosa
                            ? JOptionPane.INFORMATION_MESSAGE
                            : JOptionPane.WARNING_MESSAGE
            );

            if (compraExitosa) {
                nombreField.setText("");
                apellidoField.setText("");
                cedulaField.setText("");
                cantidadSpinner.setValue(1);
                metodosPago.clearSelection();
            }
        });

        return panel;
    }

    private void agregarFila(
            JPanel panel,
            GridBagConstraints c,
            int fila,
            String etiqueta,
            Component campo
    ) {
        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = fila;
        panel.add(new JLabel(etiqueta), c);

        c.gridx = 1;
        panel.add(campo, c);
    }
}