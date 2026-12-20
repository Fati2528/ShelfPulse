import java.util.Scanner;

void main() {

    // BOOKSTORE DATA

    String[] items = {
        "Atomic Habits",
        "The Alchemist",
        "Ikigai",
        "Rich Dad Poor Dad",
        "The Psychology of Money",
        "Deep Work"
    };

    int[] prices = {300, 250, 200, 350, 280, 320};

    int[] stock = {20, 15, 25, 18, 12, 10};

    int[] startStock = stock.clone();

    int[] sold = {0, 0, 0, 0, 0, 0};

    int[] revenue = {0, 0, 0, 0, 0, 0};

    // BILL BOOK CAN STORE 50 BILLS

    int[] bills = new int[50];

    int billCount = 0;

    Scanner sc = new Scanner(System.in);

    int choice;

    IO.println("WELCOME TO SHELFPULSE BOOKSTORE");

    // MAIN MENU LOOP

    while (true) {

        displayMenu();

        choice = readNumber(sc, "Enter your choice: ", 1, 9);

        switch (choice) {

            case 1:
                displayStock(items, prices, stock);
                break;

            case 2:
                billCount = sellItem(items, prices, stock,
                        sold, revenue, bills, billCount, sc);
                break;

            case 3:
                restockItem(items, stock, sc);
                break;

            case 4:
                searchItem(items, prices, stock, sc);
                break;

            case 5:
                lowStockAlert(items, stock);
                break;

            case 6:
                displayReport(items, sold, revenue);
                break;

            case 7:
                displayRanking(items, revenue);
                displayBillBook(bills, billCount);
                break;

            case 8:
                slowMoverFinder(items, prices, startStock, sold);
                break;

            case 9:
                int total = 0;

                for (int i = 0; i < revenue.length; i++) {
                    total = total + revenue[i];
                }

                IO.println("Bookstore closed.");
                IO.println("Total revenue: Rs. " + total);
                return;
        }
    }
}


// 1. DISPLAY MENU

void displayMenu() {

    IO.println("\n===== SHELFPULSE BOOKSTORE =====");

    IO.println("1. View Stock");
    IO.println("2. Sell Book");
    IO.println("3. Restock Book");
    IO.println("4. Search Book");
    IO.println("5. Low Stock Alert");
    IO.println("6. Sales Report");
    IO.println("7. Revenue Ranking and Bill Book");
    IO.println("8. Slow-Mover Finder");
    IO.println("9. Exit");
}


// 2. READ NUMBER WITH VALIDATION

int readNumber(Scanner sc, String message, int min, int max) {

    IO.println(message);

    int number = sc.nextInt();

    while (number < min || number > max) {

        IO.println("Invalid. Enter a number from "
                   + min + " to " + max + ".");

        number = sc.nextInt();
    }

    return number;
}


// 3. DISPLAY STOCK

void displayStock(String[] items, int[] prices, int[] stock) {

    IO.println("\n----- BOOKSTORE STOCK -----");

    for (int i = 0; i < items.length; i++) {

        IO.println((i + 1) + ". " + items[i]
                + " | Price: Rs. " + prices[i]
                + " | Stock: " + stock[i]);
    }
}


// 4. CALCULATE BILL

int calculateBill(int price, int quantity) {

    int total = price * quantity;

    if (total >= 200) {

        IO.println("10% discount applied.");

        total = total * 90 / 100;
    }

    return total;
}


// 5. SELL BOOK

int sellItem(String[] items, int[] prices, int[] stock,
             int[] sold, int[] revenue, int[] bills,
             int billCount, Scanner sc) {

    IO.println("\n----- SELL BOOK -----");

    if (billCount == bills.length) {
        IO.println("Bill book is full. Cannot record another sale.");
        return billCount;
    }

    displayStock(items, prices, stock);

    int number = readNumber(sc, "Enter book number: ",
                            1, items.length);

    int index = number - 1;

    if (stock[index] == 0) {

        IO.println("OUT OF STOCK!");

        return billCount;
    }

    IO.println("Available copies: " + stock[index]);

    int quantity = readNumber(sc, "Enter quantity: ",
                              1, stock[index]);

    int bill = calculateBill(prices[index], quantity);

    stock[index] = stock[index] - quantity;

    sold[index] = sold[index] + quantity;

    revenue[index] = revenue[index] + bill;

    bills[billCount] = bill;

    billCount++;

    IO.println("Book sold: " + items[index]);

    IO.println("Quantity sold: " + quantity);

    IO.println("Final bill: Rs. " + bill);

    IO.println("Remaining stock: " + stock[index]);

    return billCount;
}


// 6. RESTOCK BOOK

void restockItem(String[] items, int[] stock, Scanner sc) {

    IO.println("\n----- RESTOCK BOOK -----");

    for (int i = 0; i < items.length; i++) {

        IO.println((i + 1) + ". " + items[i]
                   + " | Stock: " + stock[i]);
    }

    int number = readNumber(sc, "Enter book number: ",
                            1, items.length);

    int index = number - 1;

    int quantity = readNumber(sc, "Enter quantity to add (1-100): ",
                              1, 100);

    stock[index] = stock[index] + quantity;

    IO.println("Stock updated successfully.");

    IO.println(items[index] + " now has "
               + stock[index] + " copies.");
}


// 7. FIND BOOK BY NAME

int findItem(String[] items, String name) {

    for (int i = 0; i < items.length; i++) {

        if (items[i].equalsIgnoreCase(name.trim())) {

            return i;
        }
    }

    return -1;
}


// 8. SEARCH BOOK

void searchItem(String[] items, int[] prices,
                int[] stock, Scanner sc) {

    IO.println("\n----- SEARCH BOOK -----");

    sc.nextLine();

    IO.println("Enter book name:");

    String name = sc.nextLine();

    int index = findItem(items, name);

    if (index == -1) {

        IO.println("Book not found.");

    } else {

        IO.println("Book found: " + items[index]);

        IO.println("Price: Rs. " + prices[index]);

        IO.println("Available stock: " + stock[index]);
    }
}


// 9. LOW STOCK ALERT

void lowStockAlert(String[] items, int[] stock) {

    IO.println("\n----- LOW STOCK ALERT -----");

    int count = 0;

    for (int i = 0; i < items.length; i++) {

        if (stock[i] < 10) {

            if (stock[i] == 0) {

                IO.println(items[i] + ": OUT OF STOCK");

            } else {

                IO.println(items[i] + ": LOW, "
                           + stock[i] + " left");
            }

            count++;
        }
    }

    if (count == 0) {

        IO.println("No items need attention.");

    } else {

        IO.println("Items needing attention: " + count);
    }
}


// 10. FIND INDEX OF HIGHEST VALUE

int indexOfMax(int[] data) {

    int maxIndex = 0;

    for (int i = 1; i < data.length; i++) {

        if (data[i] > data[maxIndex]) {

            maxIndex = i;
        }
    }

    return maxIndex;
}


// 11. SALES REPORT

void displayReport(String[] items, int[] sold, int[] revenue) {

    IO.println("\n----- SALES REPORT -----");

    int totalUnits = 0;

    int totalRevenue = 0;

    for (int i = 0; i < items.length; i++) {

        totalUnits = totalUnits + sold[i];

        totalRevenue = totalRevenue + revenue[i];
    }

    if (totalUnits == 0) {

        IO.println("No sales yet.");

        return;
    }

    int bestIndex = indexOfMax(sold);

    double average = (double) totalRevenue / items.length;

    IO.println("Units sold: " + totalUnits);

    IO.println("Total revenue: Rs. " + totalRevenue);

    IO.println("Best seller: " + items[bestIndex]
               + " (" + sold[bestIndex] + " sold)");

    IO.println("Average revenue: Rs. " + average
               + " per item");

    IO.println("Not sold today:");

    for (int i = 0; i < items.length; i++) {

        if (sold[i] == 0) {

            IO.println(items[i]);
        }
    }
}


// 12. REVENUE RANKING

void displayRanking(String[] items, int[] revenue) {

    IO.println("\n----- REVENUE RANKING -----");

    int[] sortedRevenue = revenue.clone();

    int[] sortedIndex = new int[revenue.length];

    for (int i = 0; i < sortedIndex.length; i++) {

        sortedIndex[i] = i;
    }

    // SORT FROM HIGHEST TO LOWEST

    for (int i = 0; i < sortedRevenue.length; i++) {

        int maxIndex = i;

        for (int j = i + 1; j < sortedRevenue.length; j++) {

            if (sortedRevenue[j] > sortedRevenue[maxIndex]) {

                maxIndex = j;
            }
        }

        int temp = sortedRevenue[i];

        sortedRevenue[i] = sortedRevenue[maxIndex];

        sortedRevenue[maxIndex] = temp;

        int tempIndex = sortedIndex[i];

        sortedIndex[i] = sortedIndex[maxIndex];

        sortedIndex[maxIndex] = tempIndex;
    }

    for (int i = 0; i < sortedRevenue.length; i++) {

        IO.println((i + 1) + ". "
                   + items[sortedIndex[i]]
                   + ": Rs. " + sortedRevenue[i]);
    }
}


// 13. BILL BOOK REPORT

void displayBillBook(int[] bills, int billCount) {

    IO.println("\n----- BILL BOOK -----");

    if (billCount == 0) {

        IO.println("No bills recorded.");

        return;
    }

    int sum = 0;

    int highest = bills[0];

    for (int i = 0; i < billCount; i++) {

        sum = sum + bills[i];

        if (bills[i] > highest) {

            highest = bills[i];
        }
    }

    double average = (double) sum / billCount;

    int aboveAverage = 0;

    for (int i = 0; i < billCount; i++) {

        if (bills[i] > average) {

            aboveAverage++;
        }
    }

    IO.println("Number of bills: " + billCount);

    IO.println("Highest bill: Rs. " + highest);

    IO.println("Average bill: Rs. " + average);

    IO.println("Bills above average: " + aboveAverage);
}


// 14. SIGNATURE FEATURE: SLOW-MOVER FINDER

void slowMoverFinder(String[] items, int[] prices,
                     int[] startStock, int[] sold) {

    IO.println("\n----- SLOW-MOVER FINDER -----");

    int count = 0;

    for (int i = 0; i < items.length; i++) {

        if (startStock[i] > 0
            && sold[i] * 100 <= startStock[i] * 20) {

            int offerPrice = prices[i] * 80 / 100;

            IO.println("Book: " + items[i]);

            IO.println("Starting stock: " + startStock[i]);

            IO.println("Sold: " + sold[i]);

            IO.println("Suggested offer price: Rs. "
                       + offerPrice);

            count++;
        }
    }

    if (count == 0) {

        IO.println("No slow-moving books found.");

    } else {

        IO.println("Slow-moving books: " + count);
    }
}