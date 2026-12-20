# ShelfPulse
ShelfPulse — Smart Bookstore Stock and Sales Console

A Java 25 console application that helps a bookstore manage book inventory, record sales, calculate revenue, identify low-stock books and find slow-moving books.

Project Screenshot

"ShelfPulse Slow-Mover Finder" (screenshots/demo.png)

Features

- View available bookstore stock.
- Sell books and calculate bills automatically.
- Apply a 10% discount on bills of ₹200 or more.
- Restock books and update inventory.
- Search books by name, ignoring case and extra spaces.
- Display low-stock alerts.
- Generate daily sales reports.
- Rank books by revenue using manual sorting.
- Maintain a bill book with up to 50 bills.
- Identify slow-moving books and suggest discount prices.

Technology Used

- Java 25
- Java compact source-file format
- Scanner for user input
- One-dimensional arrays
- Methods, loops, conditions and switch statements
- Command Prompt

How to Run

1. Install Java 25.
2. Download or clone this repository.
3. Open the project folder in Command Prompt.
4. Run:

java ShelfPulse.java

How Parallel Arrays Work

Each index represents one book across the arrays.

Index| Book| Price (₹)| Initial Stock
0| Atomic Habits| 300| 20
1| The Alchemist| 250| 15
2| Ikigai| 200| 25
3| Rich Dad Poor Dad| 350| 18
4| The Psychology of Money| 280| 12
5| Deep Work| 320| 10

The "items" array stores book names, "prices" stores prices, "stock" stores available copies, "sold" tracks units sold, and "revenue" tracks sales revenue.

What I Discovered

1. A book with more units sold does not necessarily generate the highest revenue.
2. A slow-moving book can be identified by comparing the number of copies sold with its starting stock.

The Hardest Bug

One important challenge was maintaining the correct relationship between book numbers and array indexes.

The menu displays book numbers starting from 1, but Java arrays start from index 0. I solved this by subtracting 1 from the selected book number before accessing the arrays.

Limitations

- The program does not save data permanently after it closes.
- It supports a maximum of 50 recorded bills.
- It does not handle letters entered where numerical input is expected.
- The program does not calculate actual business profit because purchase costs are not stored.

Future Improvements

- Permanent storage of inventory and sales.
- More detailed profit calculations.
- Additional book categories.
- Graphical user interface.
- Daily and weekly sales comparisons.

Project Information

Project: ShelfPulse
Type: Individual Java Console Application
Language: Java 25
Domain: Bookstore Inventory and Sales Management
