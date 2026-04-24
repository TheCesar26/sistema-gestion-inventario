package adminsfa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Reportes extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Reportes.class.getName());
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
    String bdatos1[][] = {};
    String bdatos2[][] = {};
    String bdatos3[][] = {};
    String rolUsuario;

    public Reportes(String rol) {
        initComponents();
        setLocationRelativeTo(null);
        this.setTitle("REPORTES");
        this.rolUsuario = rol;

        String bcabecera1[] = {"Id_Ingreso", "Nombres", "Apellidos", "DNI", "Fecha_Nacimiento", "Telefono", "Dirección", "Contacto_Nombre",
            "Contacto_Parentesco", "Contacto_Telefono", "Estado"};
        modelo1 = new DefaultTableModel(bdatos1, bcabecera1);
        jt1.setModel(modelo1);
        ActualizarInternos();
        String bcabecera2[] = {"Id_Produto", "Producto", "Stock", "Fecha_Ingreso", "Fecha_Salida"};
        modelo2 = new DefaultTableModel(bdatos2, bcabecera2);
        jt3.setModel(modelo2);
        ActualizarInventario();
        String bcabecera3[] = {"DNI", "Nombre", "Apellido", "Rango"};
        modelo3 = new DefaultTableModel(bdatos3, bcabecera3);
        jt2.setModel(modelo3);
        ActualizarUsuario();
    }

    public void ActualizarInternos() {
        Connection con = getConection();
        try {
            String query1
                    = "SELECT t.id_interno, t.nombres, t.apellidos, t.dni, "
                    + "t.fecha_nacimiento, t.telefono, t.direccion, "
                    + "t.contacto_nombre, t.contacto_parentesco, t.contacto_telefono, i.estado "
                    + "FROM interno t "
                    + "JOIN ingreso i ON i.id_interno = t.id_interno "
                    + "WHERE i.id_ingreso = ( "
                    + "   SELECT MAX(id_ingreso) "
                    + "   FROM ingreso "
                    + "   WHERE id_interno = t.id_interno "
                    + ")";
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery(query1);
            modelo1.setRowCount(0);
            while (rs.next()) {
                String id = rs.getString("id_interno");
                String nom = rs.getString("nombres");
                String ape = rs.getString("apellidos");
                String dni = rs.getString("dni");
                String fn = rs.getString("fecha_nacimiento");
                String tel = rs.getString("telefono");
                String di = rs.getString("direccion");
                String cn = rs.getString("contacto_nombre");
                String cp = rs.getString("contacto_parentesco");
                String ct = rs.getString("contacto_telefono");
                String est = rs.getString("estado");
                Object bdatos1[] = {id, nom, ape, dni, fn, tel, di, cn, cp, ct, est};
                modelo1.addRow(bdatos1);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ActualizarInventario() {
        Connection con = getConection();
        try {
            String query
                    = "SELECT p.id_producto, p.nombre, s.stock, "
                    + "(SELECT MAX(i.fecha_ingreso) FROM ingreso_inventario i WHERE i.id_producto = p.id_producto) AS ultima_ingreso, "
                    + "(SELECT MAX(sa.fecha_salida) FROM salida_inventario sa WHERE sa.id_producto = p.id_producto) AS ultima_salida "
                    + "FROM producto p "
                    + "LEFT JOIN stock s ON s.id_producto = p.id_producto";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            modelo2.setRowCount(0);
            while (rs.next()) {
                String id = rs.getString("id_producto");
                String nombre = rs.getString("nombre");
                String stock = rs.getString("stock");
                String ingreso = rs.getString("ultima_ingreso");
                String salida = rs.getString("ultima_salida");
                Object datos[] = {id, nombre, stock, ingreso, salida};
                modelo2.addRow(datos);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ActualizarUsuario() {
        Connection con = getConection();
        try {
            String query = "SELECT DNI, nombre, apellidos, rango FROM user";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            modelo3.setRowCount(0);
            while (rs.next()) {
                String dni = rs.getString("DNI");
                String nom = rs.getString("nombre");
                String ape = rs.getString("apellidos");
                String ran = rs.getString("rango");
                Object datos1[] = {dni, nom, ape, ran};
                modelo3.addRow(datos1);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        txtbus = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jt3 = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        txtbus1 = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        jt1 = new javax.swing.JTable();
        jLabel19 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        txtbus2 = new javax.swing.JTextField();
        jScrollPane5 = new javax.swing.JScrollPane();
        jt2 = new javax.swing.JTable();
        jLabel20 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton1.setText("BUSCAR");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, 110, 30));

        txtbus.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtbus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtbusKeyPressed(evt);
            }
        });
        jPanel1.add(txtbus, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 170, 30));

        jLabel13.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel13.setText("SAN FRANCISCO DE ASÍS");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, -1, -1));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/atras.png"))); // NOI18N
        jLabel17.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel17MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(1630, 10, -1, -1));

        jt3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id_Producto", "Producto", "Stock", "Fecha_Ingreso", "Fecha_Salida"
            }
        ));
        jScrollPane3.setViewportView(jt3);

        jPanel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 1700, 500));

        jTabbedPane1.addTab("INVENTARIO", jPanel1);

        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel23.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel23.setText("SAN FRANCISCO DE ASÍS");
        jPanel5.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, -1, -1));

        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton3.setText("BUSCAR");
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jPanel5.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, 110, 30));

        txtbus1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtbus1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtbus1KeyPressed(evt);
            }
        });
        jPanel5.add(txtbus1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 170, 30));

        jt1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane4.setViewportView(jt1);

        jPanel5.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 1710, 510));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/atras.png"))); // NOI18N
        jLabel19.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel19MouseClicked(evt);
            }
        });
        jPanel5.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(1630, 10, -1, -1));

        jTabbedPane1.addTab("INTERNOS", jPanel5);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel24.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel24.setText("SAN FRANCISCO DE ASÍS");
        jPanel2.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, -1, -1));

        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton4.setText("BUSCAR");
        jButton4.addActionListener(this::jButton4ActionPerformed);
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, 110, 30));

        txtbus2.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtbus2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtbus2KeyPressed(evt);
            }
        });
        jPanel2.add(txtbus2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 170, 30));

        jt2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane5.setViewportView(jt2);

        jPanel2.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 1710, 510));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/atras.png"))); // NOI18N
        jLabel20.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel20MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(1630, 10, -1, -1));

        jTabbedPane1.addTab("USUARIOS", jPanel2);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1710, 650));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtbus1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtbus1KeyPressed

    }//GEN-LAST:event_txtbus1KeyPressed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jLabel17MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel17MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel17MouseClicked

    private void txtbusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtbusKeyPressed

    }//GEN-LAST:event_txtbusKeyPressed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel19MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel19MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel19MouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void txtbus2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtbus2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtbus2KeyPressed

    private void jLabel20MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel20MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel20MouseClicked

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jt1;
    private javax.swing.JTable jt2;
    private javax.swing.JTable jt3;
    private javax.swing.JTextField txtbus;
    private javax.swing.JTextField txtbus1;
    private javax.swing.JTextField txtbus2;
    // End of variables declaration//GEN-END:variables
}
