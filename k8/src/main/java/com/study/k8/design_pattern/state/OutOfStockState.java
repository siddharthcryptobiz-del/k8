package com.study.k8.design_pattern.state;

public class OutOfStockState implements VendingMachineState {
    private final VendingMachine vendingMachine;

    public OutOfStockState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Machine is out of stock.");
    }

    @Override
    public void selectProduct() {
        System.out.println("Machine is out of stock.");
    }

    @Override
    public void dispense() {
        System.out.println("Machine is out of stock.");
    }
}