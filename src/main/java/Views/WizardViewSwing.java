package Views;

import Controllers.WizardController;
import Models.Wizard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class WizardViewSwing extends JFrame {

    private WizardController controller;
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtName, txtAge, txtId;

    public WizardViewSwing() throws SQLException {
        controller = new WizardController();
        setTitle("🏠 Hogwarts - Gestion de magos");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //panel principal
        JPanel panel = new JPanel(new BorderLayout());
        add(panel);

        //tabla
        model = new DefaultTableModel(new String[]{"ID", "Nombre", "Edad"}, 0);
        table = new JTable(model);
        panel.add(table);

        //botones
        JButton btnAdd = new JButton("Agregar");
        JButton btnDelete = new JButton("Eliminar");
        JButton btnEdit = new JButton("Editar");
        JButton btnRefresh = new JButton("Actualizar");

        JPanel inputPanel = new JPanel();

        panel.add(inputPanel, BorderLayout.SOUTH);

        inputPanel.add(new JLabel("ID"));
        txtId = new JTextField(5);
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("Name"));
        txtName = new JTextField(10);
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Age"));
        txtAge = new JTextField(5);
        inputPanel.add(txtAge);

        inputPanel.add(btnAdd);
        inputPanel.add(btnDelete);
        inputPanel.add(btnEdit);
        inputPanel.add(btnRefresh);


        btnAdd.addActionListener( e -> {
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            controller.addWizard(name,age);
            loadData();
        });

        btnDelete.addActionListener(e -> {
            int id = Integer.parseInt(txtId.getText());
            controller.deleteWizard(id);
            loadData();
        });

        btnRefresh.addActionListener( e -> {
            loadData();
        });

        btnEdit.addActionListener( e -> {
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            int id = Integer.parseInt(txtId.getText());
            controller.updateWizard(id, name, age);
            loadData();
        });

        loadData();
    }


    private void loadData() {
        model.setRowCount(0);
        List<Wizard> wizards = controller.getAllWizards();
        if (wizards!=null){
            for(Wizard w: wizards){
                model.addRow(new Object[]{w.getId(), w.getName(), w.getAge()});
            }
        }

    }

}
