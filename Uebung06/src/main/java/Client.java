import java.io.*;
import java.util.Scanner;

public class Client {

    private static DataBase readStubFromFile(String fileName)
            throws FileNotFoundException, IOException,
            ClassNotFoundException {

        FileInputStream fis = new FileInputStream(fileName);
        ObjectInputStream in = new ObjectInputStream(fis);

        DataBase remoteObj = (DataBase) in.readObject();

        in.close();
        return remoteObj;
    }

    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {

        DataBase stub = readStubFromFile("stub.obj");

        boolean running = true;

        System.out.println("""
                ========================================
                         STÄDTE-DATENBANK
                ========================================
                Befehle:
                  getSize                   Anzahl anzeigen
                  getRecord <index>         Stadt suchen
                  addRecord <index> <city> Stadt speichern
                  getIndex <city>
                  tutorialTask              Führt die Tutorial Aufgabe aus
                  exit                      Client beenden

                Beispiel: getRecord 201
                ----------------------------------------
                """);

        String input;
        Scanner scanner = new Scanner(System.in);

        while (running) {

            System.out.println();
            System.out.print("> ");

            input = scanner.nextLine();

            if (input.isBlank()) {
                continue;
            }

            String[] commands = input.trim().split("\\s+", 3);

            switch (commands[0]) {

                case "getSize":
                    if (commands.length == 1) {
                        int size = stub.getSize();
                        System.out.println("The size is " + size);
                    }
                    break;

                case "addRecord":
                    if (commands.length == 3) {
                        int index;
                        try {
                            index = Integer.parseInt(commands[1]);
                            stub.addRecord(index, commands[2]);
                        } catch (NumberFormatException e) {
                            System.out.println("[ERROR] The index has to be a integer");
                        }
                    }
                    break;

                case "getRecord":
                    if (commands.length == 2) {
                        int index;
                        try {
                            index = Integer.parseInt(commands[1]);
                            String city = stub.getRecord(index);
                            System.out.println("Your city with the index " + index + " is " + city);
                        } catch (NumberFormatException e) {
                            System.out.println("[ERROR] The index has to be a integer");
                        }
                    }
                    break;

                case "tutorialTask":
                    if (commands.length == 1) {
                        Integer[] indexes = { 4101, 4102, 4103, 4104, 4105, 4106 };
                        String[] citys = { "Appen", "Ahrensburg", "Wedel", "Aumühle", "Seevetal", "Quickborn" };

                        int length = indexes.length;

                        for (int i = 0; i < length; i++) {
                            stub.addRecord(indexes[i], citys[i]);
                        }

                        System.out.println("The size is " + stub.getSize());

                        String cityA = stub.getRecord(4103);
                        System.out.println("Your city with the index " + 4103 + " is " + cityA);
                        String cityB = stub.getRecord(4107);
                        System.out.println("Your city with the index " + "4107" + " is " + cityB);
                    }
                    break;

                case "getIndex":
                    if (commands.length == 2) {

                        int[] indexes = stub.getIndex(commands[1]);

                        if (indexes.length != 0) {
                            System.out.println("Your city " + commands[1] + " runs under this indexes");
                            for (int index : indexes) {
                                System.out.println(index);
                            }
                        } else {
                            System.out.println("There are no indexes with your city");
                        }

                    }

                case "getRecordObj":
                    if (commands.length == 2) {
                        try {
                            int index = Integer.parseInt(commands[1]);
                            DBResult result = stub.getRecordObj(index);

                            if (result != null) {
                                System.out.println(
                                        "[INFO] Your city with the index " + index + " is " + result.getValue());
                            } else {
                                System.out.println("[INFO] There is no city with your index " + index);
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("[ERROR] The index has to be a integer");
                        }
                    }

                    break;

                case "exit":
                    running = false;
                    break;

                default:
                    System.out.println(
                            "[Fehler] Eingabefehler. Bitte auf die Eingabeform achten");
                    break;
            }
        }

        scanner.close();

    }

}
