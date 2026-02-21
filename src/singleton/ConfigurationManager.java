package singleton;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ConfigurationManager {

    // 1. Единственный экземпляр
    private static volatile ConfigurationManager instance;

    // 2. Хранилище настроек
    private Map<String, String> settings;

    // 3. Приватный конструктор
    private ConfigurationManager() {
        settings = new HashMap<>();
    }

    // 4. Потокобезопасный доступ (Double-checked locking)
    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    // 5. Работа с настройками
    public void setSetting(String key, String value) {
        settings.put(key, value);
    }

    public String getSetting(String key) {
        if (!settings.containsKey(key)) {
            throw new RuntimeException("Настройка не найдена: " + key);
        }
        return settings.get(key);
    }

    // 6. Сохранение в файл
    public void saveToFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (var entry : settings.entrySet()) {
                writer.println(entry.getKey() + "=" + entry.getValue());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 7. Загрузка из файла
    public void loadFromFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            settings.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=");
                settings.put(parts[0], parts[1]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
