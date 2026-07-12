package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VentanaPlanta extends JFrame {
    private JTextArea txtCinta;
    private JTextArea txtContenedores;
    private JButton btnSimular;
    private JButton btnProcesar;
    private JButton btnVaciar;

    public VentanaPlanta() {
        setTitle("EcoRecycle Tech SA - Panel de Control");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInfo = new JPanel(new GridLayout(1, 2, 10, 10));
        
        txtCinta = new JTextArea();
        txtCinta.setBorder(BorderFactory.createTitledBorder("Cinta Transportadora (Espera)"));
        txtCinta.setEditable(false);
        
        txtContenedores = new JTextArea();
        txtContenedores.setBorder(BorderFactory.createTitledBorder("Estado de Contenedores (% Llenado)"));
        txtContenedores.setEditable(false);

        panelInfo.add(new JScrollPane(txtCinta));
        panelInfo.add(new JScrollPane(txtContenedores));
        add(panelInfo, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        btnSimular = new JButton("Simular Entrada Residuo");
        btnProcesar = new JButton("Procesar Residuo");
        btnVaciar = new JButton("Vaciar Contenedores");

        panelBotones.add(btnSimular);
        panelBotones.add(btnProcesar);
        panelBotones.add(btnVaciar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    public void actualizarCinta(String texto) { txtCinta.setText(texto); }
    public void actualizarContenedores(String texto) { txtContenedores.setText(texto); }
    public void mostrarAlerta(String mensaje) { JOptionPane.showMessageDialog(this, mensaje, "Aviso del Sistema", JOptionPane.WARNING_MESSAGE); }

    public void addSimularListener(ActionListener listen) { btnSimular.addActionListener(listen); }
    public void addProcesarListener(ActionListener listen) { btnProcesar.addActionListener(listen); }
    public void addVaciarListener(ActionListener listen) { btnVaciar.addActionListener(listen); }
}