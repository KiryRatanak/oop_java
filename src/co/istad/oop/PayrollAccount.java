package co.istad.oop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class PayrollAccount extends Account{
    private Card card;
    private float taxRate;

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public float getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(float taxRate) {
        this.taxRate = taxRate;
    }

    public PayrollAccount(String actNo, String actName, BigDecimal balance, LocalDate createdAt, float tax, Card card) {
        super(actNo, actName, balance, createdAt);
        this.taxRate = taxRate;
    }

    public void deposit (BigDecimal salary){
        BigDecimal tax = salary.multiply(BigDecimal.valueOf(taxRate/100));
        BigDecimal salaryWithoutTax = salary.subtract(tax).setScale(2, RoundingMode.UP);
            super.deposit(salaryWithoutTax);
    }


}

