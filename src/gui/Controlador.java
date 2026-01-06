package gui;

import util.Util;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;
import java.util.Vector;


public class Controlador implements ActionListener, ItemListener, ListSelectionListener, WindowListener {

    private Modelo modelo;
    private Vista vista;
    boolean refrescar;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        modelo.conectar();
        setOptions();
        addActionListeners(this);
        addItemListeners(this);
        addWindowListeners(this);
        refrescarTodo();
        iniciar();
    }

    private void refrescarTodo() {
        refrescarAccesore();
        refrescarFabricante();
        refrescarProveedor();
        refrescar = false;
    }

    private void addActionListeners(ActionListener listener) {
        vista.AccesoreAniadirButton.addActionListener(listener);
        vista.AccesoreAniadirButton.setActionCommand("aniadirAccesore");
        vista.FabricanteAniadirButton.addActionListener(listener);
        vista.FabricanteAniadirButton.setActionCommand("aniadirFabricante");
        vista.ProveedorAniadirButton.addActionListener(listener);
        vista.ProveedorAniadirButton.setActionCommand("aniadirProveedor");
        vista.AccesoreEliminarButton.addActionListener(listener);
        vista.AccesoreEliminarButton.setActionCommand("eliminarAccesore");
        vista.FabricanteEliminarButton.addActionListener(listener);
        vista.FabricanteEliminarButton.setActionCommand("eliminarFabricante");
        vista.ProveedorEliminarButton.addActionListener(listener);
        vista.ProveedorEliminarButton.setActionCommand("eliminarProveedor");
        vista.AccesoreModificarButton.addActionListener(listener);
        vista.AccesoreModificarButton.setActionCommand("modificarAccesore");
        vista.FabricanteModificarButton.addActionListener(listener);
        vista.FabricanteModificarButton.setActionCommand("modificarFabricante");
        vista.ProveedorModificarButton.addActionListener(listener);
        vista.ProveedorModificarButton.setActionCommand("modificarProveedor");
        vista.optionDialog.GuardarButton.addActionListener(listener);
        vista.optionDialog.GuardarButton.setActionCommand("guardar");
        vista.itemOpciones.addActionListener(listener);
        vista.itemSalir.addActionListener(listener);
        vista.itemDesconectar.addActionListener(listener);
        vista.btnValidate.addActionListener(listener);
    }

    private void addWindowListeners(WindowListener listener) {
        vista.addWindowListener(listener);
    }

    void iniciar() {
        vista.ProveedorTtable.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel = vista.ProveedorTtable.getSelectionModel();
        cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cellSelectionModel.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()
                        && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
                    if (e.getSource().equals(vista.ProveedorTtable.getSelectionModel())) {
                        int row = vista.ProveedorTtable.getSelectedRow();
                        vista.NombreProveedorTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 1)));
                        vista.EmailTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 2)));
                        vista.TelefonoTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 3)));
                        vista.comboTipoProveedor.setSelectedItem(String.valueOf(vista.ProveedorTtable.getValueAt(row, 4)));
                        vista.WebTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 5)));
                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.ProveedorTtable.getSelectionModel())) {
                            borrarCamposProveedor();
                        } else if (e.getSource().equals(vista.FabricanteTable.getSelectionModel())) {
                            borrarCamposFabricante();
                        } else if (e.getSource().equals(vista.AccesoreTable.getSelectionModel())) {
                            borrarCamposAccesore();
                        }
                    }
                }
            }
        });

        vista.FabricanteTable.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel2 = vista.FabricanteTable.getSelectionModel();
        cellSelectionModel2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cellSelectionModel2.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()
                        && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
                    if (e.getSource().equals(vista.FabricanteTable.getSelectionModel())) {
                        int row = vista.FabricanteTable.getSelectedRow();
                        vista.NombreFabricanteTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 1)));
                        vista.DireccionTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 2)));
                        vista.CifTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 3)));
                        vista.PaisTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 4)));
                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.ProveedorTtable.getSelectionModel())) {
                            borrarCamposProveedor();
                        } else if (e.getSource().equals(vista.FabricanteTable.getSelectionModel())) {
                            borrarCamposFabricante();
                        } else if (e.getSource().equals(vista.AccesoreTable.getSelectionModel())) {
                            borrarCamposAccesore();
                        }
                    }
                }
            }
        });

        vista.AccesoreTable.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel3 = vista.AccesoreTable.getSelectionModel();
        cellSelectionModel3.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cellSelectionModel3.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()
                        && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
                    if (e.getSource().equals(vista.AccesoreTable.getSelectionModel())) {
                        int row = vista.AccesoreTable.getSelectedRow();
                        vista.NombreAccesoreTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 1)));
                        vista.IsbnTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 2)));
                        vista.comboProveedor.setSelectedItem(String.valueOf(vista.AccesoreTable.getValueAt(row, 3)));
                        vista.CantidadTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 4)));
                        vista.comboFabricante.setSelectedItem(String.valueOf(vista.AccesoreTable.getValueAt(row, 5)));
                        vista.comboGenero.setSelectedItem(String.valueOf(vista.AccesoreTable.getValueAt(row, 6)));
                        vista.PrecioTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 7)));
                        vista.FechaDatePicker.setDate((Date.valueOf(String.valueOf(vista.AccesoreTable.getValueAt(row, 8)))).toLocalDate());


                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.ProveedorTtable.getSelectionModel())) {
                            borrarCamposProveedor();
                        } else if (e.getSource().equals(vista.FabricanteTable.getSelectionModel())) {
                            borrarCamposFabricante();
                        } else if (e.getSource().equals(vista.AccesoreTable.getSelectionModel())) {
                            borrarCamposAccesore();
                        }
                    }
                }
            }
        });
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting() && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
            if (e.getSource().equals(vista.ProveedorTtable.getSelectionModel())) {
                int row = vista.ProveedorTtable.getSelectedRow();
                vista.NombreProveedorTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 1)));
                vista.EmailTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 2)));
                vista.TelefonoTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 3)));
                vista.comboTipoProveedor.setSelectedItem(String.valueOf(vista.ProveedorTtable.getValueAt(row, 4)));
                vista.WebTxt.setText(String.valueOf(vista.ProveedorTtable.getValueAt(row, 5)));
            } else if (e.getSource().equals(vista.FabricanteTable.getSelectionModel())) {
                int row = vista.FabricanteTable.getSelectedRow();
                vista.NombreFabricanteTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 1)));
                vista.DireccionTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 2)));
                vista.CifTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 3)));
                vista.PaisTxt.setText(String.valueOf(vista.FabricanteTable.getValueAt(row, 4)));
            } else if (e.getSource().equals(vista.AccesoreTable.getSelectionModel())) {
                int row = vista.AccesoreTable.getSelectedRow();
                vista.NombreAccesoreTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 1)));
                vista.IsbnTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 2)));
                vista.comboProveedor.setSelectedItem(String.valueOf(vista.AccesoreTable.getValueAt(row, 3)));
                vista.CantidadTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 4)));
                vista.comboFabricante.setSelectedItem(String.valueOf(vista.AccesoreTable.getValueAt(row, 5)));
                vista.comboGenero.setSelectedItem(String.valueOf(vista.AccesoreTable.getValueAt(row, 6)));
                vista.PrecioTxt.setText(String.valueOf(vista.AccesoreTable.getValueAt(row, 7)));
                vista.FechaDatePicker.setDate((Date.valueOf(String.valueOf(vista.AccesoreTable.getValueAt(row, 8)))).toLocalDate());

            } else if (e.getValueIsAdjusting()
                    && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                if (e.getSource().equals(vista.ProveedorTtable.getSelectionModel())) {
                    borrarCamposProveedor();
                } else if (e.getSource().equals(vista.FabricanteTable.getSelectionModel())) {
                    borrarCamposFabricante();
                } else if (e.getSource().equals(vista.AccesoreTable.getSelectionModel())) {
                    borrarCamposAccesore();
                }
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command) {
            case "Opciones":
                vista.adminPasswordDialog.setVisible(true);
                break;
            case "Desconectar":
                modelo.desconectar();
                break;
            case "Salir":
                System.exit(0);
                break;
            case "abrirOpciones":
                if (String.valueOf(vista.adminPassword.getPassword()).equals(modelo.getAdminPassword())) {
                    vista.adminPassword.setText("");
                    vista.adminPasswordDialog.dispose();
                    vista.optionDialog.setVisible(true);
                } else {
                    Util.showErrorAlert("La contraseña introducida no es correcta.");
                }
                break;
            case "guardar":
                modelo.setPropValues(vista.optionDialog.IpTxt.getText(), vista.optionDialog.UsuarioTxt.getText(),
                        String.valueOf(vista.optionDialog.PfPass.getPassword()), String.valueOf(vista.optionDialog.PfAdmin.getPassword()));
                vista.optionDialog.dispose();
                vista.dispose();
                new Controlador(new Modelo(), new Vista());
                break;
            case "aniadirAccesore": {
                try {
                    if (comprobarAccesoreVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.AccesoreTable.clearSelection();
                    } else if (modelo.AccesoreIsbnYaExiste(vista.IsbnTxt.getText())) {
                        Util.showErrorAlert("Ese ISBN ya existe.\nIntroduce un Accesore diferente");
                        vista.AccesoreTable.clearSelection();
                    } else {
                        modelo.insertarAccesore(
                                vista.NombreAccesoreTxt.getText(),
                                vista.IsbnTxt.getText(),
                                String.valueOf(vista.comboProveedor.getSelectedItem()),
                                Integer.parseInt(vista.CantidadTxt.getText()),
                                String.valueOf(vista.comboFabricante.getSelectedItem()),
                                String.valueOf(vista.comboGenero.getSelectedItem()),
                                Float.parseFloat(vista.PrecioTxt.getText()),
                                vista.FechaDatePicker.getDate());
                    }
                } catch (NumberFormatException nfe) {
                    Util.showErrorAlert("Introduce números en los campos que lo requieren");
                    vista.AccesoreTable.clearSelection();
                }
                borrarCamposAccesore();
                refrescarAccesore();
            }
            break;
            case "modificarAccesore": {
                try {
                    if (comprobarAccesoreVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.AccesoreTable.clearSelection();
                    } else {
                        modelo.modificarAccesore(
                                vista.NombreAccesoreTxt.getText(),
                                vista.IsbnTxt.getText(),
                                String.valueOf(vista.comboProveedor.getSelectedItem()),
                                Integer.parseInt(vista.CantidadTxt.getText()),
                                String.valueOf(vista.comboFabricante.getSelectedItem()),
                                String.valueOf(vista.comboGenero.getSelectedItem()),
                                Float.parseFloat(vista.PrecioTxt.getText()),
                                vista.FechaDatePicker.getDate(),
                                (Integer) vista.AccesoreTable.getValueAt(vista.AccesoreTable.getSelectedRow(), 0));
                    }
                } catch (NumberFormatException nfe) {
                    Util.showErrorAlert("Introduce números en los campos que lo requieren");
                    vista.AccesoreTable.clearSelection();
                }
                borrarCamposAccesore();
                refrescarAccesore();
            }
            break;
            case "eliminarAccesore":
                modelo.eliminarAccesore((Integer) vista.AccesoreTable.getValueAt(vista.AccesoreTable.getSelectedRow(), 0));
                borrarCamposAccesore();
                refrescarAccesore();
                break;
            case "aniadirFabricante": {
                try {
                    if (comprobarFabricanteVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.FabricanteTable.clearSelection();
                    } else if (modelo.FabricanteNombreYaExiste(vista.NombreFabricanteTxt.getText(),
                            vista.CifTxt.getText())) {
                        Util.showErrorAlert("Ese nombre ya existe.\nIntroduce un fabricante diferente");
                        vista.FabricanteTable.clearSelection();
                    } else {
                        modelo.insertarFabricante(vista.NombreFabricanteTxt.getText(),
                                vista.DireccionTxt.getText(),
                                vista.CifTxt.getText(),
                                vista.PaisTxt.getText());
                        refrescarFabricante();
                    }
                } catch (NumberFormatException nfe) {
                    Util.showErrorAlert("Introduce números en los campos que lo requieren");
                    vista.FabricanteTable.clearSelection();
                }
                borrarCamposFabricante();
            }
            break;
            case "modificarFabricante": {
                try {
                    if (comprobarFabricanteVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.FabricanteTable.clearSelection();
                    } else {
                        modelo.modificarFabricante(vista.NombreFabricanteTxt.getText(), vista.DireccionTxt.getText(),
                                vista.CifTxt.getText(), vista.PaisTxt.getText(),
                                (Integer) vista.FabricanteTable.getValueAt(vista.FabricanteTable.getSelectedRow(), 0));
                        refrescarFabricante();
                    }
                } catch (NumberFormatException nfe) {
                    Util.showErrorAlert("Introduce números en los campos que lo requieren");
                    vista.FabricanteTable.clearSelection();
                }
                borrarCamposFabricante();
            }
            break;
            case "eliminarFabricante":
                modelo.eliminarFabricante((Integer) vista.FabricanteTable.getValueAt(vista.FabricanteTable.getSelectedRow(), 0));
                borrarCamposFabricante();
                refrescarFabricante();
                break;
            case "aniadirProveedor": {
                try {
                    if (comprobarProveedorVacia()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.ProveedorTtable.clearSelection();
                    } else if (modelo.ProveedorNombreYaExiste(vista.NombreProveedorTxt.getText())) {
                        Util.showErrorAlert("Ese nombre ya existe.\nIntroduce una editorial diferente.");
                        vista.ProveedorTtable.clearSelection();
                    } else {
                        modelo.insertarProveedor(vista.NombreProveedorTxt.getText(), vista.EmailTxt.getText(),
                                vista.TelefonoTxt.getText(),
                                (String) vista.comboTipoProveedor.getSelectedItem(),
                                vista.WebTxt.getText());
                        refrescarProveedor();
                    }
                } catch (NumberFormatException nfe) {
                    Util.showErrorAlert("Introduce números en los campos que lo requieren");
                    vista.ProveedorTtable.clearSelection();
                }
                borrarCamposProveedor();
            }
            break;
            case "modificarProveedor": {
                try {
                    if (comprobarProveedorVacia()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.ProveedorTtable.clearSelection();
                    } else {
                        modelo.modificarProveedor(vista.NombreProveedorTxt.getText(), vista.EmailTxt.getText(), vista.TelefonoTxt.getText(),
                                String.valueOf(vista.comboTipoProveedor.getSelectedItem()), vista.WebTxt.getText(),
                                (Integer) vista.ProveedorTtable.getValueAt(vista.ProveedorTtable.getSelectedRow(), 0));
                        refrescarProveedor();
                    }
                } catch (NumberFormatException nfe) {
                    Util.showErrorAlert("Introduce números en los campos que lo requieren");
                    vista.ProveedorTtable.clearSelection();
                }
                borrarCamposProveedor();
            }
            break;
            case "eliminarProveedor":
                modelo.eliminarProveedor((Integer) vista.ProveedorTtable.getValueAt(vista.ProveedorTtable.getSelectedRow(), 0));
                borrarCamposProveedor();
                refrescarProveedor();
                break;
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }

    private void refrescarProveedor() {
        try {
            vista.ProveedorTtable.setModel(construirTableModelProveedor(modelo.consultarProveedor()));
            vista.comboTipoProveedor.removeAllItems();
            for (int i = 0; i < vista.dtmProveedores.getRowCount(); i++) {
                vista.comboTipoProveedor.addItem(vista.dtmProveedores.getValueAt(i, 0) + " - " +
                        vista.dtmProveedores.getValueAt(i, 1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private DefaultTableModel construirTableModelProveedor(ResultSet rs)
            throws SQLException {

        ResultSetMetaData metaData = rs.getMetaData();

        // names of columns
        Vector<String> columnNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metaData.getColumnName(column));
        }

        // data of the table
        Vector<Vector<Object>> data = new Vector<>();
        setDataVector(rs, columnCount, data);

        vista.dtmProveedores.setDataVector(data, columnNames);

        return vista.dtmProveedores;

    }

    private void refrescarFabricante() {
        try {
            vista.FabricanteTable.setModel(construirTableModeloFabricante(modelo.consultarFabricante()));
            vista.comboFabricante.removeAllItems();
            for (int i = 0; i < vista.dtmFabricantes.getRowCount(); i++) {
                vista.comboFabricante.addItem(vista.dtmFabricantes.getValueAt(i, 0) + " - " +
                        vista.dtmFabricantes.getValueAt(i, 2) + ", " + vista.dtmFabricantes.getValueAt(i, 1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private DefaultTableModel construirTableModeloFabricante(ResultSet rs)
            throws SQLException {

        ResultSetMetaData metaData = rs.getMetaData();

        // names of columns
        Vector<String> columnNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metaData.getColumnName(column));
        }

        // data of the table
        Vector<Vector<Object>> data = new Vector<>();
        setDataVector(rs, columnCount, data);

        vista.dtmFabricantes.setDataVector(data, columnNames);

        return vista.dtmFabricantes;

    }

    private void refrescarAccesore() {
        try {
            vista.AccesoreTable.setModel(construirTableModelAccesore(modelo.consultarAccesore()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private DefaultTableModel construirTableModelAccesore(ResultSet rs)
            throws SQLException {

        ResultSetMetaData metaData = rs.getMetaData();

        // names of columns
        Vector<String> columnNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metaData.getColumnName(column));
        }

        // data of the table
        Vector<Vector<Object>> data = new Vector<>();
        setDataVector(rs, columnCount, data);

        vista.dtmAccesores.setDataVector(data, columnNames);

        return vista.dtmAccesores;

    }

    private void setDataVector(ResultSet rs, int columnCount, Vector<Vector<Object>> data) throws SQLException {
        while (rs.next()) {
            Vector<Object> vector = new Vector<>();
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                vector.add(rs.getObject(columnIndex));
            }
            data.add(vector);
        }
    }

    private void setOptions() {
        vista.optionDialog.IpTxt.setText(modelo.getIp());
        vista.optionDialog.UsuarioTxt.setText(modelo.getUser());
        vista.optionDialog.PfPass.setText(modelo.getPassword());
        vista.optionDialog.PfAdmin.setText(modelo.getAdminPassword());
    }

    private void borrarCamposAccesore() {
        vista.comboProveedor.setSelectedIndex(-1);
        vista.comboFabricante.setSelectedIndex(-1);
        vista.NombreAccesoreTxt.setText("");
        vista.IsbnTxt.setText("");
        vista.CantidadTxt.setText("");
        vista.comboGenero.setSelectedIndex(-1);
        vista.PrecioTxt.setText("");
        vista.FechaDatePicker.setText("");
    }

    private void borrarCamposFabricante() {
        vista.NombreFabricanteTxt.setText("");
        vista.DireccionTxt.setText("");
        vista.CifTxt.setText("");
        vista.PaisTxt.setText("");
    }

    private void borrarCamposProveedor() {
        vista.NombreProveedorTxt.setText("");
        vista.EmailTxt.setText("");
        vista.TelefonoTxt.setText("");
        vista.comboTipoProveedor.setSelectedIndex(-1);
        vista.WebTxt.setText("");
    }

    private boolean comprobarAccesoreVacio() {
        return vista.NombreAccesoreTxt.getText().isEmpty() ||
                vista.PrecioTxt.getText().isEmpty() ||
                vista.IsbnTxt.getText().isEmpty() ||
                vista.CantidadTxt.getText().isEmpty()||
                vista.comboGenero.getSelectedIndex() == -1 ||
                vista.comboFabricante.getSelectedIndex() == -1 ||
                vista.comboProveedor.getSelectedIndex() == -1 ||
                vista.FechaDatePicker.getText().isEmpty();
    }

    private boolean comprobarFabricanteVacio() {
        return vista.DireccionTxt.getText().isEmpty() ||
                vista.NombreFabricanteTxt.getText().isEmpty() ||
                vista.PaisTxt.getText().isEmpty() ||
                vista.CifTxt.getText().isEmpty();
    }

    private boolean comprobarProveedorVacia() {
        return vista.NombreProveedorTxt.getText().isEmpty() ||
                vista.EmailTxt.getText().isEmpty() ||
                vista.TelefonoTxt.getText().isEmpty() ||
                vista.comboTipoProveedor.getSelectedIndex() == -1 ||
                vista.WebTxt.getText().isEmpty();
    }

    /*LISTENERS IPLEMENTOS NO UTILIZADOS*/

    private void addItemListeners(Controlador controlador) {
    }

    @Override
    public void windowOpened(WindowEvent e) {
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }

    @Override
    public void itemStateChanged(ItemEvent e) {

    }
}