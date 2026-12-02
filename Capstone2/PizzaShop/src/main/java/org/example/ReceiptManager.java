package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {
    private static final String ReceiptsFolder = "receipts";

    public void SaveReceipt(Order CustomerOrder) {
        File Folder = new File(ReceiptsFolder);
        if (!Folder.exists()) {
            Folder.mkdirs();
        }

        File ReceiptFile = new File(Folder, BuildFileName(CustomerOrder));
        try (FileWriter Writer = new FileWriter(ReceiptFile)) {
            Writer.write(CustomerOrder.GetOrderDetails());
            System.out.println("Receipt saved: " + ReceiptFile.getPath());
        } catch (IOException Ex) {
            System.out.println("Could not save the receipt: " + Ex.getMessage());
        }
    }

    // Example: 20230329-121523.txt
    private String BuildFileName(Order CustomerOrder) {
        return CustomerOrder.GetOrderDateTime()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
    }
}
