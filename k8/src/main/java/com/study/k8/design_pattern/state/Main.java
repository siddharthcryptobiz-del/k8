package com.study.k8.design_pattern.state;

public class Main {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();

        // Initial state: Waiting for money
        vendingMachine.insertMoney(); // Output: Money inserted.
        vendingMachine.selectProduct(); // Output: Product selected.

        // Dispense product
        vendingMachine.dispense(); // Output: Dispensing product.

        // Change state to out of stock
        vendingMachine.setState(vendingMachine.getOutOfStockState());

        // Attempt actions in out of stock state
        vendingMachine.insertMoney(); // Output: Machine is out of stock.
        vendingMachine.selectProduct(); // Output: Machine is out of stock.
        vendingMachine.dispense(); // Output: Machine is out of stock.
    }
}
