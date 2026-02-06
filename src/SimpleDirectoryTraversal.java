import java.io.File;

public class SimpleDirectoryTraversal {
    public static void main(String[] args) {
        File directory = new File("src/file.txt");

        File[] fileList = directory.listFiles();

        if (fileList != null){
            for (File file : fileList){
                if (file.isFile())
                    System.out.println("File: "+ file.getName());
                else if (file.isDirectory())
                    System.out.println("Directory: "+ file.isDirectory());
            }
        } else
            System.out.println("The directory does not exist or is not accessible.");
    }
}
