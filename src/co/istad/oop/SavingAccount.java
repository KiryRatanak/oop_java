package co.istad.oop;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

public class SavingAccount extends Account{
    private float interestRate;
    private Card card;

    public float getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(float interestRate) {
        this.interestRate = interestRate;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public SavingAccount(String actNo, String actName, BigDecimal balance, LocalDate createdAt, float interest, Card card) {
        super(actNo, actName, balance, createdAt);
        this.interestRate = interestRate;
        this.card = card;
    }

    public BigDecimal calculateInterest(){
        int years = Period.between(getCreatedAt(), LocalDate.now()).getYears();
        if (years >= 1 )
            return getBalance().multiply(BigDecimal.valueOf(interestRate/100));
        else {
            return BigDecimal.ZERO;
        }
    }

    @Override
    public void deposit(BigDecimal amount) {
        super.deposit(amount);
    }
//
//    @Override
//    public void withdrawal(BigDecimal amount) {
//        super.withdrawal(amount);
//    }
//
    @Override
    public void checkBalance() {
        super.checkBalance();
        System.out.println("Interest rate is : "+interestRate);
        System.out.println("Interest Amount is : "+calculateInterest());
    }

    public void withdrawal(BigDecimal amount) {
        if (card != null) { // Transaction with card
            if (LocalDate.now().isAfter(card.expireAt)) {
                System.out.println("Card is expired!");
                return;
            }
            if (!card.getCardNo().equals("123123")) {
                System.out.println("Card number is invalid!");
                return;
            }
            if (card.getCvv() != 777) {
                System.out.println("Card CVV is incorrect!");
                return;
            }
            if (!card.getPin().equals("3434")) {
                System.out.println("Pin is incorrect!");
                return;
            }
            if (amount.compareTo(card.getOverLimit()) > 0) {
                System.out.println("Amount is over limit " + card.getOverLimit());
                return;
            }
        }
        super.withdrawal(amount);
        System.out.println("Withdrawal successfully!");
    }
}
