package adminsfa;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;

/**
 *
 * @author CesarR
 */
public class INVENTARIO extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(INVENTARIO.class.getName());

    String url = "jdbc:mysql://localhost:3306/san_francisco";
    String user = "root";
    String pass = "";

    public Connection getConection() {
        Connection con = null;
        try {
            con = (Connection) DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return con;
    }
    DefaultTableModel modelo1, modelo2, modelo3;
    String bdatos1[][] = {}, bdatos2[][] = {}, bdatos3[][] = {};
    String rolUsuario;

    public INVENTARIO(String rol) {
        initComponents();
        combobox();
        generarSiguienteID();
        cbid.addActionListener(e -> cargarDatosProducto());
        setLocationRelativeTo(null);
        this.setSize(920, 600);
        this.setTitle("INVENTARIO");
        this.rolUsuario = rol;
        //TABLA INGRESOS       
        String bcabecera1[] = {"Nro_Ingreso", "Id_Producto", "Producto", "Cantidad",
            "Categoria", "Fecha_Ingreso"};
        modelo1 = new DefaultTableModel(bdatos1, bcabecera1);
        jt1.setModel(modelo1);
        actualizaringreso();

        //tabla egresos
        String bcabecera2[] = {"Nro_Salida", "Id_Producto", "Producto", "Cantidad",
            "Categoria", "Area", "Fecha_Salida"};
        modelo2 = new DefaultTableModel(bdatos2, bcabecera2);
        jt2.setModel(modelo2);
        actualizaregreso();

        //tabla stock
        String bcabecera3[] = {"Id_Producto", "Producto", "Stock"};
        modelo3 = new DefaultTableModel(bdatos3, bcabecera3);
        jt3.setModel(modelo3);
        actualizarstock();

        btnAgregar.setEnabled(false);

        KeyAdapter k = new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                validar();
            }
        };
        txtid.addKeyListener(k);
        txtpro.addKeyListener(k);
        txtcat.addKeyListener(k);
        txtcant.addKeyListener(k);
    }

    private void validar() {
        try {
            btnAgregar.setEnabled(
                    !txtid.getText().trim().isEmpty()
                    && !txtpro.getText().trim().isEmpty()
                    && !txtcat.getText().trim().isEmpty()
                    && Integer.parseInt(txtcant.getText().trim()) > 0
            );
        } catch (Exception e) {
            btnAgregar.setEnabled(false);
        }
    }

    public void generarSiguienteID() {
        try (Connection con = getConection()) {
            String sql = "SELECT MAX(CAST(id_producto AS UNSIGNED)) AS max_id FROM ingreso_inventario";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int siguiente = rs.getInt("max_id") + 1;
                String idFormateado = String.format("%03d", siguiente);
                txtid.setText(idFormateado);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al generar ID");
        }
    }

    public void combobox() {
        cbid.removeAllItems();
        try (Connection con = getConection()) {
            String sql = "SELECT DISTINCT id_producto FROM ingreso_inventario ORDER BY id_producto";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                cbid.addItem(rs.getString("id_producto"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void LimpiarInreso() {
        this.txtid.setText(null);
        this.txtcant.setText(null);
        txtpro.setText(null);
        txtcat.setText(null);
    }

    public void LimpiarEgreso() {
        txtpro1.setText(null);
        txtcant1.setText(null);
        txtcat1.setText(null);
    }

    public void cargarDatosProducto() {
        String selectedId = (String) cbid.getSelectedItem();
        if (selectedId == null) {
            return;
        }

        try (Connection con = getConection()) {

            String sql = "SELECT p.nombre, p.categoria, i.cantidad FROM producto p LEFT JOIN ingreso_inventario i ON p.id_producto = i.id_producto "
                    + "WHERE p.id_producto = ? ORDER BY i.nro_ingreso DESC LIMIT 1";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, selectedId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                txtpro1.setText(rs.getString("nombre"));
                txtcat1.setText(rs.getString("categoria"));
                txtcant1.setText(String.valueOf(rs.getInt("cantidad")));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al cargar datos del producto");
        }
    }

    public void actualizaringreso() {
        Connection con = getConection();
        try {
            String query1 = "SELECT i.nro_ingreso, i.id_producto, p.nombre, i.cantidad, p.categoria, i.fecha_ingreso FROM "
                    + "ingreso_inventario i JOIN producto p ON i.id_producto = p.id_producto";
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery(query1);
            modelo1.setRowCount(0);
            while (rs.next()) {
                int nro = rs.getInt("nro_ingreso");
                String id = rs.getString("id_producto");
                String pro = rs.getString("nombre");
                int can = rs.getInt("cantidad");
                String cat = rs.getString("categoria");
                String fi = rs.getString("fecha_ingreso");
                Object bdatos1[] = {nro, id, pro, can, cat, fi};
                modelo1.addRow(bdatos1);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void actualizaregreso() {
        Connection con = getConection();
        try {
            Statement s = con.createStatement();
            String query2 = "SELECT s.nro_salida, s.id_producto, p.nombre, s.cantidad, p.categoria, s.area, s.fecha_salida FROM "
                    + "salida_inventario s JOIN producto p ON s.id_producto = p.id_producto";
            ResultSet rs = s.executeQuery(query2);
            modelo2.setRowCount(0);
            while (rs.next()) {
                int nros = rs.getInt("nro_salida");
                String ids = rs.getString("id_producto");
                String pros = rs.getString("nombre");
                int cans = rs.getInt("cantidad");
                String cats = rs.getString("categoria");
                String areas = rs.getString("area");
                String fs = rs.getString("fecha_salida");
                Object bdatos2[] = {nros, ids, pros, cans, cats, areas, fs};
                modelo2.addRow(bdatos2);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void actualizarstock() {
        Connection con = getConection();
        try {
            Statement s = con.createStatement();
            String query3 = "SELECT s.id_producto, p.nombre, s.stock FROM "
                    + "stock s JOIN producto p ON s.id_producto = p.id_producto";
            ResultSet rs = s.executeQuery(query3);
            modelo3.setRowCount(0);
            while (rs.next()) {
                String sid = rs.getString("id_producto");
                String spr = rs.getString("nombre");
                int sto = rs.getInt("stock");
                Object bdatos3[] = {sid, spr, sto};
                modelo3.addRow(bdatos3);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void IngresarProducto() {
        Connection con = getConection();
        String idp = txtid.getText();
        String pro = txtpro.getText();
        String cat = txtcat.getText();
        int can = Integer.parseInt(txtcant.getText());
        try {
            con.setAutoCommit(false);
            String sqlVerificar = "SELECT id_producto FROM producto WHERE id_producto = ?";
            PreparedStatement psVerificar = con.prepareStatement(sqlVerificar);
            psVerificar.setString(1, idp);
            ResultSet rs = psVerificar.executeQuery();
            if (!rs.next()) {
                String sqlProducto = "INSERT INTO producto (id_producto, nombre, categoria) VALUES (?, ?, ?)";
                PreparedStatement psProducto = con.prepareStatement(sqlProducto);
                psProducto.setString(1, idp);
                psProducto.setString(2, pro);
                psProducto.setString(3, cat);
                psProducto.executeUpdate();
            }
            String sqlIngreso = "INSERT INTO ingreso_inventario (id_producto, cantidad) VALUES (?, ?)";
            PreparedStatement psIngreso = con.prepareStatement(sqlIngreso);
            psIngreso.setString(1, idp);
            psIngreso.setInt(2, can);
            psIngreso.executeUpdate();
            String sqlStock = "INSERT INTO stock (id_producto, stock) VALUES (?, ?) "
                    + "ON DUPLICATE KEY UPDATE stock = stock + VALUES(stock)";
            PreparedStatement psStock = con.prepareStatement(sqlStock);
            psStock.setString(1, idp);
            psStock.setInt(2, can);
            psStock.executeUpdate();
            con.commit();
            LimpiarInreso();
            combobox();
            actualizaringreso();
            actualizarstock();
            JOptionPane.showMessageDialog(null, "Guardado exitosamente");
        } catch (Exception ex) {
            try {
                con.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public void EgresarProductos() {
        Connection con = getConection();
        String idp1 = cbid.getSelectedItem().toString();
        int cant1 = Integer.parseInt(txtcant1.getText());
        String ar = cbarea.getSelectedItem().toString();
        try {
            con.setAutoCommit(false);
            String verificar = "SELECT stock FROM stock WHERE id_producto = ?";
            PreparedStatement psVerificar = con.prepareStatement(verificar);
            psVerificar.setString(1, idp1);
            ResultSet rs = psVerificar.executeQuery();
            if (!rs.next()) {
                throw new SQLException("Producto no existe en stock");
            }
            int stockActual = rs.getInt("stock");
            if (stockActual < cant1) {
                throw new SQLException("Stock insuficiente");
            }
            String insert = "INSERT INTO salida_inventario (id_producto, cantidad, area) VALUES (?, ?, ?)";
            PreparedStatement psInsert = con.prepareStatement(insert);
            psInsert.setString(1, idp1);
            psInsert.setInt(2, cant1);
            psInsert.setString(3, ar);
            psInsert.executeUpdate();
            String update = "UPDATE stock SET stock = stock - ? WHERE id_producto = ?";
            PreparedStatement psUpdate = con.prepareStatement(update);
            psUpdate.setInt(1, cant1);
            psUpdate.setString(2, idp1);
            psUpdate.executeUpdate();
            con.commit();
            JOptionPane.showMessageDialog(null, "Egreso realizado correctamente");
            LimpiarEgreso();
            actualizaregreso();
            actualizarstock();
        } catch (Exception ex) {
            try {
                con.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public void EliminarIngreso() {

        Connection con = getConection();
        int res = JOptionPane.showConfirmDialog(null,
                "¿Seguro que desea eliminar?",
                "Alerta",
                JOptionPane.YES_NO_OPTION);
        if (res == JOptionPane.YES_OPTION) {
            int fila = jt1.getSelectedRow();
            if (fila >= 0) {
                DefaultTableModel tm = (DefaultTableModel) jt1.getModel();
                int nroIngreso = Integer.parseInt(
                        tm.getValueAt(fila, 0).toString());
                String idProducto
                        = tm.getValueAt(fila, 1).toString();
                int cantidad
                        = Integer.parseInt(tm.getValueAt(fila, 3).toString());
                try {

                    con.setAutoCommit(false);
                    String verificar = "SELECT stock FROM stock WHERE id_producto = ?";
                    PreparedStatement psVerificar = con.prepareStatement(verificar);
                    psVerificar.setString(1, idProducto);
                    ResultSet rs = psVerificar.executeQuery();
                    if (!rs.next()) {
                        throw new SQLException("No existe stock del producto");
                    }
                    int stockActual = rs.getInt("stock");
                    if (stockActual < cantidad) {
                        throw new SQLException("No se puede eliminar, ya hubo salidas de este ingreso");
                    }
                    String restar
                            = "UPDATE stock SET stock = stock - ? WHERE id_producto = ?";
                    PreparedStatement ps1 = con.prepareStatement(restar);
                    ps1.setInt(1, cantidad);
                    ps1.setString(2, idProducto);
                    ps1.executeUpdate();
                    String eliminar
                            = "DELETE FROM ingreso_inventario WHERE nro_ingreso = ?";
                    PreparedStatement ps2 = con.prepareStatement(eliminar);
                    ps2.setInt(1, nroIngreso);
                    ps2.executeUpdate();
                    String borrarSiCero
                            = "DELETE FROM stock WHERE id_producto = ? AND stock = 0";
                    PreparedStatement ps3 = con.prepareStatement(borrarSiCero);
                    ps3.setString(1, idProducto);
                    ps3.executeUpdate();
                    con.commit();
                    JOptionPane.showMessageDialog(null, "Eliminado correctamente");
                    actualizaringreso();
                    actualizarstock();
                } catch (SQLException ex) {
                    try {
                        con.rollback();
                    } catch (SQLException e) {
                    }
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        }
    }

    public void EliminarEgreso() {
        Connection con = getConection();
        int res = JOptionPane.showConfirmDialog(null,
                "¿Seguro que desea eliminar este egreso?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (res == JOptionPane.YES_OPTION) {
            int fila = jt2.getSelectedRow();
            if (fila >= 0) {
                DefaultTableModel tm = (DefaultTableModel) jt2.getModel();
                int nroSalida = Integer.parseInt(
                        tm.getValueAt(fila, 0).toString());
                String idProducto
                        = tm.getValueAt(fila, 1).toString();
                int cantidad
                        = Integer.parseInt(tm.getValueAt(fila, 3).toString());
                try {
                    con.setAutoCommit(false);
                    String devolver
                            = "UPDATE stock SET stock = stock + ? WHERE id_producto = ?";
                    PreparedStatement ps1 = con.prepareStatement(devolver);
                    ps1.setInt(1, cantidad);
                    ps1.setString(2, idProducto);
                    ps1.executeUpdate();
                    String eliminar
                            = "DELETE FROM salida_inventario WHERE nro_salida = ?";
                    PreparedStatement ps2 = con.prepareStatement(eliminar);
                    ps2.setInt(1, nroSalida);
                    ps2.executeUpdate();
                    con.commit();
                    JOptionPane.showMessageDialog(null, "Egreso eliminado correctamente");
                    actualizaregreso();
                    actualizarstock();
                } catch (SQLException ex) {
                    try {
                        con.rollback();
                    } catch (SQLException e) {
                    }

                    JOptionPane.showMessageDialog(null, "Error al eliminar");
                }
            }
        }
    }

    public void BuscarProducto() {
        String[] titulos = {"Id_Producto", "Producto", "Stock"};
        modelo3 = new DefaultTableModel(null, titulos);
        String sql = "SELECT s.id_producto, p.nombre, s.stock "
                + "FROM stock s "
                + "INNER JOIN producto p "
                + "ON s.id_producto = p.id_producto "
                + "WHERE s.id_producto LIKE ?";
        try (Connection con = getConection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, txtbus.getText().trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String[] fila = new String[3];
                fila[0] = rs.getString("id_producto");
                fila[1] = rs.getString("nombre"); 
                fila[2] = rs.getString("stock");
                modelo3.addRow(fila);
            }
            jt3.setModel(modelo3);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtcant = new javax.swing.JTextField();
        txtid = new javax.swing.JTextField();
        txtpro = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtcat = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jt1 = new javax.swing.JTable();
        btnAgregar = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtpro1 = new javax.swing.JTextField();
        btnAgregar1 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        txtcat1 = new javax.swing.JTextField();
        txtcant1 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jt2 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        cbid = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        txtcat2 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        cbarea = new javax.swing.JComboBox<>();
        jLabel16 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jt3 = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtbus = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel1.setText("SAN FRANCISCO DE ASÍS");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 20, -1, -1));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel3.setText("Id Producto");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel4.setText("Producto");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, -1, -1));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel5.setText("Cantidad");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        txtcant.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jPanel1.add(txtcant, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 170, 30));

        txtid.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtid.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtidFocusLost(evt);
            }
        });
        jPanel1.add(txtid, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, 170, 30));

        txtpro.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jPanel1.add(txtpro, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 70, 170, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel6.setText("Categoria");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 120, -1, -1));

        txtcat.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jPanel1.add(txtcat, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 120, 170, 30));

        jt1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nro_Ingreso", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jt1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 880, 310));

        btnAgregar.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnAgregar.setText("AGREGAR");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);
        jPanel1.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 100, -1, -1));

        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton3.setText("ELIMINAR");
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 100, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/atras.png"))); // NOI18N
        jLabel15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel15MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 10, -1, -1));

        jTabbedPane1.addTab("INGRESOS", jPanel1);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel7.setText("Id Producto");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel8.setText("Producto");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, -1, -1));

        txtpro1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtpro1.setEnabled(false);
        jPanel2.add(txtpro1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 70, 170, 30));

        btnAgregar1.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnAgregar1.setText("AGREGAR");
        btnAgregar1.addActionListener(this::btnAgregar1ActionPerformed);
        jPanel2.add(btnAgregar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 100, -1, -1));

        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton5.setText("ELIMINAR");
        jButton5.addActionListener(this::jButton5ActionPerformed);
        jPanel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 100, -1, -1));

        txtcat1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtcat1.setEnabled(false);
        jPanel2.add(txtcat1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 120, 170, 30));

        txtcant1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jPanel2.add(txtcant1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 170, 30));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel9.setText("Cantidad");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel10.setText("Categoria");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 120, -1, -1));

        jt2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nro_Ingreso", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jt2);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 880, 280));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel2.setText("SAN FRANCISCO DE ASÍS");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 20, -1, -1));

        cbid.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel2.add(cbid, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, 170, 30));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel11.setText("Categoria");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 120, -1, -1));

        txtcat2.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jPanel2.add(txtcat2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 120, 170, 30));

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel12.setText("Area");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 170, -1, -1));

        cbarea.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cbarea.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Piso 1", "Piso 2", "Piso 3" }));
        jPanel2.add(cbarea, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 170, 170, 30));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/atras.png"))); // NOI18N
        jLabel16.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel16MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 10, -1, -1));

        jTabbedPane1.addTab("EGRESOS", jPanel2);

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jt3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nro_Ingreso", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(jt3);

        jPanel3.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 880, 380));

        jLabel13.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel13.setText("SAN FRANCISCO DE ASÍS");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 20, -1, -1));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/atras.png"))); // NOI18N
        jLabel17.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel17MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 10, -1, -1));

        txtbus.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtbus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtbusKeyPressed(evt);
            }
        });
        jPanel3.add(txtbus, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 170, 30));

        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton1.setText("BUSCAR");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, 110, 30));

        jTabbedPane1.addTab("STOCK", jPanel3);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 910, 550));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        IngresarProducto();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnAgregar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregar1ActionPerformed
        EgresarProductos();
    }//GEN-LAST:event_btnAgregar1ActionPerformed

    private void txtidFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtidFocusLost
        Connection con = getConection();
        String idp = txtid.getText().trim();
        if (idp.isEmpty()) {
            return;
        }

        try {
            String sql = "SELECT p.nombre, p.categoria, s.stock FROM producto p "
                    + "LEFT JOIN stock s ON p.id_producto = s.id_producto WHERE p.id_producto = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, idp);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                txtpro.setText(rs.getString("nombre"));
                txtcat.setText(rs.getString("categoria"));
                int stock = rs.getInt("stock");
                txtcant.setText(String.valueOf(stock));
            } else {
                txtpro.setText("");
                txtcat.setText("");
                txtcant.setText("");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_txtidFocusLost

    private void jLabel15MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel15MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel15MouseClicked

    private void jLabel16MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel16MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel16MouseClicked

    private void jLabel17MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel17MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel17MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        EliminarIngreso();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        EliminarEgreso();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        BuscarProducto();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txtbusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtbusKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            BuscarProducto();
        }
    }//GEN-LAST:event_txtbusKeyPressed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnAgregar1;
    private javax.swing.JComboBox<String> cbarea;
    private javax.swing.JComboBox<String> cbid;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jt1;
    private javax.swing.JTable jt2;
    private javax.swing.JTable jt3;
    private javax.swing.JTextField txtbus;
    private javax.swing.JTextField txtcant;
    private javax.swing.JTextField txtcant1;
    private javax.swing.JTextField txtcat;
    private javax.swing.JTextField txtcat1;
    private javax.swing.JTextField txtcat2;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtpro;
    private javax.swing.JTextField txtpro1;
    // End of variables declaration//GEN-END:variables
}
