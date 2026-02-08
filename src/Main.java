import command.Command;
import command.CommandParser;
import db.InMemoryDatabase;
import db.TTLScanner;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Database create
        InMemoryDatabase<String> db = new InMemoryDatabase<>();

        // TTL cleaner thread start
        Thread cleaner = new Thread(new TTLScanner(db));
        cleaner.setDaemon(true);
        cleaner.start();

        // Input lene ke liye
        Scanner sc = new Scanner(System.in);

        System.out.println("In-Memory DB started. Enter commands:");

        // Infinite loop for commands
        while (true) {
            try {
                String input = sc.nextLine();

                Command cmd = CommandParser.parse(input);

                switch (cmd.type) {

                    case PUT ->
                            db.put(cmd.key, cmd.rawValue, cmd.ttl);

                    case GET ->
                            System.out.println(db.get(cmd.key));

                    case DELETE ->
                            db.delete(cmd.key);

                    case STOP ->
                            db.stop();

                    case START ->
                            db.start();

                    case EXIT ->
                            System.exit(0);
                }

            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
