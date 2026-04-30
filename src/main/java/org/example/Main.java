package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        List<Transaction> Transactions = FileManager.getTransactions();
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("K   K  III  N   N   GGG\n" +
                    "K  K    I   NN  N  G\n" +
                    "KK      I   N N N  G  GG\n" +
                    "K  K    I   N  NN  G   G\n" +
                    "K   K  III  N   N   GGG\n" +
                    "\n" +
                    "      JJJJJ\n" +
                    "         J\n" +
                    "         J\n" +
                    "    J    J\n" +
                    "     JJJJ\n" +
                    "\n" +
                    "BBBB   AAAAA  N   N  K   K  '   III  N   N\n" +
                    "B   B  A   A  NN  N  K  K       I    NN  N\n" +
                    "BBBB   AAAAA  N N N  KK         I    N N N\n" +
                    "B   B  A   A  N  NN  K  K       I    N  NN\n" +
                    "BBBB   A   A  N   N  K   K     III   N   N\n" + " Home Screen\n" +
                    "▪ D) Add Deposit - deposit information\n" +
                    "▪ P) Make Payment (Debit) - debit information\n" +
                    "▪ L) Ledger - display the ledger screen\n" +
                    "▪ X) Exit - exit the application");
            String i = scanner.nextLine();
            i = i.toLowerCase();
            switch (i){
                case "d":
                    System.out.println("what is the Description for the deposit? (can be blank)");
                    String ii = scanner.nextLine();
                    String ii2 = "";
                    while (true) {
                        System.out.println("who is the deposit from?");
                        ii2 = scanner.nextLine();
                        if(ii2 == "" || ii2 == " "){
                            System.out.println("this must not be blank");
                        }
                        else {
                            break;
                        }
                    }
                    System.out.println("what is the ammount?");
                    while (true){
                        try{
                            String ii34 = scanner.nextLine();
                            double ii3 = Double.parseDouble(ii34);
                            if(ii3 > 0){
                                addTransaction(Transactions, ii, ii2, ii3);
                                break;
                            } else {
                                System.out.println("invalid (input must be positive) please try again");
                            }
                        } catch (Exception ex){
                            System.out.println("invalid input try again");
                        }
                    }
                    break;
                case "p":
                    System.out.println("what is the payment for?");
                    String iie = "";
                    while (true) {
                        iie = scanner.nextLine();
                        if(iie == "" || iie == " "){
                            System.out.println("this must not be blank");
                        }
                        else {
                            break;
                        }
                    }
                    String iie2 = "";

                    while (true) {
                        System.out.println("who is the vendor?");
                        iie2 = scanner.nextLine();
                        if(iie2 == "" || iie2 == " "){
                            System.out.println("this must not be blank");
                        }
                        else {
                            break;
                        }
                    }
                    System.out.println("what is the ammount?");
                    while (true){
                        try{
                            String iie34 = scanner.nextLine();
                            double iie3 = Double.parseDouble(iie34);
                            if(iie3 > 0){
                                addTransaction(Transactions, iie, iie2, -iie3);
                                break;
                            } else {
                                System.out.println("invalid (input must be positive) please try again");
                            }
                        } catch (Exception ex){
                            System.out.println("invalid input try again");
                        }
                    }
                    break;
                case "l":
                    boolean L = true;
                    while (L) {

                        System.out.println("Ledger\n" +
                                "o A) All - Display all entries\n" +
                                "o D) Deposits - (Display only deposits into the account)\n" +
                                "o P) Payments - (Display only payments)\n" +
                                "o R) Reports - (A new screen that allows the user to run pre-defined reports)\n" +
                                "o X) to exit ledger");
                        String i2 = scanner.nextLine();
                        i2 = i2.toLowerCase();
                        switch (i2) {
                            case "a":
                                listTransactions(Transactions);
                                System.out.println("\n press anything to return home");
                                String i123456 = scanner.nextLine();
                                break;
                            case "d":
                                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                                for (Transaction p : Transactions) {
                                    if (p.getAmount() > 0) {
                                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                                    }
                                }
                                break;
                            case "p":
                                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                                for (Transaction p : Transactions) {
                                    if (p.getAmount() < 0) {
                                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                                    }
                                }
                                break;
                            case "r":
                                boolean Report = true;
                                while (Report) {
                                    System.out.println("Reports\n" +
                                            "choose a number to run a report\n" +
                                            "▪ 1) Month To Date\n" +
                                            "▪ 2) Previous Month\n" +
                                            "▪ 3) Year To Date\n" +
                                            "▪ 4) Previous Year\n" +
                                            "▪ 5) Search by Vendor\n" +
                                            "▪ 6) Custom search\n" +
                                            "▪ X) Back - go back to the Ledger page");
                                    String i234 = scanner.nextLine();
                                    i234 = i234.toLowerCase();
                                    switch (i234){
                                        case "1":
                                            System.out.println("enter a year");
                                            String year = "0000";
                                            boolean fish1 = true;
                                            while (fish1) {
                                                year = scanner.nextLine();
                                                try {
                                                    int year4 = Integer.parseInt(year);
                                                } catch (Exception ex){
                                                    System.out.println("year must be a number");
                                                }
                                                int year4 = Integer.parseInt(year);
                                                if (year4 > 1000 && year4 < 9999){
                                                    fish1 = false;
                                                }
                                                System.out.println("year must be between 1000 and 9999");
                                            }
                                            System.out.println("enter a month from 1-12");
                                            String month = "1";
                                            while (true){
                                                month = scanner.nextLine();
                                                int month2 = Integer.parseInt(month);
                                                if(month2 > 0 && month2 < 13){
                                                    if (month2 > 0 && month2 < 10){
                                                        month = "0" + month;
                                                    }
                                                    break;
                                                }
                                                else {
                                                    System.out.println("please enter a valid month");
                                                }
                                            }

                                            String dDate = year +"-" + month + "-01";
                                            LocalDate Date1x = LocalDate.parse(dDate, dateFormatter);
                                            Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                                            for (Transaction p : Transactions) {
                                                if (p.getDate().isAfter(Date1x)) {
                                                    System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                                            p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                                                }
                                            }

                                            break;
                                        case "2":
                                            LocalDate today = LocalDate.now();
                                            LocalDate oneMonthAgo2 = today.minusMonths(2);
                                            LocalDate oneMonthAgo = today.minusMonths(2).withDayOfMonth(oneMonthAgo2.lengthOfMonth());
                                            Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                                            for (Transaction p : Transactions) {
                                                if (p.getDate().isAfter(oneMonthAgo) && p.getDate().isBefore(LocalDate.now().withDayOfMonth(1))) {
                                                    System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                                            p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                                                }
                                            }

                                            break;
                                        case "3":
                                            System.out.println("enter a year");
                                            String year2 = "0000";
                                            boolean fish = true;
                                            while (fish) {
                                                year2 = scanner.nextLine();
                                                try {
                                                    int year3 = Integer.parseInt(year2);
                                                } catch (Exception ex){
                                                    System.out.println("year must be a number");
                                                }
                                                int year3 = Integer.parseInt(year2);
                                                if (year3 > 1000 && year3 < 9999){
                                                    fish = false;
                                                }
                                                System.out.println("year must be between 1000 and 9999");
                                            }
                                            String tDate = year2 +"-01-01";
                                            LocalDate Date1y = LocalDate.parse(tDate, dateFormatter);
                                            Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                                            for (Transaction p : Transactions) {
                                                if (p.getDate().isAfter(Date1y)) {
                                                    System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                                            p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                                                }
                                            }

                                            break;
                                        case "4":
                                            LocalDate today2 = LocalDate.now();
                                            LocalDate oneYearAgo = today2.minusYears(2).withMonth(12).withDayOfMonth(31);
                                            Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                                            for (Transaction p : Transactions) {
                                                if (p.getDate().isAfter(oneYearAgo) && p.getDate().isBefore(LocalDate.now().withMonth(1).withDayOfMonth(1))) {
                                                    System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                                            p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                                                }
                                            }

                                            break;
                                        case "5":
                                            System.out.println("enter name of vendor");
                                            String w = scanner.nextLine();
                                            Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                                            for (Transaction p : Transactions) {
                                                if (p.getVendor().equalsIgnoreCase(w)) {
                                                    System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                                            p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                                                }
                                            }

                                            break;
                                        case "6":
                                            CustomSearch1();
                                            break;
                                        case "x":
                                            Report = false;

                                            break;
                                        default:
                                            System.out.println("invalid input try again");
                                            break;
                                    }
                                }
                                break;
                            case "x":
                                L = false;
                                break;
                            default:
                                System.out.println("invalid input try again");
                                break;

                        }
                    }
                    break;
                case "x":
                    System.exit(130);
                default:
                    System.out.println("Invalid input");
                    break;
            }




        }


    }
    public static void listTransactions(List<Transaction> Transactions) {
        Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
        for(Transaction p: Transactions){
            System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                    p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
        }
    }
    public static void addTransaction(List<Transaction> Transactions, String iiw, String iiw2, double iiw3) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String formattedDate = LocalDate.now().format(dateFormatter);
        String formattedTime = LocalTime.now().format(timeFormatter);
        LocalDate parsedDate = LocalDate.parse(formattedDate, dateFormatter);
        LocalTime parsedTime = LocalTime.parse(formattedTime, timeFormatter);
        Transaction newTransaction = new Transaction(parsedDate, parsedTime, iiw, iiw2, iiw3);
        Transactions.add(newTransaction);
        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %.2f" + "\n",
                newTransaction.getDate(), newTransaction.getTime(), newTransaction.getDescription(), newTransaction.getVendor(), newTransaction.getAmount());
        try{
            FileWriter fileWriter = new FileWriter("src/main/resources/transactions.csv", true);

            fileWriter.write(String.format("\n" + "%s|%s|%s|%s|%.2f",
                    newTransaction.getDate(), newTransaction.getTime(), newTransaction.getDescription(), newTransaction.getVendor(), newTransaction.getAmount()));

            fileWriter.close();
        }
        catch(IOException ex){
            System.out.println("Error writing to file.");
        }
    }
    public static void CustomSearch1() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        List<Transaction> Transactions = FileManager.getTransactions();
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("enter x to use time frame search. \n" +
                    "or type anything else to skip");
            String mInput = scanner.nextLine();
            mInput = mInput.toLowerCase();
            String dateString1 = "1000-01-01";
            String dateString2 = "9025-04-28";

            if (mInput.equalsIgnoreCase("x")) {
                System.out.println("enter start date in this format:\n" +
                        "yyyy-mm-dd");
                System.out.println("WARNING if u use an in correct format an error may occur");
                dateString1 = scanner.nextLine();
                System.out.println("enter end date in this format:\n" +
                        "yyyy-mm-dd");
                System.out.println("WARNING if u use an in correct format an error may occur");
                dateString2 = scanner.nextLine();

            }
            LocalDate Date1 = LocalDate.parse(dateString1, dateFormatter);
            LocalDate Date2 = LocalDate.parse(dateString2, dateFormatter);
            System.out.println("do you also want to filter by description? press x to skip");
            String usInput = scanner.nextLine();
            usInput = usInput.toLowerCase();
            String usInput2 = "";
            if (!usInput.equalsIgnoreCase("x")) {
                System.out.println("type the description you are looking for");
                usInput2 = scanner.nextLine();
            }
            System.out.println("do you also want to filter by vendor?? press x to skip");
            String us2Input = scanner.nextLine();
            String us2Input2 = "";
            if (!usInput.equalsIgnoreCase("x")) {
                System.out.println("type the vendor you are looking for");
                us2Input2 = scanner.nextLine();
            }
            System.out.println("do you also want to filter by amount? press x to skip, press anything else to continue");
            String us3Input = scanner.nextLine();
            double us3Input3 = 0;
            double us4Input3 = 0;
            if (!us3Input.equalsIgnoreCase("x")) {
                System.out.println("type the bottom amount of the range you are looking for");
                String us3Input2 = scanner.nextLine();
                try {
                    us3Input3 = Double.parseDouble(us3Input2);
                } catch (Exception ex) {
                    System.out.println("error must be a number");
                }
                us3Input3 = Double.parseDouble(us3Input2);
                boolean dog = true;
                while (dog) {
                    System.out.println("type the top amount of the range you are looking for");
                    String us4Input2 = scanner.nextLine();
                    us4Input3 = Double.parseDouble(us4Input2);
                    if (us4Input3 >= us3Input3) {
                        dog = false;
                    }
                    System.out.println("top amount cant be lower than bottom amount");
                }
            }
            if (!mInput.equalsIgnoreCase("x") && usInput.equalsIgnoreCase("x")
                    && us2Input.equalsIgnoreCase("x") && us3Input.equalsIgnoreCase("x")) {
                System.out.println("none of them has been selected.");
            } else if (usInput.equalsIgnoreCase("x") && us2Input.equalsIgnoreCase("x") && us3Input.equalsIgnoreCase("x")) {
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2)) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            } else if (us2Input.equalsIgnoreCase("x") && us3Input.equalsIgnoreCase("x")) {
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2) && p.getDescription().equalsIgnoreCase(usInput2)) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            } else if (usInput.equalsIgnoreCase("x") && us3Input.equalsIgnoreCase("x")) {
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2) && p.getVendor().equalsIgnoreCase(us2Input2)) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            } else if (usInput.equalsIgnoreCase("x") && us2Input.equalsIgnoreCase("x")) {
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2) && p.getAmount() > us3Input3 && p.getAmount() < us4Input3) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            } else if (usInput.equalsIgnoreCase("x")) {
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2) && p.getAmount() > us3Input3 && p.getAmount() < us4Input3
                            && p.getVendor().equalsIgnoreCase(us2Input2)) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            } else if (us2Input.equalsIgnoreCase("x")) {
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2) && p.getAmount() > us3Input3 && p.getAmount() < us4Input3
                            && p.getDescription().equalsIgnoreCase(usInput2)) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            } else if (us3Input.equalsIgnoreCase("x")) {
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2) && p.getDescription().equalsIgnoreCase(usInput2)
                            && p.getVendor().equalsIgnoreCase(us2Input2)) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            } else{
                Transactions.sort(Comparator.comparing(Transaction::getDate).thenComparing(Transaction::getTime).reversed());
                for (Transaction p : Transactions) {
                    if (p.getDate().isAfter(Date1) && p.getDate().isBefore(Date2) && p.getDescription().equalsIgnoreCase(usInput2)
                            && p.getVendor().equalsIgnoreCase(us2Input2) && p.getAmount() > us3Input3 && p.getAmount() < us4Input3) {
                        System.out.printf("date: %s  time: %s  Description: %s Vendor: %s, Amount: %g" + "\n",
                                p.getDate(), p.getTime(), p.getDescription(), p.getVendor(), p.getAmount());
                    }
                }
            }
        } catch(Exception ex){
            System.out.println("error invalid. please only use numbers next time");
        }

    }

}