package vista;

import controlador.Planificador;
import modelo.Proceso;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class VentanaPrincipal extends JFrame {

    public JComboBox<String> comboAlgoritmo;
    public JButton btnCalcular;
    public JTable tabla;

    public VentanaPrincipal() {

        setTitle("Planificador SO");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🎨 colores pastel
        Color fondo = new Color(230, 240, 255);

        JPanel panel = new JPanel();
        panel.setBackground(fondo);

        comboAlgoritmo = new JComboBox<>(new String[]{
                "FCFS", "SJF", "Round Robin", "Prioridades"
        });

        btnCalcular = new JButton("Calcular");

        panel.add(comboAlgoritmo);
        panel.add(btnCalcular);

        add(panel, BorderLayout.NORTH);

        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // 🔥 acción del botón
        btnCalcular.addActionListener(e -> ejecutar());
    }

    private void ejecutar() {

        List<Proceso> procesos = new ArrayList<>();

        // 🔹 datos de prueba
        procesos.add(new Proceso(1, 0, 5, 2));
        procesos.add(new Proceso(2, 1, 3, 1));
        procesos.add(new Proceso(3, 2, 8, 3));

        String op = comboAlgoritmo.getSelectedItem().toString();

        switch (op) {

            case "FCFS" -> {
                Planificador.fcfs(procesos);
                JOptionPane.showMessageDialog(this, "No apropiativa");
            }

            case "SJF" -> {
                Planificador.sjf(procesos);
                JOptionPane.showMessageDialog(this, "No apropiativa");
            }

            case "Round Robin" -> {
                Planificador.roundRobin(procesos, 2);
                JOptionPane.showMessageDialog(this, "Apropiativa");
            }

            case "Prioridades" -> {
                Planificador.prioridades(procesos);
                JOptionPane.showMessageDialog(this, "Puede ser ambas");
            }
        }

        mostrarTabla(procesos);
    }

    private void mostrarTabla(List<Proceso> procesos) {

        String[] columnas = {
                "ID", "Llegada", "Ráfaga",
                "Inicio", "Fin", "Retorno", "Espera"
        };

        DefaultTableModel model = new DefaultTableModel(columnas, 0);

        for (Proceso p : procesos) {
            model.addRow(new Object[]{
                    p.id,
                    p.llegada,
                    p.rafaga,
                    p.inicio,
                    p.fin,
                    p.retorno,
                    p.espera
            });
        }

        tabla.setModel(model);
    }
}