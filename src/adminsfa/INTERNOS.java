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
import java.time.format.DateTimeFormatter;

public class INTERNOS extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(INTERNOS.class.getName());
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
    DefaultTableModel modelo1;
    String bdatos1[][] = {};
    String rolUsuario;

    public INTERNOS(String rol) {
        initComponents();
        setLocationRelativeTo(null);
        this.setSize(730, 590);
        this.setTitle("INTERNOS");  
        this.rolUsuario = rol;
        cbmo.addActionListener(e -> {
            String motivo = cbmo.getSelectedItem().toString();
            if (motivo.equals("ALTA MÉDICA") || motivo.equals("TRASLADO")) {
                cbest1.setSelectedItem("EGRESADO");
            } else {
                cbest1.setSelectedItem("RETIRADO");
            }
        });
    }

    public boolean validarFecha(String fechaTexto) {

        if (!fechaTexto.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }

        try {
            java.time.LocalDate fecha = java.time.LocalDate.parse(fechaTexto);
            return !fecha.isAfter(java.time.LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    

    public void LimpiarCampos() {
        txtnom.setText("");
        txtape.setText("");
        txtdni.setText("");
        txtfe.setText("");
        txttel.setText("");
        txtdi.setText("");
        txtnoc.setText("");
        txtpa.setText("");
        txttela.setText("");
    }

    public void AgregarInterno() {
        int agregar3 = 0;
        Connection con = getConection();
        PreparedStatement ps;
        ResultSet rs;
        DateTimeFormatter dtf3 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (agregar3 == 0) {
            int res = JOptionPane.showConfirmDialog(null, "¿Seguro?", "Alerta", JOptionPane.YES_NO_OPTION, 0);
            if (res == 0) {
                try {
                    if (txtdni.getText().isEmpty() || txtnom.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Complete los campos obligatorios");
                        return;
                    }
                    ps = con.prepareStatement("SELECT id_interno FROM interno WHERE dni = ?");
                    ps.setString(1, txtdni.getText());
                    rs = ps.executeQuery();
                    int idInterno;
                    if (rs.next()) {
                        idInterno = rs.getInt("id_interno");
                    } else {
                        if (!validarFecha(txtfe.getText())) {
                            JOptionPane.showMessageDialog(null,
                                    "Fecha inválida. Use formato AAAA-MM-DD\nEjemplo: 2026-02-13");
                            return;
                        }
                        ps = con.prepareStatement(
                                "INSERT INTO interno (nombres, apellidos, dni, fecha_nacimiento, telefono, direccion, contacto_nombre, contacto_parentesco, contacto_telefono) VALUES (?,?,?,?,?,?,?,?,?)",
                                Statement.RETURN_GENERATED_KEYS
                        );
                        ps.setString(1, txtnom.getText());
                        ps.setString(2, txtape.getText());
                        ps.setString(3, txtdni.getText());
                        ps.setString(4, txtfe.getText());
                        ps.setString(5, txttel.getText());
                        ps.setString(6, txtdi.getText());
                        ps.setString(7, txtnoc.getText());
                        ps.setString(8, txtpa.getText());
                        ps.setString(9, txttela.getText());
                        ps.executeUpdate();
                        rs = ps.getGeneratedKeys();
                        rs.next();
                        idInterno = rs.getInt(1);
                        Constancia_Ingreso miPlantilla = new Constancia_Ingreso(txtnom.getText(), txtape.getText(), dtf3.format(LocalDateTime.now()), txtdni.getText());
                        miPlantilla.crearPlantilla();
                    }
                    ps = con.prepareStatement(
                            "INSERT INTO ingreso (id_interno, fecha_ingreso, tipo_ingreso, motivo, estado) VALUES (?,?,?,?,?)"
                    );
                    ps.setInt(1, idInterno);
                    ps.setDate(2, new java.sql.Date(System.currentTimeMillis()));
                    ps.setString(3, cbti.getSelectedItem().toString());
                    ps.setString(4, txtmo.getText());
                    ps.setString(5, "Activo");
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Ingreso registrado correctamente");
                    Constancia_Ingreso miPlantilla = new Constancia_Ingreso(txtnom.getText(), txtape.getText(), dtf3.format(LocalDateTime.now()), txtdni.getText());
                    miPlantilla.crearPlantilla();
                    LimpiarCampos();

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(null, "No se guardaron los datos");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Guardado exitosamente");
        }
    }

    public void AgregarSalida() {
        DateTimeFormatter dtf3 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (txtdni1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese DNI");
            return;
        }
        int opcion = JOptionPane.showConfirmDialog(
                null,
                "¿Está seguro de registrar la salida?",
                "Confirmar Salida",
                JOptionPane.YES_NO_OPTION
        );
        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }
        Connection con = getConection();
        try {
            if (!validarFecha(txtfe2.getText())) {
                JOptionPane.showMessageDialog(null,
                        "Fecha inválida. Use formato AAAA-MM-DD\nEjemplo: 2026-02-13");
                return;
            }
            PreparedStatement ps1 = con.prepareStatement(
                    "INSERT INTO salida (dni, fecha_salida, motivo, observacion) VALUES (?, ?, ?, ?)"
            );
            ps1.setString(1, txtdni1.getText());
            ps1.setString(2, txtfe2.getText());
            ps1.setString(3, cbmo.getSelectedItem().toString());
            ps1.setString(4, txtob.getText());
            ps1.executeUpdate();
            PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE ingreso i "
                    + "JOIN interno t ON t.id_interno = i.id_interno "
                    + "SET i.estado = ? "
                    + "WHERE t.dni = ?"
            );
            ps2.setString(1, cbest1.getSelectedItem().toString());
            ps2.setString(2, txtdni1.getText());
            ps2.executeUpdate();
            JOptionPane.showMessageDialog(null, "Salida registrada correctamente");
            Constancia_Salida miPlantilla = new Constancia_Salida(txtnom1.getText(), txtape1.getText(), dtf3.format(LocalDateTime.now()), txtdni1.getText(), txtfe2.getText());
            miPlantilla.crearPlantilla();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void BuscarInternoPorDni() {
        if (txtdni.getText().trim().isEmpty()) {
            return;
        }
        Connection con = getConection();
        PreparedStatement ps;
        ResultSet rs;
        try {

            ps = con.prepareStatement("SELECT * FROM interno WHERE dni = ?");
            ps.setString(1, txtdni.getText());
            rs = ps.executeQuery();
            if (rs.next()) {
                txtnom.setText(rs.getString("nombres"));
                txtape.setText(rs.getString("apellidos"));
                txtfe.setText(rs.getString("fecha_nacimiento"));
                txttel.setText(rs.getString("telefono"));
                txtdi.setText(rs.getString("direccion"));
                txtnoc.setText(rs.getString("contacto_nombre"));
                txtpa.setText(rs.getString("contacto_parentesco"));
                txttela.setText(rs.getString("contacto_telefono"));
            } else {
                txtnom.setText("");
                txtape.setText("");
                txtfe.setText("");
                txttel.setText("");
                txtdi.setText("");
                txtnoc.setText("");
                txtpa.setText("");
                txttela.setText("");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.getMessage());
        }
    }

    public void BuscarIntersoSalida() {
        if (txtdni1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese un DNI");
            return;
        }
        Connection con = getConection();
        PreparedStatement ps;
        ResultSet rs;
        try {
            ps = con.prepareStatement(
                    "SELECT t.nombres, t.apellidos, i.fecha_ingreso "
                    + "FROM interno t "
                    + "LEFT JOIN ingreso i ON t.id_interno = i.id_interno "
                    + "WHERE t.dni = ?"
            );
            ps.setString(1, txtdni1.getText());
            rs = ps.executeQuery();
            if (rs.next()) {
                txtnom1.setText(rs.getString("nombres"));
                txtape1.setText(rs.getString("apellidos"));
                txtfe1.setText(rs.getString("fecha_ingreso"));
            } else {
                JOptionPane.showMessageDialog(null, "DNI no encontrado");
                txtnom1.setText("");
                txtape1.setText("");
                txtfe1.setText("");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txttel = new javax.swing.JTextField();
        txtdi = new javax.swing.JTextField();
        cbest = new javax.swing.JComboBox<>();
        cbti = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtmo = new javax.swing.JTextPane();
        jPanel4 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtnoc = new javax.swing.JTextField();
        txtpa = new javax.swing.JTextField();
        txttela = new javax.swing.JTextField();
        txtfe = new javax.swing.JTextField();
        txtnom = new javax.swing.JTextField();
        txtape = new javax.swing.JTextField();
        txtdni = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel25 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        txtdni1 = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txtnom1 = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        txtape1 = new javax.swing.JTextField();
        txtfe1 = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txtfe2 = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        cbmo = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        cbest1 = new javax.swing.JComboBox<>();
        jLabel22 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtob = new javax.swing.JTextPane();
        jButton2 = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel1.setText("SAN FRANCISCO DE ASÍS");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, -1, -1));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel2.setText("DNI");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel3.setText("NOMBRE");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setText("APELLIDOS");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 70, -1, -1));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setText("FECHA DE NACIMIENTO");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setText("TELÉFONO");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel7.setText("DIRECCIÓN");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setText("TIPO DE INGRESO");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 30, -1, -1));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel9.setText("ESTADO");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, -1, -1));

        jLabel13.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel13.setText("MOTIVO");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 140, -1, -1));

        txttel.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel3.add(txttel, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 30, 150, -1));

        txtdi.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel3.add(txtdi, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 90, 150, -1));

        cbest.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cbest.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ACTIVO", "EGRESADO" }));
        cbest.setEnabled(false);
        jPanel3.add(cbest, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 90, 150, -1));

        cbti.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cbti.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VOLUNTARIO", "FAMILIAR", "JUDICIAL" }));
        jPanel3.add(cbti, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 30, 150, -1));

        txtmo.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jScrollPane1.setViewportView(txtmo);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 160, 370, 80));

        jTabbedPane2.addTab("DATOS INTERNO", jPanel3);

        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel10.setText("NOMBRE COMPLETO");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, -1, -1));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel11.setText("PARENTESCO");
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, -1));

        jLabel12.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel12.setText("TELÉFONO");
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, -1, -1));

        txtnoc.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel4.add(txtnoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 30, 290, -1));

        txtpa.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel4.add(txtpa, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 90, 150, -1));

        txttela.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel4.add(txttela, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 150, 150, -1));

        jTabbedPane2.addTab("DATOS APODERADO", jPanel4);

        jPanel1.add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 710, 290));

        txtfe.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel1.add(txtfe, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 110, 150, -1));

        txtnom.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel1.add(txtnom, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, 150, -1));

        txtape.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel1.add(txtape, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 60, 150, -1));

        txtdni.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtdni.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtdniFocusLost(evt);
            }
        });
        jPanel1.add(txtdni, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, 150, -1));

        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton1.setText("AGREGAR");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 460, -1, -1));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/hacia-atras (1).png"))); // NOI18N
        jLabel25.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel25MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 0, -1, -1));

        jTabbedPane1.addTab("INGRESO", jPanel1);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("Times New Roman", 1, 28)); // NOI18N
        jLabel14.setText("SAN FRANCISCO DE ASÍS");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, -1, -1));

        txtdni1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtdni1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtdni1FocusLost(evt);
            }
        });
        jPanel2.add(txtdni1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 70, 150, -1));

        jLabel15.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel15.setText("DNI");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        jLabel16.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel16.setText("MOTIVO");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, -1, -1));

        txtnom1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtnom1.setEnabled(false);
        jPanel2.add(txtnom1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, 150, -1));

        jLabel17.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel17.setText("FECHA DE INGRESO");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, -1, -1));

        jLabel18.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel18.setText("APELLIDOS");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 70, -1, -1));

        txtape1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtape1.setEnabled(false);
        jPanel2.add(txtape1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 70, 150, -1));

        txtfe1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        txtfe1.setEnabled(false);
        jPanel2.add(txtfe1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 110, 150, -1));

        jLabel19.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel19.setText("FECHA DE SALIDA");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 160, -1, -1));

        txtfe2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel2.add(txtfe2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 160, 150, -1));

        jLabel20.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel20.setText("NOMBRE");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, 20));

        cbmo.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cbmo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ALTA MÉDICA", "RETIRO VOLUNTARIO", "TRASLADO", "EXPULSIÓN", "FALLECIMIENTO", "OTRO" }));
        jPanel2.add(cbmo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 160, 150, -1));

        jLabel21.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel21.setText("ESTADO");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 210, -1, -1));

        cbest1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        cbest1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "RETIRADO", "ACTIVO", "EGRESADO" }));
        cbest1.setEnabled(false);
        jPanel2.add(cbest1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 210, 150, -1));

        jLabel22.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel22.setText("OBSERVACIONES");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 260, -1, -1));

        txtob.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jScrollPane2.setViewportView(txtob);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 290, 490, 150));

        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        jButton2.setText("AGREGAR");
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 460, -1, -1));

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/hacia-atras (1).png"))); // NOI18N
        jLabel27.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel27MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 0, -1, -1));

        jTabbedPane1.addTab("SALIDA", jPanel2);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel27MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel27MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel27MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        AgregarSalida();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtdni1FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtdni1FocusLost
        BuscarIntersoSalida();
    }//GEN-LAST:event_txtdni1FocusLost

    private void jLabel25MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel25MouseClicked
        PANEL pan = new PANEL(rolUsuario);
        pan.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel25MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        AgregarInterno();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txtdniFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtdniFocusLost
        BuscarInternoPorDni();
    }//GEN-LAST:event_txtdniFocusLost



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cbest;
    private javax.swing.JComboBox<String> cbest1;
    private javax.swing.JComboBox<String> cbmo;
    private javax.swing.JComboBox<String> cbti;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel27;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTextField txtape;
    private javax.swing.JTextField txtape1;
    private javax.swing.JTextField txtdi;
    private javax.swing.JTextField txtdni;
    private javax.swing.JTextField txtdni1;
    private javax.swing.JTextField txtfe;
    private javax.swing.JTextField txtfe1;
    private javax.swing.JTextField txtfe2;
    private javax.swing.JTextPane txtmo;
    private javax.swing.JTextField txtnoc;
    private javax.swing.JTextField txtnom;
    private javax.swing.JTextField txtnom1;
    private javax.swing.JTextPane txtob;
    private javax.swing.JTextField txtpa;
    private javax.swing.JTextField txttel;
    private javax.swing.JTextField txttela;
    // End of variables declaration//GEN-END:variables
}
