import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler {

    private String fileName;

    public FileHandler(String fileName) {
        this.fileName = fileName;
    }

    // file না থাকলে নতুন বানায়
    public void createFileIfMissing() throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    // file-এর সব লাইন পড়ে ArrayList-এ দেয় (ফাঁকা লাইন বাদ)
    public ArrayList<String> readLines() throws IOException {
        createFileIfMissing();

        ArrayList<String> lines = new ArrayList<>();
        File file = new File(fileName);
        Scanner reader = new Scanner(file);

        while (reader.hasNextLine()) {
            String line = reader.nextLine().trim();
            if (!line.isEmpty()) {
                lines.add(line);
            }
        }
        reader.close();
        return lines;
    }

    // file-এর শেষে এক লাইন যোগ করে (true = পুরনো লেখা রেখে যোগ)
    public void addLine(String line) throws IOException {
        FileWriter writer = new FileWriter(fileName, true);
        writer.write(line + "\n");
        writer.close();
    }

    // পুরো file নতুন করে লেখে (পুরনো লেখা মুছে যায়)
    public void writeLines(ArrayList<String> lines) throws IOException {
        FileWriter writer = new FileWriter(fileName);
        for (String line : lines) {
            writer.write(line + "\n");
        }
        writer.close();
    }
}