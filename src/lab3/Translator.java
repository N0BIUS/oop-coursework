package lab3;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Translator {

    private final Map<String, String> dictionary = new HashMap<>();
    private final List<String> sortedKeys = new ArrayList<>();

    public void loadDictionary(File file) throws FileReadException, InvalidFileFormatException {
        if (!file.exists() || !file.canRead()) {
            throw new FileReadException("Файл не существует или нет доступа: " + file.getPath());
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length != 2 || parts[0].trim().isEmpty() || parts[1].trim().isEmpty()) {
                    throw new InvalidFileFormatException(
                            "Неверный формат строки " + lineNumber + ": " + line);
                }

                String left = parts[0].trim().toLowerCase();
                String right = parts[1].trim();
                dictionary.put(left, right);
            }
        } catch (IOException e) {
            throw new FileReadException("Ошибка чтения файла: " + file.getPath(), e);
        }

        sortedKeys.clear();
        sortedKeys.addAll(dictionary.keySet());
        sortedKeys.sort((a, b) -> Integer.compare(b.length(), a.length()));
    }

    public String translate(String text) {
        String lower = text.toLowerCase();
        StringBuilder result = new StringBuilder();

        int i = 0;
        while (i < lower.length()) {
            boolean matched = false;

            for (String key : sortedKeys) {
                if (lower.startsWith(key, i)) {
                    result.append(dictionary.get(key));
                    i += key.length();
                    matched = true;
                    break;
                }
            }

            if (!matched) {
                result.append(text.charAt(i));
                i++;
            }
        }

        return result.toString();
    }
}