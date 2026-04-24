package adminsfa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class Registro_Usuario extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Registro_Usuario.class.getName());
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
    String rolUsuario;

    public Registro_Usuario(String rol) {
        initComponents();
        setLocationRelativeTo(null);
        this.setTitle("REGISTRO");
        this.rolUsuario = rol;
    }

    public void LimpiarUsusario() {
        txtdni.setText("");
        txtnom.setText("");
        txtape.setText("");
        txtcla.setText("");
    }

    public void RegistrarUsuario() {
        Connection con = getConection();
        PreparedStatement ps;
        ResultSet rs;
        try {
            ps = con.prepareStatement("INSERT INTO user(DNI,nombre,apellidos,rango,clave)"
                    + "VALUES(?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, txtdni.getText());
            ps.setString(2, txtnom.getText());
            ps.setString(3, txtape.getText());
            ps.setString(4, cbran.getSelectedItem().toString());
            ps.setString(5, txtcla.getText());
            ps.executeUpdate();
            rs = ps.getGeneratedKeys();
            rs.next();
            JOptionPane.showMessageDialog(null, "AGREGADO EXITOSAMENTE");
            LimpiarUsusario();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        txtdni = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtnom = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtape = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtcla = new javax.swing.JPasswordField();
        btningresar = new javax.swing.JButton();
        cbran = new javax.swing.JComboBox<>();
        jLabel25 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtdni1 = new javax.swing.JTextField();
        txtnom1 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtape1 = new javax.swing.JTextField();
        cbran1 = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtcla1 = new javax.swing.JPasswordField();
        btningresar1 = new javax.swing.JButton();
        btningresar2 = new javax.swing.JButton();
        jLabel26 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtdni.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtdni.addActionListener(this::txtdniActionPerformed);
        jPanel1.add(txtdni, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 190, -1));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel3.setText("DNI");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel1.setText("SAN FRANCISCO DE ASÍS");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel4.setText("NOMBRE");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, -1, -1));

        txtnom.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtnom.addActionListener(this::txtnomActionPerformed);
        jPanel1.add(txtnom, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 140, 190, -1));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel5.setText("APELLIDOS");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, -1));

        txtape.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtape.addActionListener(this::txtapeActionPerformed);
        jPanel1.add(txtape, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 190, 190, -1));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel6.setText("RANGO");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel7.setText("CLAVE");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, -1, -1));

        txtcla.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jPanel1.add(txtcla, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, 190, -1));

        btningresar.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btningresar.setText("REGISTRAR");
        btningresar.addActionListener(this::btningresarActionPerformed);
        jPanel1.add(btningresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 360, -1, -1));

        cbran.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        cbran.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "admin", "user" }));
        jPanel1.add(cbran, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, 190, -1));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/hacia-atras (1).png"))); // NOI18N
        jLabel25.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel25MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 360, 40, -1));

        jTabbedPane1.addTab("NUEVO", jPanel1);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel2.setText("SAN FRANCISCO DE ASÍS");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel8.setText("DNI");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        txtdni1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtdni1.addActionListener(this::txtdni1ActionPerformed);
        jPanel2.add(txtdni1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 190, -1));

        txtnom1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtnom1.addActionListener(this::txtnom1ActionPerformed);
        jPanel2.add(txtnom1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 140, 190, -1));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel9.setText("NOMBRE");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, -1, -1));

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel10.setText("APELLIDOS");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, -1));

        txtape1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtape1.addActionListener(this::txtape1ActionPerformed);
        jPanel2.add(txtape1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 190, 190, -1));

        cbran1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        cbran1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ADMIN", "USUARIO" }));
        jPanel2.add(cbran1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, 190, -1));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel11.setText("RANGO");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel12.setText("CLAVE");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, -1, -1));

        txtcla1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jPanel2.add(txtcla1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, 190, -1));

        btningresar1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btningresar1.setText("ACTUALIZAR");
        btningresar1.addActionListener(this::btningresar1ActionPerformed);
        jPanel2.add(btningresar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 350, -1, -1));

        btningresar2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btningresar2.setText("BORRAR");
        btningresar2.addActionListener(this::btningresar2ActionPerformed);
        jPanel2.add(btningresar2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/hacia-atras (1).png"))); // NOI18N
        jLabel26.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel26MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 350, 40, -1));

        jTabbedPane1.addTab("ACTUALIZAR/BORRAR", jPanel2);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 440));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtdniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdniActionPerformed

    }//GEN-LAST:event_txtdniActionPerformed

    private void txtnomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnomActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnomActionPerformed

    private void txtapeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtapeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtapeActionPerformed

    private void btningresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresarActionPerformed
        RegistrarUsuario();
    }//GEN-LAST:event_btningresarActionPerformed

    private void txtdni1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdni1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdni1ActionPerformed

    private void txtnom1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnom1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnom1ActionPerformed

    private void txtape1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtape1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtape1ActionPerformed

    private void btningresar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresar1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btningresar1ActionPerformed

    private void btningresar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresar2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btningresar2ActionPerformed

    private void jLabel25MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel25MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel25MouseClicked

    private void jLabel26MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel26MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel26MouseClicked

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btningresar;
    private javax.swing.JButton btningresar1;
    private javax.swing.JButton btningresar2;
    private javax.swing.JComboBox<String> cbran;
    private javax.swing.JComboBox<String> cbran1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField txtape;
    private javax.swing.JTextField txtape1;
    private javax.swing.JPasswordField txtcla;
    private javax.swing.JPasswordField txtcla1;
    private javax.swing.JTextField txtdni;
    private javax.swing.JTextField txtdni1;
    private javax.swing.JTextField txtnom;
    private javax.swing.JTextField txtnom1;
    // End of variables declaration//GEN-END:variables
}
