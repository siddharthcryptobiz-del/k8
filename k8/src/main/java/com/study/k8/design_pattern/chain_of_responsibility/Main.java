package com.study.k8.design_pattern.chain_of_responsibility;

public class Main {
    public static void main(String[] args) {
        ATMDispenseChain atmDispenser = new ATMDispenseChain();
        Currency cur = new Currency(130);
        atmDispenser.dispense(cur);
    }
}
