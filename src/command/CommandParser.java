package command;

import exception.InvalidCommandException;
import exception.InvalidTTLException;

public class CommandParser {

    public static Command parse(String input) {

        String[] tokens = input.trim().split("\\s+");
        Command cmd = new Command();

        try {
            cmd.type = CommandType.valueOf(tokens[0].toUpperCase());
        } catch (Exception e) {
            throw new InvalidCommandException("Invalid command");
        }

        if (cmd.type == CommandType.PUT) {

            if (tokens.length < 3)
                throw new InvalidCommandException("PUT needs key and value");

            cmd.key = Integer.parseInt(tokens[1]);
            cmd.rawValue = tokens[2];

            if (tokens.length == 4) {
                long ttl = Long.parseLong(tokens[3]);
                if (ttl <= 0)
                    throw new InvalidTTLException("TTL must be greater than 0");
                cmd.ttl = ttl;
            }
        }

        if (cmd.type == CommandType.GET || cmd.type == CommandType.DELETE) {
            cmd.key = Integer.parseInt(tokens[1]);
        }

        return cmd;
    }
}
