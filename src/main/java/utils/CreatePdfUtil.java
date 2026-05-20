package utils;

import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import entity.Transfer;
import org.telegram.telegrambots.meta.api.methods.send.SendDocument;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Message;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CreatePdfUtil {

    public static SendDocument createAndBuyPdf(Message message, Transfer transfer) {


        String resourcePath = Paths.get("src/main/resources", "reciept.pdf").toString();
        File file = new File(resourcePath);
        try {
            PdfWriter pdfWriter = new PdfWriter(new FileOutputStream(file));
            PdfDocument pdfDocument = new PdfDocument(pdfWriter);
            Document document = new Document(pdfDocument);

            document.add(new Paragraph("Bu pul o'tkazmaning cheki."));
            document.add(new Paragraph("Jo'natuvchining karta raqami : " + transfer.getFromCard()));
            document.add(new Paragraph("Qabul qilayotganni karta raqami : " + transfer.getToCard()));
            document.add(new Paragraph("Jo'natilgan mablag' : " + transfer.getAmount()));
            document.add(new Paragraph("Sana: " + transfer.getDate()));

            document.close();
            System.out.println("✅ PDF yaratildi: " + resourcePath);

            return sendPdf(message);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }


    private static void addTableRow(Table table, String label, String value, PdfFont font) {
        table.addCell(new Cell().add(new Paragraph(label).setFont(font).setFontSize(12)));
        table.addCell(new Cell().add(new Paragraph(value).setFont(font).setFontSize(12)));
    }

    public static SendDocument createPdfWithDesigne(Message message, Transfer transfer) {
        String filePath = "src/main/resources/payment_receipt.pdf";

        // PDF yozish uchun boshlash
        PdfWriter pdfWriter = null;
        try {
            pdfWriter = new PdfWriter(filePath);
        } catch (FileNotFoundException e) {
        }
        PdfDocument pdfDocument = new PdfDocument(pdfWriter);
        Document document = new Document(pdfDocument);

        // Font yaratish
        PdfFont boldFont = null;
        PdfFont regularFont = null;
        try {
            boldFont = PdfFontFactory.createFont("Helvetica-Bold");
            regularFont = PdfFontFactory.createFont("Helvetica");
        } catch (IOException e) {
        }

        // Sarlavha
        Paragraph title = new Paragraph("Pul O'tkazma Cheki")
                .setFont(boldFont)
                .setFontSize(24)
                .setFontColor(new DeviceRgb(0, 102, 204))
                .setTextAlignment(TextAlignment.CENTER);
        document.add(title);

        // Sanani qo'shish
        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        Paragraph datePara = new Paragraph("📅 Sana: " + dateTime)
                .setFont(regularFont)
                .setFontSize(12)
                .setTextAlignment(TextAlignment.RIGHT);
        document.add(datePara);

        // Bo'sh joy qo'shish
        document.add(new Paragraph("\n"));

        // Jadval yaratish
        float[] columnWidths = {4, 6}; // 2 ustunli jadval
        Table table = new Table(columnWidths);
        table.setWidth(UnitValue.createPercentValue(100)); // Jadval kengligini 100% qilish
        table.setBorder(new SolidBorder(new DeviceRgb(0, 102, 204), 2)); // Jadval chegarasi

        // Jadvalga ma'lumot qo'shish
        addTableRow(table, "👤 Yuboruvchi:", transfer.getFromCard(), boldFont);
        addTableRow(table, "🎯 Qabul qiluvchi:", transfer.getToCard(), boldFont);
        addTableRow(table, "💰 Pul miqdori:", transfer.getAmount() + " UZS", boldFont);
        addTableRow(table, "🆔 Tranzaksiya ID:", transfer.getId(), boldFont);

        document.add(table);

        // Pastga qo‘shimcha eslatma
        Paragraph footer = new Paragraph("✅ Pul muvaffaqiyatli o'tkazildi!")
                .setFont(boldFont)
                .setFontSize(14)
                .setFontColor(new DeviceRgb(34, 139, 34))
                .setTextAlignment(TextAlignment.CENTER)
                .setPaddingTop(20);
        document.add(footer);

        document.close();

        return sendPdf(message);
    }


    public static SendDocument sendPdf(Message message) {

        System.out.println("send Pdf");

        String resourcePAth = Paths.get("src/main/resources", "payment_receipt.pdf").toString();
        File file = new File(resourcePAth);

        SendDocument sendDocument = new SendDocument();
        sendDocument.setChatId(message.getChatId());
        sendDocument.setDocument(new InputFile(file));

        return sendDocument;
    }

}