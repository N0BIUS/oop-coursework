package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {

    private final JComboBox<String> taskSelector;
    private final JTextField inputField;
    private final JTextArea outputArea;
    private final JButton runButton;
    private final JButton chooseDictButton;
    private final JButton chooseTextButton;

    private File dictionaryFile;
    private File textFile;

    public MainFrame() {
        setTitle("Курсовая работа - ООП");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // Верхняя панель
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Выберите задание:"));
        taskSelector = new JComboBox<>(new String[]{"Задание 1", "Задание 2", "Задание 3", "Задание 4"});
        topPanel.add(taskSelector);
        add(topPanel, BorderLayout.NORTH);

        // Панель ввода
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        inputPanel.add(inputField, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel();
        runButton = new JButton("Выполнить");
        chooseDictButton = new JButton("Выбрать словарь");
        chooseTextButton = new JButton("Выбрать текст");
        buttonsPanel.add(runButton);
        buttonsPanel.add(chooseDictButton);
        buttonsPanel.add(chooseTextButton);
        inputPanel.add(buttonsPanel, BorderLayout.EAST);

        add(inputPanel, BorderLayout.SOUTH);

        // Область вывода
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Слушатели
        runButton.addActionListener(e -> runTask());
        chooseDictButton.addActionListener(e -> chooseFile(true));
        chooseTextButton.addActionListener(e -> chooseFile(false));

        setVisible(true);
    }

private void chooseFile(boolean isDict) {
    JFileChooser chooser = new JFileChooser();
    chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Текстовые файлы (*.txt)", "txt"));

    java.io.File startDir = new java.io.File("src/lab3");
    if (startDir.exists() && startDir.isDirectory()) {
        chooser.setCurrentDirectory(startDir);
    }

    if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
        java.io.File selected = chooser.getSelectedFile();
        if (!selected.getName().toLowerCase().endsWith(".txt")) {
            JOptionPane.showMessageDialog(this, "Можно выбрать только .txt файл");
            return;
        }
        if (isDict) dictionaryFile = selected;
        else textFile = selected;
    }
}

    private void runTask() {
        outputArea.setText("");
        String task = (String) taskSelector.getSelectedItem();
        String input = inputField.getText();

        switch (task) {
            case "Задание 1" -> {
    String[] parts = input.split(" ");
    if (parts.length < 3) {
        outputArea.append("Введите: <способ> <откуда> <куда>\n");
        break;
    }

    String strategyName = parts[0];
    String from = parts[1];
    String to = parts[2];

    lab1.MoveStrategy strategy = null;

    switch (strategyName) {
        case "walk" -> strategy = new lab1.WalkStrategy();
        case "horse" -> strategy = new lab1.HorseStrategy();
        case "fly" -> strategy = new lab1.FlyStrategy();
    }

    if (strategy == null) {
        outputArea.append("Неизвестный способ: " + strategyName + "\n");
        break;
    }

    lab1.Hero hero = new lab1.Hero("Артур", strategy);

    java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
    java.io.PrintStream oldOut = System.out;
    System.setOut(new java.io.PrintStream(baos));
    hero.move(from, to);
    System.setOut(oldOut);
    outputArea.append(baos.toString());
}
case "Задание 2" -> {
    lab2.Target target = new lab2.Target();

    java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
    java.io.PrintStream oldOut = System.out;
    System.setOut(new java.io.PrintStream(baos));
    try {
        lab2.Invoker.invoke(target);
    } catch (Exception ex) {
        System.setOut(oldOut);
        outputArea.append("Ошибка: " + ex.getMessage() + "\n");
        break;
    }
    System.setOut(oldOut);
    outputArea.append(baos.toString());
}
case "Задание 3" -> {
    if (dictionaryFile == null) {
        outputArea.append("Сначала выберите файл словаря\n");
        break;
    }

    lab3.Translator translator = new lab3.Translator();
    try {
        translator.loadDictionary(dictionaryFile);
    } catch (lab3.FileReadException | lab3.InvalidFileFormatException ex) {
        outputArea.append("Ошибка: " + ex.getMessage() + "\n");
        break;
    }

    String text;
    if (textFile != null) {
        try {
            text = new String(java.nio.file.Files.readAllBytes(textFile.toPath()),
                    java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception ex) {
            outputArea.append("Ошибка чтения текста: " + ex.getMessage() + "\n");
            break;
        }
    } else {
        text = input;
    }

    outputArea.append(translator.translate(text) + "\n");
}
case "Задание 4" -> {
    outputArea.append("Введите данные через запятую (числа: 1,2,3,4; строки: a,b,c)\n\n");

    String[] parts = input.split(",");
    List<String> strList = new ArrayList<>();
    List<Integer> intList = new ArrayList<>();
    boolean hasNumbers = false;
    boolean hasStrings = false;

    for (String p : parts) {
        String trimmed = p.trim();
        if (trimmed.isEmpty()) continue;
        try {
            intList.add(Integer.parseInt(trimmed));
            hasNumbers = true;
        } catch (NumberFormatException e) {
            strList.add(trimmed);
            hasStrings = true;
        }
    }

    if (hasNumbers) {
        outputArea.append("1) Среднее: " + lab4.StreamTasks.average(intList) + "\n");
        outputArea.append("3) Квадраты уникальных: " + lab4.StreamTasks.uniqueSquares(intList) + "\n");
        outputArea.append("4) Последний: " + lab4.StreamTasks.last(intList) + "\n");
        int[] arr = intList.stream().mapToInt(i -> i).toArray();
        outputArea.append("5) Сумма чётных: " + lab4.StreamTasks.sumEven(arr) + "\n");
    }

    if (hasStrings) {
        outputArea.append("2) Верхний регистр + _new_: " + lab4.StreamTasks.upperWithPrefix(strList) + "\n");
        try {
            outputArea.append("6) Map: " + lab4.StreamTasks.toMap(strList) + "\n");
        } catch (IllegalStateException ex) {
            outputArea.append("6) Map: ошибка — повторяющиеся ключи (первый символ строки)\n");
        }
    }
}
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}