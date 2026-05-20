package service;

import entity.Card;
import entity.Transfer;
import repository.CardRepo;

import java.util.Optional;

public class CardService {
    private final CardRepo cardRepo = new CardRepo();

    public Card getcardByPhone(String phone) {
        Optional<Card> optional = cardRepo.getCardByPhone(phone);
        return optional.orElse(null);
    }

    public Card getcardByNumber(String number) {
        Optional<Card> optional = cardRepo.getCardByNumber(number);
        return optional.orElse(null);
    }

    public boolean transfer(Transfer transfer) {
        cardRepo.saveTransfer(transfer);
        return true;
    }

}
