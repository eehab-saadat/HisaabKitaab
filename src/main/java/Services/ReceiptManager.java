package Services;

import Models.Bill;
import Models.Product;
import Services.utils.DateTimeManager;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ReceiptManager {
    public static String generateBill(Bill bill) {
        int width = 400, height = 600;
        BufferedImage receiptImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = receiptImage.createGraphics();
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.PLAIN, 16));
        g2d.drawString("HISAAB KITAAB POS", 120, 30);
        g2d.drawLine(10, 40, 390, 40);

        int y = 70;
        g2d.drawString("Date: " + DateTimeManager.getStringFromDate(DateTimeManager.getCurrentDate()), 20, y);
        g2d.drawString("Bill No: " + bill.getBillId(), 250, y);

        y += 40;
        g2d.drawLine(10, y, 390, y);
        y += 20;
        g2d.drawString("Item", 20, y);
        g2d.drawString("Qty", 200, y);
        g2d.drawString("Price", 300, y);
        y += 10;
        g2d.drawLine(10, y, 390, y);
        y += 20;

        for (Map.Entry<Product, Integer> entry : bill.getItems().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            g2d.drawString(product.getName(), 20, y);
            g2d.drawString(String.valueOf(quantity), 200, y);
            g2d.drawString(String.valueOf(product.getSellingPrice() * quantity), 300, y);
            y += 20;
        }

        y += 20;
        g2d.drawLine(10, y, 390, y);
        y += 20;

        g2d.drawString("Total:", 200, y);
        g2d.drawString(String.valueOf(bill.getTotal()), 300, y);
        y += 20;
        g2d.drawString("Tax:", 200, y);
        g2d.drawString(String.valueOf(bill.getTax()), 300, y);
        y += 20;
        g2d.drawString("Grand Total:", 200, y);
        g2d.drawString(String.valueOf(bill.getGrandTotal()), 300, y);

        g2d.dispose();

        try {
            File outputFile = new File("src/main/java/Storage/receipts/BillReceipt.png");
            ImageIO.write(receiptImage, "png", outputFile);
            return outputFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void printReceipt() {
        String filePath = "src/main/java/Storage/receipts/BillReceipt.png";
        try {
            // Load the image file
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("File not found: " + filePath);
                return;
            }

            PrinterJob printerJob = PrinterJob.getPrinterJob();
            printerJob.setPrintable((graphics, pageFormat, pageIndex) -> {
                if (pageIndex > 0) {
                    return Printable.NO_SUCH_PAGE;
                }

                try {
                    graphics.drawImage(ImageIO.read(file), 0, 0, null);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                return Printable.PAGE_EXISTS;
            });

            if (printerJob.printDialog()) {
                printerJob.print();
            }
        } catch (PrinterException e) {
            System.err.println("Error occurred while printing: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error loading or printing the file: " + e.getMessage());
        }
    }

    public static ImageIcon getImage() {
        try {
            return new ImageIcon(ImageIO.read(new File("src/main/java/Storage/receipts/BillReceipt.png")));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        Product product1 = new Product(1, "Fragrance Oil", "Fragrance", "Gulmohar Fragrances", "Gulmohar Fragrances", 2000, 2500);
        Product product2 = new Product(2, "Candle Set", "Candles", "Gulmohar Fragrances", "Gulmohar Fragrances",1500, 2000);
        Product product3 = new Product(3, "Tester Sample", "Fragrance", "Gulmohar Fragrances", "Gulmohar Fragrances", 300, 500);

        HashMap<Product, Integer> items = new HashMap<>();
        items.put(product1, 2);
        items.put(product2, 1);
        items.put(product3, 3);
        Bill bill = new Bill(1, 1, items);

        System.out.println(generateBill(bill));

        JFrame testFrame = new JFrame("Print Receipt Test");
        testFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        testFrame.setSize(400, 400);
        testFrame.setVisible(true);

        // add a centeralized button that is elegant to see
        JButton printButton = new JButton("Print Receipt");
        printButton.addActionListener(e -> printReceipt());
        testFrame.add(printButton, BorderLayout.CENTER);

        testFrame.revalidate();
    }
}