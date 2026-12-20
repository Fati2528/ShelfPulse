ShelfPulse — Debugging Lab

Case 1: The Disappearing Revenue

Code:

int[] revenue = {150, 540, 90};
int[] copy = revenue;
copy[0] = 0;
IO.println(Arrays.toString(revenue));

Prediction: The output will be "[0, 540, 90]".

Explanation: Both variables refer to the same array. Changing the first element through "copy" also changes the original array.

Effect on ranking: The revenue ranking may become incorrect because an actual revenue value is lost.

Case 2: The Seventh Item

Code:

int[] stock = new int[6];
stock[6] = 1;

Prediction: An ArrayIndexOutOfBoundsException occurs.

Explanation: An array of length 6 has valid indexes from 0 to 5. Index 6 does not exist.

Case 3: The Wrong Winner

Code:

String[] items = {"Samosa", "Tea", "Juice"};
int[] revenue = {150, 540, 90};

int temp = revenue[0];
revenue[0] = revenue[1];
revenue[1] = temp;

IO.println(items[0] + " " + revenue[0]);

Prediction: The output is "Samosa 540".

Explanation: Only the revenue values were swapped. The item names were not swapped, so the revenue is associated with the wrong product.

Case 4: The Strange Average

Code:

int[] bills = {100, 200, 0, 0};

int sum = 0;

for (int bill : bills) {
    sum += bill;
}

IO.println(sum / bills.length);

Prediction: The output is 75.

Correct average: 150.

Missing variable: "billCount".

Explanation: The array has four positions, but only two bills have been recorded. The average should be calculated using the number of recorded bills, not the total array capacity.
