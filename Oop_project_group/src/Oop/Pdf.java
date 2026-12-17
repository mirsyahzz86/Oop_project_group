package Oop;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class Pdf {

    public void exportPdf(String fileName, Subscription[] arr, int count, double monthly, double yearly) {
        Document doc = new Document();
        try {
            PdfWriter.getInstance(doc, new FileOutputStream(fileName));
            doc.open();

            doc.add(new Paragraph("SubGuard Report"));
            doc.add(new Paragraph("Monthly: RM " + String.format("%.2f", monthly)));
            doc.add(new Paragraph("Yearly: RM " + String.format("%.2f", yearly)));
            doc.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(5);
            table.addCell("ID");
            table.addCell("Service");
            table.addCell("Cycle");
            table.addCell("Price (RM)");
            table.addCell("Status");

            for (int i = 0; i < count; i++) {
                Subscription s = arr[i];
                if (s != null && !s.deleted) {
                    table.addCell(String.valueOf(s.id));
                    table.addCell(s.name);
                    table.addCell(s.cycle);
                    table.addCell(String.format("%.2f", s.price));
                    table.addCell(s.status);
                }
            }

            doc.add(table);
            doc.close();
        } catch (Exception ex) {
            System.out.println("PDF error: " + ex.getMessage());
        }
    }
}