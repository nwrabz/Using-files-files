import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class DirectoryRenameNIO {
    public static void main(String[] args) {
        Path sourceDirectory = Paths.get("user_data/jo_grey");
        Path targetDirectory = Paths.get("user_data/john_smith");

        try {
            if (Files.exists(sourceDirectory)) {
                Files.move(sourceDirectory, targetDirectory,
                        StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Directory renamed successfully: "+ targetDirectory);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
