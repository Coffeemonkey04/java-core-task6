package app;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class App {

    public static String greet(String name) {
        if (name == null) {
            return "Привет, гость!";
        } else {
            return "Привет, " + name + "!";
        }
    }

    public static void main(String[] args) {
        Properties props = new Properties();
        try (InputStream in = App.class.getClassLoader().getResourceAsStream("app.properties")) {
            if (in == null) {
                throw new IllegalStateException("Файл app.properties не найден в classpath");
            }
            props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
            String studentName = props.getProperty("student.name");
            System.out.println(greet(studentName));
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения app.properties", e);
        }
    }
}