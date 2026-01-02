package ru.astondevs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.cloud.config.server.environment.EnvironmentController;
import org.springframework.cloud.config.server.environment.NativeEnvironmentRepository;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class ConfigDiagnostic implements CommandLineRunner {

    @Autowired(required = false)
    private NativeEnvironmentRepository repository;

    @Autowired(required = false)
    private EnvironmentController controller;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== CONFIG SERVER DIAGNOSTIC ===");
        System.out.println("Current directory: " + new File(".").getAbsolutePath());

        // Проверка папки config
        File configDir = new File("./config");
        System.out.println("Config directory exists: " + configDir.exists());
        System.out.println("Config directory path: " + configDir.getAbsolutePath());

        if (configDir.exists()) {
            System.out.println("Files in config directory:");
            File[] files = configDir.listFiles((dir, name) -> name.endsWith(".yaml") || name.endsWith(".yml"));
            if (files != null) {
                for (File file : files) {
                    System.out.println("  - " + file.getName() + " (" + file.length() + " bytes)");
                }
            }
        }

        System.out.println("NativeEnvironmentRepository: " + (repository != null ? "PRESENT" : "NULL"));
        System.out.println("EnvironmentController: " + (controller != null ? "PRESENT" : "NULL"));
        System.out.println("=== END DIAGNOSTIC ===");
    }
}