package SerializationAndDeserialization;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        Player gameMaster13 = new Player(7,
                "GameMaster13", 2120);
        //-------> Serialization
        try (ObjectOutputStream objectOutputStream = new
                ObjectOutputStream(new FileOutputStream("player.ser"))) {
            objectOutputStream.writeObject(gameMaster13);
            System.out.println("Player object serialized and saved to player.ser!");

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        //-------> Deserialization

        Player restoredPlayer = null;
        try (ObjectInputStream objectInputStream = new
                ObjectInputStream(new FileInputStream("player.ser"));
        ) {
            Object restoredObject = objectInputStream.readObject();
            restoredPlayer = (Player) restoredObject;

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found. " + e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
