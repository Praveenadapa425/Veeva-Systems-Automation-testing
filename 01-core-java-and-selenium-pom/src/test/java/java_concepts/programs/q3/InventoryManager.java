
package java_concepts.programs.q3;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class InventoryManager {

    static String filepath = "./inventory.csv";

    // (a) Create file
    public void createFile() {

        File file = new File(filepath);

        if (file.exists()) {
            System.out.println("Inventory file already exists.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

            writer.write("id,name,quantity,price");
            writer.newLine();

            System.out.println("Inventory file created successfully.");

        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    // (b) Add item
    public boolean addItem(int id, String name, int quantity, double price) {

        List<String[]> items = loadAll();

        for (String[] item : items) {
            try {
                if (Integer.parseInt(item[0].trim()) == id) {
                    System.out.println("Item ID already exists.");
                    return false;
                }
            } catch (NumberFormatException e) {
                // Ignore records with invalid IDs.
            }
        }

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filepath, true))) {

            writer.newLine();
            writer.write(id + "," + name + "," + quantity + "," + price);

            System.out.println("Item added successfully.");
            return true;

        } catch (IOException e) {
            System.out.println("Error adding item: " + e.getMessage());
            return false;
        }
    }

    // (c) Load all items
    public List<String[]> loadAll() {

        List<String[]> items = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filepath))) {

            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {

                if (header) {
                    header = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    System.out.println("Warning: Malformed line: " + line);
                    continue;
                }

                items.add(data);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return items;
    }

    // Helper method to read all original lines
    private List<String> readLines() throws IOException {

        List<String> lines = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filepath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        return lines;
    }

    // Helper method to rewrite the file
    private void writeLines(List<String> lines) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filepath))) {

            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    // (d) Update quantity
    public boolean updateQuantity(int id, int newQuantity) {

        try {
            List<String> lines = readLines();
            List<String> updatedLines = new ArrayList<>();

            boolean found = false;

            for (int i = 0; i < lines.size(); i++) {

                String line = lines.get(i);

                if (i == 0 || line.trim().isEmpty()) {
                    updatedLines.add(line);
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    try {
                        if (Integer.parseInt(data[0].trim()) == id) {
                            data[2] = String.valueOf(newQuantity);
                            line = String.join(",", data);
                            found = true;
                        }
                    } catch (NumberFormatException e) {
                        // Preserve records with invalid IDs.
                    }
                }

                updatedLines.add(line);
            }

            if (!found) {
                System.out.println("Item ID not found.");
                return false;
            }

            writeLines(updatedLines);

            System.out.println("Quantity updated successfully.");
            return true;

        } catch (IOException e) {
            System.out.println("Error updating item: " + e.getMessage());
            return false;
        }
    }

    // (e) Delete item
    public boolean deleteItem(int id) {

        try {
            List<String> lines = readLines();
            List<String> updatedLines = new ArrayList<>();

            boolean found = false;

            for (int i = 0; i < lines.size(); i++) {

                String line = lines.get(i);

                if (i == 0) {
                    updatedLines.add(line);
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    try {
                        if (Integer.parseInt(data[0].trim()) == id) {
                            found = true;
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        // Preserve records with invalid IDs.
                    }
                }

                updatedLines.add(line);
            }

            if (!found) {
                System.out.println("Item ID not found.");
                return false;
            }

            writeLines(updatedLines);

            System.out.println("Item deleted successfully.");
            return true;

        } catch (IOException e) {
            System.out.println("Error deleting item: " + e.getMessage());
            return false;
        }
    }

    // (f) Backup file and make it read-only
    public void backup() {

        File source = new File(filepath);
        File backup = new File("./inventory.bak");

        try {
            // Allow replacement if an older backup is read-only.
            if (backup.exists()) {
                backup.setWritable(true);
            }

            Files.copy(
                    source.toPath(),
                    backup.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            boolean result = backup.setReadOnly();

            System.out.println("Backup created: " + result);

            System.out.println("\nOriginal file permissions:");
            System.out.println("Can read: " + source.canRead());
            System.out.println("Can write: " + source.canWrite());

            System.out.println("\nBackup file permissions:");
            System.out.println("Can read: " + backup.canRead());
            System.out.println("Can write: " + backup.canWrite());

            // Try appending to read-only backup.
            try (BufferedWriter writer =
                         new BufferedWriter(new FileWriter(backup, true))) {

                writer.newLine();
                writer.write("99,Test,1,100");

                System.out.println("Append succeeded.");

            } catch (IOException e) {
                System.out.println("Append failed: " + e.getMessage());
            }

        } catch (IOException e) {
            System.out.println("Backup error: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

        // Create
        manager.createFile();

        // Add items
        manager.addItem(1, "Keyboard", 25, 799.50);
        manager.addItem(2, "Mouse", 40, 499.00);
        manager.addItem(3, "Monitor", 10, 8500.00);

        // Read
        System.out.println("\n--- Inventory Records ---");

        List<String[]> items = manager.loadAll();

        for (String[] item : items) {
            System.out.println(Arrays.toString(item));
        }

        // Update
        System.out.println("\n--- Update Quantity ---");
        manager.updateQuantity(1, 50);

        // Delete
        System.out.println("\n--- Delete Item ---");
        manager.deleteItem(2);

        // Display final records
        System.out.println("\n--- Final Inventory ---");

        items = manager.loadAll();

        for (String[] item : items) {
            System.out.println(Arrays.toString(item));
        }

        // Backup
        System.out.println("\n--- Backup ---");
        manager.backup();
    }
}
