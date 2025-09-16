package com.study.k8.design_pattern.chain_of_responsibility;

public class TenDispenser implements DispenseChain {
    private DispenseChain nextChain;

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.nextChain = nextChain;
    }

    @Override
    public void dispense(Currency cur) {
        if (cur.getAmount() >= 10) {
            int num = cur.getAmount() / 10;
            int remainder = cur.getAmount() % 10;
            System.out.println("Dispensing " + num + " 10$ note");
            if (remainder != 0) {
                System.out.println("Amount can't be dispensed due to insufficient denominations.");
            }
        } else {
            System.out.println("Amount can't be dispensed due to insufficient denominations.");
        }
    }
}