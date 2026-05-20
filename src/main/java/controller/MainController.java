package controller;

import entity.Card;
import entity.Profile;
import entity.Transfer;
import enums.Step;
import enums.TransferStep;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.User;
import service.CardService;
import service.ProfileService;
import utils.CreatePdfUtil;
import utils.InlineButtonUtil;
import utils.KeyboardButtonUtil;
import utils.ValidationUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MainController {

    private final ProfileService profileService = new ProfileService();
    private final CardService cardService = new CardService();

    private Map<Long, Profile> profileMap = new HashMap<>();
    private Map<Long, Transfer> transferMap = new HashMap<>();

    public Object textHandler(Message message) {
        Long chatId = message.getChatId(); // 12354
        String text = message.getText(); // "20"

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        if (text.equals("/start")) {
            Profile userById = profileService.getUserById(chatId);
            if (userById != null) {
                sendMessage.setText("Main Menu");
                sendMessage.setReplyMarkup(KeyboardButtonUtil.mainMenu());
                return sendMessage;
            }
            sendMessage.setText("Welcome to PayMe Bot! \n Ismingizni kiriting ");
            Profile profile = new Profile();
            profile.setStep(Step.NAME);
            profileMap.put(chatId, profile);
        } else if (profileMap.get(chatId) != null) {
            return registration(message);
        } else {
            return menuHandler(message);
        }

        return sendMessage;
    }

    /*public SendMessage callBackHandler(CallbackQuery callbackQuery, String data) {

        Long chatId = callbackQuery.getFrom().getId();
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        if ( data.equals("balance_callback") ) {
            Card cardByUserID = getCardByUserID(chatId);
            sendMessage.setText("Balance : " + cardByUserID.getBalance());
        } else if (data.startsWith("transfer")) {
            Transfer transfer = new Transfer();
            transfer.setId(UUID.randomUUID().toString());
            transfer.setStep(TransferStep.NUMBER);
            transferMap.put( chatId, transfer );
            sendMessage.setText("Karta raqam kiriting");
        }

        return sendMessage;
    }*/


    private Object registration(Message message) {
        Long chatId = message.getChatId();
        String text = message.getText();

        Profile profile = profileMap.get(chatId); // ( "Ali"   "AGE" )

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        if (profile.getStep().equals(Step.NAME)) {
            profile.setId(chatId);
            profile.setName(text);
            profile.setStep(Step.AGE);
            profileMap.put(chatId, profile);
            sendMessage.setText("Yoshingizni kiriting");
        } else if (profile.getStep().equals(Step.AGE)) {
            profile.setAge(Integer.parseInt(text));
            profile.setStep(Step.PHONE);
            profileMap.put(chatId, profile);
            sendMessage.setText("Telefon raqamingizni kiriting");
        } else if (profile.getStep().equals(Step.PHONE)) {
            if (ValidationUtil.validatePhoneNumber(text)) {
                sendMessage.setText("Telefon raqam yaroqsiz");
                return sendMessage;
            }
            profile.setPhone(text);
            profile.setStep(Step.CARD);
            profileMap.put(chatId, profile);
            sendMessage.setText("Carta raqamingizni kiriting");
        } else if (profile.getStep().equals(Step.CARD)) {
            if (ValidationUtil.checkCardNumber(text)) {
                try {
                    Files.writeString(ValidationUtil.userPath, profile.toString(), StandardOpenOption.APPEND);
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                sendMessage.setText("Carta topilmadi, qayta kiriting");
                return sendMessage;
            }
            profileMap.remove(chatId);
            sendMessage.setText("Success");
            sendMessage.setReplyMarkup(InlineButtonUtil.menu());
        }

        return sendMessage;
    }


    public Object menuHandler(Message message) {
        Long chatId = message.getChatId();
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        String text = message.getText(); // "balance"

        if (text.equals("balance")) {
            Card card = getCardByUserID(chatId);
            sendMessage.setText("Balance: " + card.getBalance());
        } else if (text.equals("transfer")) {
            Transfer transfer = new Transfer();
            transfer.setId(UUID.randomUUID().toString());
            transfer.setStep(TransferStep.NUMBER);
            transferMap.put(chatId, transfer);
            sendMessage.setText("Karta raqam kiriting");
        } else if (text.equals("payments")) {

        } else if (transferMap.get(chatId) != null) {
            return transfer(message);
        }


        return sendMessage;
    }

    private Object transfer(Message message) {
        Long chatId = message.getChatId();
        String text = message.getText();
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        Transfer transfer = transferMap.get(chatId);

        if (transfer.getStep().equals(TransferStep.NUMBER)) {
            if (cardService.getcardByPhone(text) == null) {
                sendMessage.setText("Karta raqam topilmadi, qayta kiriting");
                return sendMessage;
            }
            transfer.setToCard(text);
            transfer.setStep(TransferStep.AMOUNT);
            transfer.setFromCard(getCardByUserID(chatId).getNumber());
            transferMap.put(chatId, transfer);
            sendMessage.setText("summani kiriting");
        } else if (transfer.getStep().equals(TransferStep.AMOUNT)) {

            Card myCard = cardService.getcardByNumber(transfer.getFromCard());
            if (myCard.getBalance() < Double.parseDouble(text)) {
                sendMessage.setText("Balance yetarli emas, qayta kiriting");
                return sendMessage;
            }

            transfer.setAmount(Double.parseDouble(text));
            transfer.setDate(LocalDateTime.now());
            boolean res = cardService.transfer(transfer);
            if (res) {
                transferMap.remove(chatId);
                sendMessage.setText("Success");
                return CreatePdfUtil.createPdfWithDesigne(message, transfer);
            } else {
                sendMessage.setText("Failed");
            }
        }


        return sendMessage;
    }


    private Card getCardByUserID(Long chatId) {
        Profile user = profileService.getUserById(chatId);
        return cardService.getcardByPhone(user.getPhone());
    }


}