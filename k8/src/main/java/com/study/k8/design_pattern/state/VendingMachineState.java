package com.study.k8.design_pattern.state;

public interface VendingMachineState {
    void insertMoney();
    void selectProduct();
    void dispense();
}