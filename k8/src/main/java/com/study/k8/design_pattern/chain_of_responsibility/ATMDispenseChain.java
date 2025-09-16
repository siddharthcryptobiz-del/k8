package com.study.k8.design_pattern.chain_of_responsibility;

public class ATMDispenseChain {
    private DispenseChain c1;

    public ATMDispenseChain() {

        c1 = new FiftyDispenser();
        DispenseChain c2 = new TwentyDispenser();
        DispenseChain c3 = new TenDispenser();

        c1.setNextChain(c2);
        c2.setNextChain(c3);
    }

    public void dispense(Currency cur) {
        c1.dispense(cur);
    }
}
