package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    public static List<Transaction> getTransactions() {

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        try {
            FileReader file = new FileReader("src/main/resources/transactions.csv");
            BufferedReader reader = new BufferedReader(file);


            List<Transaction> transactionList = new ArrayList<>();
            String input;
            while ((input = reader.readLine()) != null) {
                String[] csvRow = input.split("\\|");
                LocalDate transactDate = LocalDate.parse(csvRow[0], dateFormatter);
                LocalTime transactTime = LocalTime.parse(csvRow[1], timeFormatter);
                String description = csvRow[2];
                String vendor = csvRow[3];
                double amount = Double.parseDouble(csvRow[4]);

                Transaction newTransaction = new Transaction(transactDate, transactTime, description, vendor, amount);
                transactionList.add(newTransaction);

            }
            reader.close();
            return transactionList;
        } catch (IOException ex) {
            System.out.println("There was a problem with the file");

        }
        return new ArrayList<>();
    }
    public static void  writeTransaction(Transaction p){
        try{
            FileWriter fileWriter = new FileWriter("src/main/resources/transactions.csv", true);

            fileWriter.write(String.format("\n" + "%s|%s|%s|%s|%g",
                    p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount()));

            fileWriter.close();
        }
        catch(IOException ex){
            System.out.println("Error writing to file.");
        }
    }

}
