/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugaspenting;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/**
 *
 * @author rrama
 */
public class Main extends JFrame{
    // Komponen untuk Login page
    JTextField inputUser = new JTextField();
    JPasswordField inputPassword = new JPasswordField();
    JRadioButton laki = new JRadioButton("Laki-laki");
    JRadioButton perempuan = new JRadioButton("Perempuan");
    JButton buttonLogin = new JButton("Login");
    
    public Main(){
        setTitle("Login page");
        setSize(300,500);
        setLayout(new BorderLayout(10,10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        //Header
        JPanel headerPanel = new JPanel(new GridLayout(2,1));
        JLabel sambutan = new JLabel("Selamat Datang!");
        sambutan.setFont(new Font("Arial", Font.BOLD, 20));
        JLabel deskripsi = new JLabel("Silahkan Login terlebih dahulu untuk melanjutkan...");
        
        headerPanel.add(sambutan);
        headerPanel.add(deskripsi);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        //panel input
        JPanel formPanel = new JPanel (new GridLayout(6,1,5,5));
        formPanel.add(new JLabel("Username :"));
        formPanel.add(inputUser);
        formPanel.add(new JLabel("Password :"));
        formPanel.add(inputPassword);
        formPanel.add(new JLabel("Jenis Kelamin"));
        
        //pulih jns kelamin
        JPanel jenisKelamin = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup kelaminGroup = new ButtonGroup();
        kelaminGroup.add(laki);
        kelaminGroup.add(perempuan);
        jenisKelamin.add(laki);
        jenisKelamin.add(perempuan);
        formPanel.add(jenisKelamin);
        
        formPanel.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        
        //Footer Panel (button)
        JPanel footerPanel = new JPanel(new GridLayout(1,1));
        buttonLogin.setPreferredSize(new Dimension(0,40));
        footerPanel.add(buttonLogin);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10,20,20,20));
        
        // Menambahkan ke Frame Utama
        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
        
        //event handling
        buttonLogin.addActionListener(new ActionListener(){
             @Override
            public void actionPerformed(ActionEvent e) {
                String username = inputUser.getText();
                String password = new String(inputPassword.getPassword());
                String gender = laki.isSelected() ? "Mr." : (perempuan.isSelected() ? "Mrs." : "");

                if (password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Password tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
                } else if (username.isEmpty() || gender.equals("")) {
                    JOptionPane.showMessageDialog(null, "Lengkapi semua data!", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    new TampilanUtama(gender, username).setVisible(true);
                    dispose(); // Tutup frame login
                }
            }
            
        });
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        new Main().setVisible(true);
    }
    
}
