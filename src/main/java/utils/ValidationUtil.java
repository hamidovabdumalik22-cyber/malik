package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class ValidationUtil {
    public static final Path userPath = Paths.get("src/main/resources/users.txt");
    public static final Path cardPath = Paths.get("src/main/resources/cards.txt");

    public static boolean validateId(Long id) {
        try {
            List<String> chatId = Files.readAllLines(userPath);
            for (String s : chatId) {
                String[] split = s.split("#");
                if (split[0].equals(id)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean validatePhoneNumber(String phoneNumber) {


        try {
            List<String> users = Files.readAllLines(userPath);
            for (String user : users) {
                String[] split = user.split("#");
                if (phoneNumber.equals(split[3])) {
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static boolean checkCardNumber(String cardNumber) {
        try {
            List<String> cards = Files.readAllLines(cardPath);
            for (String card : cards) {
                String[] split = card.split("#");
                if (cardNumber.equals(split[2])) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

}
