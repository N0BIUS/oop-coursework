package lab3;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите путь к файлу словаря: ");
        String path = scanner.nextLine();

        Translator translator = new Translator();

        try {
            translator.loadDictionary(new File(path));
        } catch (FileReadException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        } catch (InvalidFileFormatException e) {
            System.out.println("Ошибка формата файла: " + e.getMessage());
            return;
        }

        System.out.print("Введите текст для перевода: ");
        String text = scanner.nextLine();

        System.out.println("Результат: " + translator.translate(text));
    }
}