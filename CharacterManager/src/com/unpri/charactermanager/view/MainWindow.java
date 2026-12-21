
package com.unpri.charactermanager.view;

import javax.swing.*;
import java.awt.*;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

public class MainWindow extends JFrame {

    public MainWindow(CharacterManager manager) {

        setTitle("Character Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setMinimumSize(new Dimension(350, 300));
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel judul = new JLabel(
            "DAFTAR KARAKTER GAME",
            SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(judul, BorderLayout.NORTH);

        JPanel daftarKarakter = new JPanel();
        daftarKarakter.setLayout(
            new BoxLayout(daftarKarakter, BoxLayout.Y_AXIS)
        );

        for (Character character : manager.getAllCharacters()) {

            JLabel label = new JLabel(
                character.getName()
                + " | " + character.getType()
                + " | Level " + character.getLevel()
            );

            label.setFont(new Font("Arial", Font.PLAIN, 15));
            label.setBorder(
                BorderFactory.createEmptyBorder(8, 5, 8, 5)
            );

            daftarKarakter.add(label);
        }

        JScrollPane scrollPane = new JScrollPane(daftarKarakter);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JLabel statistik = new JLabel(
            "Total Karakter: " + manager.getTotalCharacters()
            + " | Rata-rata Level: "
            + String.format("%.2f", manager.getAverageLevel())
        );

        statistik.setFont(new Font("Arial", Font.BOLD, 14));
        mainPanel.add(statistik, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }
}
