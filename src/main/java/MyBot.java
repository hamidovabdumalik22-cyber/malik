import controller.MainController;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendDocument;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import utils.InlineButtonUtil;

import java.util.Random;

public class MyBot extends TelegramLongPollingBot {

    private final MainController mainController = new MainController();

    @Override
    public void onUpdateReceived(Update update) {

        if ( update.hasMessage() ) {

            Message message = update.getMessage();
            if ( message.hasText() ) {
                send( mainController.textHandler(message));
            } else if (message.hasContact()) {

            }

        } else if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();
            String data = callbackQuery.getData(); // "balance_callback"
            /*SendMessage sendMessage = mainController.callBackHandler(callbackQuery, data);
            send(sendMessage);*/
        }
    }



    /*public void testButtonUpdate( CallbackQuery callbackQuery ) {
        String data = callbackQuery.getData();
        if ( data.equals("test_callback") ) {
            EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
            editMessageReplyMarkup.setChatId(callbackQuery.getFrom().getId());
            editMessageReplyMarkup.setMessageId(callbackQuery.getMessage().getMessageId());

            String value = "Button One";
            if ( new Random().nextBoolean()) {
                value = "Button Two";
            }

            editMessageReplyMarkup.setReplyMarkup(InlineButtonUtil.test( value ));
            send( editMessageReplyMarkup );
        }
    }*/




    @Override
    public String getBotUsername() {
        return "t.me/G61_first_bot";
    }

    @Override
    public String getBotToken() {
        return "8702699620:AAFIKueiy7Fzs3yCIW_c3XnfozStrmgGwXw";
    }



    public void send( Object object ) {

        if ( object instanceof SendMessage sendMessage ) {
            try {
                execute(sendMessage);
            } catch (TelegramApiException e) {
            }
        } else if (object instanceof SendDocument sendDocument) {
            try {
                execute(sendDocument);
            } catch (TelegramApiException e) {
            }
        }else if (object instanceof EditMessageReplyMarkup sendDocument) {
            try {
                execute(sendDocument);
            } catch (TelegramApiException e) {
            }
        }

    }


}