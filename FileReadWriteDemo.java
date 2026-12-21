import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReadWriteDemo {
    public static void main(String[] args) throws IOException {
        Path tempFile = Files.createTempFile("java-demo-", ".txt");
        try {
            String content = "Line 1: Java NIO Files API\nLine 2: Clean and concise file I/O\n";
            Files.writeString(tempFile, content, StandardCharsets.UTF_8);

            String readBack = Files.readString(tempFile, StandardCharsets.UTF_8);
            System.out.println("Read from " + tempFile.getFileName() + ":");
            System.out.print(readBack);
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
