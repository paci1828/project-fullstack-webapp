package com.subscriptionflow.backend.service;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.subscriptionflow.backend.entity.Invoice;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class PdfService {

    public byte[] generateInvoicePdf(Invoice invoice) throws DocumentException, IOException {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        PdfWriter.getInstance(document, out);
        document.open();

        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
        fontHeader.setSize(18);

        Font fontBody = FontFactory.getFont(FontFactory.HELVETICA);
        fontBody.setSize(12);

        Paragraph title = new Paragraph("INVOICE", fontHeader);
        title.setAlignment(Paragraph.ALIGN_CENTER);
        document.add(title);

        document.add(new Paragraph("\n"));

        document.add(new Paragraph("Organization: " + invoice.getOrganization().getName(), fontBody));
        document.add(new Paragraph("To: " + invoice.getClient().getName(), fontBody));
        document.add(new Paragraph("Email: " + invoice.getClient().getEmail(), fontBody));
        document.add(new Paragraph("VAT: " + invoice.getClient().getVatNumber(), fontBody));

        document.add(new Paragraph("\n---------------------------------------------------------------\n"));

        document.add(new Paragraph("Invoice ID: " + invoice.getId(), fontBody));
        document.add(new Paragraph("Date: " + invoice.getIssueDate(), fontBody));
        document.add(new Paragraph("Amount: " + invoice.getAmount() + " "
                + (invoice.getCurrency() != null ? invoice.getCurrency() : "USD"), fontBody));
        document.add(new Paragraph("Status: " + invoice.getStatus(), fontBody));

        document.close();
        return out.toByteArray();
    }
}
