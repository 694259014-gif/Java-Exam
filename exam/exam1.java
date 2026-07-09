void main() {
    double dressPrice, quantity, discountRate;
    double totalCost, discountAmount, netPay;

    IO.print("Enter price of one dress: ");
    dressPrice = Double.parseDouble(IO.readln());

    IO.print("Enter number of dresses to buy: ");
    quantity = Double.parseDouble(IO.readln());

    IO.print("Enter discount rate: ");
    discountRate = Double.parseDouble(IO.readln());

    totalCost = dressPrice * quantity;
    discountAmount = totalCost * discountRate / 100;
    netPay = totalCost - discountAmount;

    IO.println("---------------------------------");
    IO.println("Total cost = %.1f Baht".formatted(totalCost));
    IO.println("discountAmount = %.1f Baht".formatted(discountAmount));
    IO.println("Net Pay = %.1f Baht".formatted(netPay));
}