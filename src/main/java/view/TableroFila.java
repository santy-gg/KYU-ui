package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import controller.FilaController;
import model.FilaVirtual;
import model.Observer;
import model.Usuario;

public class TableroFila implements Observer {
	private final FilaVirtual filaVirtual;
    private final FilaController filaController;
    
    private JFrame frame;
    private JTextField txtUsuario;
    private JButton btnIngresar;
    private JTextArea areaFila;

    public TableroFila(FilaVirtual filaVirtual, FilaController filaController) {
        this.filaVirtual = filaVirtual;
        this.filaController = filaController;
        this.filaVirtual.attach(this);
        
        initUI();
    }
    
    private void initUI() {
        frame = new JFrame("KYU - Fila Virtual");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel panelSuperior = new JPanel(new FlowLayout());
        txtUsuario = new JTextField(12);
        btnIngresar = new JButton("Ingresar a la Fila");

        btnIngresar.addActionListener(e -> {
            String id = txtUsuario.getText().trim();
            if (!id.isEmpty()) {
                filaController.handleIngresar(id);
                txtUsuario.setText("");
            }
        });

        panelSuperior.add(new JLabel("Usuario:"));
        panelSuperior.add(txtUsuario);
        panelSuperior.add(btnIngresar);

        areaFila = new JTextArea();
        areaFila.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaFila);

        frame.add(panelSuperior, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
    }

    public void display() {
    	frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        update();
    }

    @Override
    public void update() {
        List<Usuario> usuarios = filaVirtual.getUsuarios();
        
        StringBuilder builder = new StringBuilder();
        builder.append("=== ESTADO DE LA FILA ===\n\n");

        if (usuarios.isEmpty()) {
            builder.append("(Fila vacía)\n");
        } else {
            for (int i = 0; i < usuarios.size(); i++) {
                builder.append("Posición ").append(i + 1)
                       .append(" -> ").append(usuarios.get(i).getId())
                       .append("\n");
            }
        }

        areaFila.setText(builder.toString());
    }
}
