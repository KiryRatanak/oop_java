package co.istad.oop;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Card {
    private String cardNo;
    private int cvv;
    private String pin;
    private BigDecimal overLimit;
    private String  cardType;
    
    LocalDate createAt;
    LocalDate expireAt;

    public Card(){};

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public int getCvv() {
        return cvv;
    }

    public void setCvv(int cvv) {
        this.cvv = cvv;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public BigDecimal getOverLimit() {
        return overLimit;
    }

    public void setOverLimit(BigDecimal overLimit) {
        this.overLimit = overLimit;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public LocalDate getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDate createAt) {
        this.createAt = createAt;
    }

    public LocalDate getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(LocalDate expireAt) {
        this.expireAt = expireAt;
    }

    public Card(String cardNo, int cvv, String pin, BigDecimal overLimit, String cardType, LocalDate createAt, LocalDate expireAt) {
        this.cardNo = cardNo;
        this.cvv = cvv;
        this.pin = pin;
        this.overLimit = overLimit;
        this.cardType = cardType;
        this.createAt = createAt;
        this.expireAt = expireAt;
    }
}

