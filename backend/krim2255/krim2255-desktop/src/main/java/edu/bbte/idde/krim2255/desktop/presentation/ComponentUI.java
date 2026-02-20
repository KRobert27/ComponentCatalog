package edu.bbte.idde.krim2255.desktop.presentation;

import edu.bbte.idde.krim2255.backend.service.ComponentService;
import edu.bbte.idde.krim2255.backend.service.exceptions.NotFoundServiceException;
import edu.bbte.idde.krim2255.backend.service.exceptions.ServiceException;
import edu.bbte.idde.krim2255.backend.model.Component;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

public class ComponentUI extends JFrame {

    private static ComponentService componentService = new ComponentService();

    public static void main(String[] args) {

        JFrame frame = new JFrame("Computer components");
        frame.setSize(800, 800);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1));


        DefaultTableModel defaultTableModel = new DefaultTableModel();
        defaultTableModel.addColumn("Id");
        defaultTableModel.addColumn("Name");
        defaultTableModel.addColumn("Type");
        defaultTableModel.addColumn("Price");
        defaultTableModel.addColumn("Weight");
        defaultTableModel.addColumn("InStock");

        JTable table = new JTable(defaultTableModel);
        JScrollPane scrollPane = new JScrollPane(table);


        panel.add(scrollPane);
        JButton refreshButton = new JButton("Refresh");
        panel.add(refreshButton);

        JButton addButton = new JButton("Add New Component");
        panel.add(addButton);

        JButton updateButton = new JButton("Update Component");
        panel.add(updateButton);

        JButton deleteButton = new JButton("Delete Component");
        panel.add(deleteButton);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddComponentDialog();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Collection<Component> components = new ArrayList<>();
                try {
                    components = componentService.findAll();
                } catch (NotFoundServiceException | ServiceException ex) {
                    JOptionPane.showMessageDialog(
                            frame != null ? frame : null,
                            "Components not found.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
                defaultTableModel.setNumRows(0);
                for (Component component : components) {
                    defaultTableModel.addRow(
                            new Object[]{component.getId(), component.getName(), component.getType(),
                                    component.getPrice(), component.getWeight(), component.getInStock()});
                }
                panel.repaint();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int selectedRow = table.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(
                            frame, "Please select a component to update.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                showUpdateComponentDialog(defaultTableModel, selectedRow);
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showDeleteComponentDialog();
            }
        });

        frame.add(panel);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private static void showAddComponentDialog() {
        JDialog addDialog = new JDialog();
        addDialog.setTitle("Add New Component");
        addDialog.setSize(400, 300);
        addDialog.setLayout(new GridLayout(6, 2));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel typeLabel = new JLabel("Type:");
        JTextField typeField = new JTextField();

        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField();

        JLabel weightLabel = new JLabel("Weight (kg):");
        JTextField weightField = new JTextField();

        JLabel stockLabel = new JLabel("In Stock:");
        JCheckBox stockCheckBox = new JCheckBox();

        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        addDialog.add(nameLabel);
        addDialog.add(nameField);
        addDialog.add(typeLabel);
        addDialog.add(typeField);
        addDialog.add(priceLabel);
        addDialog.add(priceField);
        addDialog.add(weightLabel);
        addDialog.add(weightField);
        addDialog.add(stockLabel);
        addDialog.add(stockCheckBox);
        addDialog.add(cancelButton);
        addDialog.add(saveButton);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            addDialog, "Name cannot be empty", "Validation Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String type = typeField.getText().trim();
                if (type.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            addDialog, "Type cannot be empty", "Validation Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double price;
                try {
                    price = Double.parseDouble(priceField.getText().trim());
                    if (price < 0) {
                        JOptionPane.showMessageDialog(
                                addDialog, "Price must be a positive number.",
                                "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            addDialog, "Price must be a valid number.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double weight;
                try {
                    weight = Double.parseDouble(weightField.getText().trim());
                    if (weight < 0) {
                        JOptionPane.showMessageDialog(
                                addDialog, "Weight must be a positive number.",
                                "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            addDialog, "Weight must be a valid number.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    componentService.create(new Component(name, type, price, weight, stockCheckBox.isSelected()));
                } catch (NotFoundServiceException | ServiceException ex) {
                    JOptionPane.showMessageDialog(
                            addDialog, "Error adding component.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }

                addDialog.dispose();

            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDialog.dispose();
            }
        });

        addDialog.setVisible(true);

    }

    private static void showUpdateComponentDialog(DefaultTableModel defaultTableModel, int row) {
        Long id = (Long) defaultTableModel.getValueAt(row, 0);
        Dialog updateDialog = new JDialog();

        try {
            Optional<Component> component = componentService.findById(id);

            if (component.isPresent()) {
                setupUpdateDialog(updateDialog, component.get());
                updateDialog.setVisible(true);
            }
        } catch (NotFoundServiceException | ServiceException e) {
            JOptionPane.showMessageDialog(updateDialog, "Component not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void setupUpdateDialog(Dialog updateDialog, Component component) {
        updateDialog.setTitle("Update The Component");
        updateDialog.setSize(400, 300);
        updateDialog.setLayout(new GridLayout(6, 2));

        JCheckBox stockCheckBox = new JCheckBox();
        stockCheckBox.setSelected(component.getInStock());

        JLabel nameLabel = new JLabel("Name:");
        updateDialog.add(nameLabel);
        JTextField nameField = new JTextField(component.getName());
        updateDialog.add(nameField);

        JLabel typeLabel = new JLabel("Type:");
        updateDialog.add(typeLabel);
        JTextField typeField = new JTextField(component.getType());
        updateDialog.add(typeField);

        JLabel priceLabel = new JLabel("Price:");
        updateDialog.add(priceLabel);
        JTextField priceField = new JTextField(String.valueOf(component.getPrice()));
        updateDialog.add(priceField);

        JLabel weightLabel = new JLabel("Weight (kg):");
        updateDialog.add(weightLabel);

        JTextField weightField = new JTextField(String.valueOf(component.getWeight()));
        updateDialog.add(weightField);

        updateDialog.add(new JLabel("In Stock:"));
        updateDialog.add(stockCheckBox);

        JButton updateButton = new JButton("Update");
        JButton cancelButton = new JButton("Cancel");

        updateDialog.add(cancelButton);
        updateDialog.add(updateButton);

        updateButton.addActionListener(e -> handleUpdateButtonClick(updateDialog, nameField,
                typeField, priceField, weightField, stockCheckBox, component.getId()));
        cancelButton.addActionListener(e -> updateDialog.dispose());
    }

    private static void handleUpdateButtonClick(Dialog updateDialog, JTextField nameField,
                                                JTextField typeField, JTextField priceField,
                                                JTextField weightField, JCheckBox stockCheckBox, Long id) {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            showErrorDialog(updateDialog, "Name cannot be empty");
            return;
        }

        String type = typeField.getText().trim();
        if (type.isEmpty()) {
            showErrorDialog(updateDialog, "Type cannot be empty");
            return;
        }

        double price = parsePositiveDouble(updateDialog, priceField.getText().trim(), "Price");
        if (price < 0) {
            return;
        }

        double weight = parsePositiveDouble(updateDialog, weightField.getText().trim(), "Weight");
        if (weight < 0) {
            return;
        }

        boolean inStock = stockCheckBox.isSelected();
        Component updateComponent = new Component(name, type, price, weight, inStock);
        updateComponent.setId(id);

        try {
            componentService.update(updateComponent);
        } catch (NotFoundServiceException | ServiceException ex) {
            showErrorDialog(updateDialog, "Component not found.");
        }

        updateDialog.dispose();
    }

    private static double parsePositiveDouble(Dialog dialog, String text, String fieldName) {
        try {
            double value = Double.parseDouble(text);
            if (value < 0) {
                showErrorDialog(dialog, fieldName + " must be a positive number.");
                return -1;
            }
            return value;
        } catch (NumberFormatException ex) {
            showErrorDialog(dialog, fieldName + " must be a valid number.");
            return -1;
        }
    }

    private static void showErrorDialog(Dialog dialog, String message) {
        JOptionPane.showMessageDialog(dialog, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }


    private static void showDeleteComponentDialog() {
        Dialog deleteDialog = new JDialog();
        deleteDialog.setTitle("Delete The Component");
        deleteDialog.setSize(400, 300);
        deleteDialog.setLayout(new GridLayout(2, 2));

        JLabel idLabel = new JLabel("ID:");
        JTextField idField = new JTextField();


        JButton deleteButton = new JButton("Delete");
        JButton cancelButton = new JButton("Cancel");

        deleteDialog.add(idLabel);
        deleteDialog.add(idField);
        deleteDialog.add(cancelButton);
        deleteDialog.add(deleteButton);

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idTxt = idField.getText().trim();
                if (idTxt.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            deleteDialog, "ID cannot be empty.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Long id;
                try {
                    id = Long.parseLong(idTxt);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            deleteDialog, "ID must be a valid number.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (id < 0) {
                    JOptionPane.showMessageDialog(
                            deleteDialog, "ID must be a positive number.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    componentService.delete(id);
                    deleteDialog.dispose();
                } catch (NotFoundServiceException | ServiceException ex) {
                    JOptionPane.showMessageDialog(
                            deleteDialog, "Component not found.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteDialog.dispose();
            }
        });

        deleteDialog.setVisible(true);
    }
}
