package adminsfa;

import javax.swing.JOptionPane;

public class PANEL extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PANEL.class.getName());
    String rolUsuario;

    public PANEL(String rol) {
        initComponents();
        setLocationRelativeTo(null);
        this.setSize(399, 399);
        this.setTitle("PANEL");
        this.rolUsuario = rol;
        configurarPermisos();
        System.out.println("Rol recibido en PANEL: " + rolUsuario);
    }

    private void configurarPermisos() {

        if ("admin".equalsIgnoreCase(rolUsuario)) {
            btnInventario.setEnabled(true);
            btnInternos.setEnabled(true);
            btnReportes.setEnabled(true);
            btnUsuarios.setEnabled(true);
        } else {
            btnInventario.setEnabled(true);
            btnInternos.setEnabled(true);
            btnReportes.setEnabled(false);
            btnUsuarios.setEnabled(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnInternos = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnInventario = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnInternos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/registrado.png"))); // NOI18N
        btnInternos.addActionListener(this::btnInternosActionPerformed);
        getContentPane().add(btnInternos, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 50, 140, 120));

        btnReportes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/inmigracion.png"))); // NOI18N
        btnReportes.addActionListener(this::btnReportesActionPerformed);
        getContentPane().add(btnReportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 230, 140, 120));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel1.setText("REGISTRO / SALIDA");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 20, -1, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel2.setText("REPORTES");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 200, -1, -1));

        btnInventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/inventario (2).png"))); // NOI18N
        btnInventario.addActionListener(this::btnInventarioActionPerformed);
        getContentPane().add(btnInventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, 140, 120));

        btnUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/nueva-cuenta (1).png"))); // NOI18N
        btnUsuarios.addActionListener(this::btnUsuariosActionPerformed);
        getContentPane().add(btnUsuarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 140, 120));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel3.setText("INVENTARIO");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, -1, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel4.setText("REGISTRO USUARIO");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, -1, -1));

        btnCerrarSesion.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        btnCerrarSesion.setText("CERRAR SESION");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);
        getContentPane().add(btnCerrarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 360, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
        Reportes re = new Reportes(rolUsuario);
        re.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnReportesActionPerformed

    private void btnInternosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInternosActionPerformed
        INTERNOS inte = new INTERNOS(rolUsuario);
        inte.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnInternosActionPerformed

    private void btnInventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInventarioActionPerformed
        INVENTARIO inv = new INVENTARIO(rolUsuario);
        inv.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnInventarioActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        Registro_Usuario ru = new Registro_Usuario(rolUsuario);
        ru.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Desea cerrar sesión?",
                "Cerrar Sesión",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {
            rolUsuario = null;
            LOGIN login = new LOGIN();
            login.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_btnCerrarSesionActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnInternos;
    private javax.swing.JButton btnInventario;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
