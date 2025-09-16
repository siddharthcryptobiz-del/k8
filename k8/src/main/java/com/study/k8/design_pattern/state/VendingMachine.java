package com.study.k8.design_pattern.state;

public class VendingMachine implements VendingMachineState{
    private VendingMachineState waitingForMoneyState;
    private VendingMachineState hasMoneyState;
    private VendingMachineState productSelectedState;
    private VendingMachineState outOfStockState;

    private VendingMachineState currentState;

    public VendingMachine() {
        waitingForMoneyState = new WaitingForMoneyState(this);
        hasMoneyState = new HasMoneyState(this);
        productSelectedState = new ProductSelectedState(this);
        outOfStockState = new OutOfStockState(this);
        currentState = waitingForMoneyState;
    }

    public void setState(VendingMachineState state) {
        currentState = state;
    }

    public void insertMoney() {
        currentState.insertMoney();
    }

    public void selectProduct() {
        currentState.selectProduct();
    }

    public void dispense() {
        currentState.dispense();
    }

    public VendingMachineState getWaitingForMoneyState() {
        return waitingForMoneyState;
    }

    public VendingMachineState getHasMoneyState() {
        return hasMoneyState;
    }

    public VendingMachineState getProductSelectedState() {
        return productSelectedState;
    }

    public VendingMachineState getOutOfStockState() {
        return outOfStockState;
    }
}