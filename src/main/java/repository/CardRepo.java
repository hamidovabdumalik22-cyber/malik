package repository;

import entity.Card;
import entity.Transfer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class CardRepo {

    private final Path cardPath = Path.of("src/main/resources/cards.txt");

    public Optional<Card> getCardByPhone(String phone) {

        try {
            List<String> cardList = Files.readAllLines(cardPath);
            for (String s : cardList) {
                String[] split = s.split("#");
                if (split[1].equals(phone)) {
                    return Optional.of(new Card(split[0], split[1], split[2], Double.parseDouble(split[3])));
                }
            }
        } catch (IOException e) {
        }
        return Optional.empty();
    }

    public Optional<Card> getCardByNumber(String number) {

        try {
            List<String> cardList = Files.readAllLines(cardPath);
            for (String s : cardList) {
                String[] split = s.split("#");
                if (split[2].equals(number)) {
                    return Optional.of(new Card(split[0], split[1], split[2], Double.parseDouble(split[3])));
                }
            }
        } catch (IOException e) {
        }
        return Optional.empty();
    }


    public void saveTransfer(Transfer transfer) {
        try {
            List<String> cardList = Files.readAllLines(cardPath);
            for (int i = 0; i < cardList.size(); i++) {
                String[] split = cardList.get(i).split("#");
                if (split[2].equals(transfer.getFromCard())) {
                    double balance = Double.parseDouble(split[3]);
                    balance -= transfer.getAmount();
                    split[3] = String.valueOf(balance);
                    cardList.set(i, "%s#%s#%s#%s%n".formatted(split[0], split[1], split[2], split[3]));
                } else if (split[2].equals(transfer.getToCard())) {
                    double balance = Double.parseDouble(split[3]);
                    balance += transfer.getAmount();
                    split[3] = String.valueOf(balance);
                    cardList.set(i, "%s#%s#%s#%s%n".formatted(split[0], split[1], split[2], split[3]));
                }
            }

            StringBuilder builder = new StringBuilder();
            for (String s : cardList) {
                builder.append(s);
            }
            Files.writeString(cardPath, builder.toString());

        } catch (IOException e) {
        }
    }
}
