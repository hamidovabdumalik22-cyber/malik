package utils;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class KeyboardButtonUtil {

    public static ReplyKeyboardMarkup shareContact() {
        KeyboardButton keyboardButton = new KeyboardButton("Kontaktni yuborish");
        keyboardButton.setRequestContact(true);

        List<KeyboardRow> keyboard = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        row.add(keyboardButton);
        keyboard.add(row);

        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup();
        keyboardMarkup.setKeyboard(keyboard);
        keyboardMarkup.setResizeKeyboard(true);

        return keyboardMarkup;
    }

    public static ReplyKeyboardMarkup shareLocation() {
        KeyboardButton keyboardButton = new KeyboardButton("Joylashuvni yuborish");
        keyboardButton.setRequestLocation(true);

        List<KeyboardRow> keyboard = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        row.add(keyboardButton);
        keyboard.add(row);

        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup();
        keyboardMarkup.setKeyboard(keyboard);
        keyboardMarkup.setResizeKeyboard(true);

        return keyboardMarkup;
    }


    public static ReplyKeyboardMarkup authMenu() {

        KeyboardRow row1 = new KeyboardRow();
        row1.add(new KeyboardButton("Kirish"));
        row1.add(new KeyboardButton("Ro'yxatdan o'tish"));

        List<KeyboardRow> keyboard = new ArrayList<>();
        keyboard.add(row1);

        return createMarkup(keyboard);
    }


    public static ReplyKeyboardMarkup cancel() {
        KeyboardRow row = new KeyboardRow();
        row.add(new KeyboardButton("cancel"));

        List<KeyboardRow> keyboard = new ArrayList<>();
        keyboard.add(row);

        return createMarkup(keyboard);
    }

    private static ReplyKeyboardMarkup createMarkup(List<KeyboardRow> keyboard) {
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setKeyboard(keyboard);
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setOneTimeKeyboard(false);
        replyKeyboardMarkup.setSelective(true);
        return replyKeyboardMarkup;
    }


    public static ReplyKeyboardMarkup mainMenu() {

        KeyboardRow row1 = new KeyboardRow();
        row1.add(new KeyboardButton("cards"));
        row1.add(new KeyboardButton("balance"));

        KeyboardRow row2 = new KeyboardRow();
        row2.add(new KeyboardButton("transfer"));
        row2.add(new KeyboardButton("payments"));

        KeyboardRow row3 = new KeyboardRow();
        row3.add(new KeyboardButton("service"));
        row3.add(new KeyboardButton("monitoring"));

        KeyboardRow row4 = new KeyboardRow();
        row4.add(new KeyboardButton("invoices"));

        KeyboardRow row5 = new KeyboardRow();
        row5.add(new KeyboardButton("aboutBot"));

        List<KeyboardRow> keyboard = new ArrayList<>();
        keyboard.add(row1);
        keyboard.add(row2);
        keyboard.add(row3);
        keyboard.add(row4);
        keyboard.add(row5);

        return createMarkup(keyboard);
    }


}
