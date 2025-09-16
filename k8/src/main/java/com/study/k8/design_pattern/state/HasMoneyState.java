package com.study.k8.design_pattern.state;

public class HasMoneyState implements VendingMachineState {
    private final VendingMachine vendingMachine;

    public HasMoneyState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Money already inserted.");
    }

    @Override
    public void selectProduct() {
        System.out.println("Product selected.");
        vendingMachine.setState(vendingMachine.getProductSelectedState());
    }

    @Override
    public void dispense() {
        System.out.println("Please select a product first.");
    }
}