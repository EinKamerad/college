/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 *
 * @author 10160@stud.pgt.su
 */
public class AddSell_se extends JDialog{
    public AddSell_se(Frame owner) {
        super(owner, "Добавить продажу", true); // модальный диалог
        setLayout(new BorderLayout());

        Color bgColor = new Color(102, 102, 255);
        Color textColor = new Color(0, 0, 0);
        Color buttonColor = new Color(255, 255, 0);
        
        getContentPane().setBackground(bgColor);

        // Панель с полями ввода (только для вида)
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.setBackground(bgColor);

        inputPanel.add(new JLabel("Логин покупателя:"));
        inputPanel.add(new JTextField());

        inputPanel.add(new JLabel("Компонент:"));
        inputPanel.add(new JComboBox<>(new String[]{"ОЗУ", "Процессоры", "Видеокарты"}));

        inputPanel.add(new JLabel("Количество:"));
        inputPanel.add(new JTextField());

        inputPanel.add(new JLabel("Цена при продаже:"));
        inputPanel.add(new JTextField());

        // Кнопки
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");

        // Обе кнопки просто закрывают окно
        ActionListener closeAction = e -> dispose();

        saveButton.addActionListener(closeAction);
        cancelButton.addActionListener(closeAction);

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        saveButton.setBackground(buttonColor);
        saveButton.setForeground(textColor); // чёрный текст на жёлтой кнопке
        cancelButton.setBackground(buttonColor);
        cancelButton.setForeground(textColor);
        buttonPanel.setBackground(bgColor);

        add(inputPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
    }
}
