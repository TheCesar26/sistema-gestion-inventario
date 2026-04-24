package adminsfa;

import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.*;

public class LOGIN extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LOGIN.class.getName());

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
    

    public LOGIN() {
        initComponents();
        setLocationRelativeTo(null);
        this.setSize(400, 300);
        this.setTitle("LOGIN");
        
    }

    public void Ingresar() {
        Connection con = getConection();
        String usuario = txtuser.getText();
        String clave = String.valueOf(txtclave.getPassword());
        if (!usuario.isEmpty()) {
            if (!clave.isEmpty()) {
                try {
                    String sql = "SELECT rango FROM user WHERE DNI = '" + usuario + "' AND clave = '" + clave + "'";
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(sql);
                    if (rs.next()) {
                        String rol = rs.getString("rango");
                        JOptionPane.showMessageDialog(null, "Ingresó correctamente");
                        PANEL pan = new PANEL(rol);
                        pan.setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Datos incorrectos");
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "ERROR AL CONECTAR BASE DE DATOS");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese Clave");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese nombre de usuario (DNI)");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtuser = new javax.swing.JTextField();
        txtclave = new javax.swing.JPasswordField();
        btningresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel1.setText("SAN FRANCISCO DE ASÍS");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel2.setText("CONTRASEÑA");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, -1, -1));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jLabel3.setText("USUARIO");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        txtuser.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtuser.addActionListener(this::txtuserActionPerformed);
        getContentPane().add(txtuser, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 140, -1));

        txtclave.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        txtclave.addActionListener(this::txtclaveActionPerformed);
        txtclave.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtclaveKeyPressed(evt);
            }
        });
        getContentPane().add(txtclave, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 150, 140, -1));

        btningresar.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btningresar.setText("INGRESAR");
        btningresar.addActionListener(this::btningresarActionPerformed);
        getContentPane().add(btningresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btningresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresarActionPerformed
        Ingresar();
    }//GEN-LAST:event_btningresarActionPerformed

    private void txtuserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtuserActionPerformed
        txtclave.requestFocus();
    }//GEN-LAST:event_txtuserActionPerformed

    private void txtclaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtclaveActionPerformed

    }//GEN-LAST:event_txtclaveActionPerformed

    private void txtclaveKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtclaveKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            Ingresar();
        }
    }//GEN-LAST:event_txtclaveKeyPressed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new LOGIN().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btningresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField txtclave;
    private javax.swing.JTextField txtuser;
    // End of variables declaration//GEN-END:variables
}
