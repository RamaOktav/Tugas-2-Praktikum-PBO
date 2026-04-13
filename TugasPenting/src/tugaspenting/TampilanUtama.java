/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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
public class TampilanUtama extends JFrame {
    JTextField inputPanjang = new JTextField();
    JTextField inputLebar = new JTextField();
    JTextField inputTinggi = new JTextField();
    
    JLabel LuasPersegi = new JLabel("[Hasil berupa angka]");
    JLabel KelilingPersegi = new JLabel("[Hasil berupa angka]");
    JLabel VolumeBalok = new JLabel("[Hasil berupa angka]");
    JLabel LuasPermukaan = new JLabel("[Hasil berupa angka]");

    public TampilanUtama(String prefix, String username) {
        setTitle("Halaman Utama");
        setSize(500, 600);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        JLabel lblWelcome = new JLabel("Welcome, " + prefix + " " + username);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 18));
        JLabel lblDesc = new JLabel("Tentukan panjang, lebar, dan tinggi untuk menghitung Balok");
        header.add(lblWelcome);
        header.add(lblDesc);
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        // Form Input
        JPanel formInput = new JPanel(new GridLayout(3, 2, 10, 10));
        formInput.add(new JLabel("Panjang"));
        formInput.add(inputPanjang);
        formInput.add(new JLabel("Lebar"));
        formInput.add(inputLebar);
        formInput.add(new JLabel("Tinggi"));
        formInput.add(inputTinggi);
        formInput.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Button & Result Panel
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        
        JButton btnHitung = new JButton("Hitung");
        JButton btnReset = new JButton("Reset");
        btnHitung.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnReset.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JPanel resultPanel = new JPanel(new GridLayout(5, 2, 5, 10));
        JLabel lblHasilHeader = new JLabel("Hasil");
        lblHasilHeader.setHorizontalAlignment(SwingConstants.CENTER);
        lblHasilHeader.setFont(new Font("Arial", Font.BOLD, 14));

        resultPanel.add(new JLabel("")); // Spacer
        resultPanel.add(lblHasilHeader);
        resultPanel.add(new JLabel("Luas Persegi")); resultPanel.add(LuasPersegi);
        resultPanel.add(new JLabel("Keliling Persegi")); resultPanel.add(KelilingPersegi);
        resultPanel.add(new JLabel("Volume Balok")); resultPanel.add(VolumeBalok);
        resultPanel.add(new JLabel("Luas Permukaan Balok")); resultPanel.add(LuasPermukaan);

        mainContent.add(btnHitung);
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));
        mainContent.add(btnReset);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(resultPanel);
        mainContent.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(header, BorderLayout.NORTH);
        add(formInput, BorderLayout.CENTER);
        add(mainContent, BorderLayout.SOUTH);

        // Logic Hitung
        btnHitung.addActionListener(e -> {
            try {
                double p = Double.parseDouble(inputPanjang.getText());
                double l = Double.parseDouble(inputLebar.getText());
                double t = Double.parseDouble(inputTinggi.getText());

                LuasPersegi.setText(String.valueOf(p * l));
                KelilingPersegi.setText(String.valueOf(2 * (p + l)));
                VolumeBalok.setText(String.valueOf(p * l * t));
                LuasPermukaan.setText(String.valueOf(2 * (p*l + p*t + l*t)));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Masukkan angka yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Logic Reset
        btnReset.addActionListener(e -> {
            inputPanjang.setText("");
            inputLebar.setText("");
            inputTinggi.setText("");
            LuasPersegi.setText("[Hasil berupa angka]");
            KelilingPersegi.setText("[Hasil berupa angka]");
            VolumeBalok.setText("[Hasil berupa angka]");
            LuasPermukaan.setText("[Hasil berupa angka]");
        });
    }
}
