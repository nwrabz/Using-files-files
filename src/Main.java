import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File file = new File("src/file.txt");

        try (FileInputStream inputStream = new FileInputStream(file)) {
            byte[] byteContent = inputStream.readAllBytes();
            for (byte each : byteContent)
                System.out.println((char) each);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try (FileOutputStream outputStream = new FileOutputStream(file)) {
            String content = "Hello mark sap, and nice to have you.";
            byte[] content2Byte = content.getBytes();
            outputStream.write(content2Byte);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        //--------> Using buffer and good for text or character
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int character;
            while ((character = reader.read()) != -1)
                System.out.println((char) character);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("This is crazy, man");
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        //-------> Turning the charter stream into bytes and vise vasa
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream("files.txt")))) {
            writer.write("Writing text into bytes");
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream
                        (file), StandardCharsets.UTF_16))) {
            int character;
            while ((character = reader.read()) != -1)
                System.out.print((char) character);

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        Scanner input = new Scanner(System.in);
        System.out.println("Enter age, sex and name.");
        String name = input.nextLine();
        int age = input.nextInt();
        String sex = input.nextLine();
        Person person = new Person(name, age, sex);

        try (DataOutputStream outputStream = new DataOutputStream(
                new FileOutputStream("src/ourFile.txt"))) {
            outputStream.writeUTF(name);
            outputStream.writeInt(age);
            outputStream.writeUTF(sex);

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //------> Reading it from the file
        try (DataInputStream inputStream = new DataInputStream(
                new FileInputStream(file))) {
            byte[] buffer = new byte[(int) file.length()];
            inputStream.readFully(buffer);
            String content = new String(buffer);
            System.out.println(content);

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try (DataInputStream inputStream = new DataInputStream(
                new FileInputStream(file))) {
            String content = "Musing";
            byte[] toByte = content.getBytes();
            inputStream.readFully(toByte);

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}