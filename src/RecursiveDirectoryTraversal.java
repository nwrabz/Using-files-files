import java.io.File;
import java.io.IOException;
import java.util.stream.Stream;
import java.nio.file.*;


public class RecursiveDirectoryTraversal {
    public static void main(String[] args) {
        try(Stream<Path> paths = Files.walk(Paths.get("user_data"))){
            paths.filter(Files::isRegularFile).forEach(System.out::println);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
