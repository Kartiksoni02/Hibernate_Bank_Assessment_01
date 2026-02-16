package com.capg.wallet.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "WALLET_ACCOUNT")
public class WalletAccount {

    @Id
    private long accountNumber;

    private String name;

    private long mobileNo;

    private double balance;

    public WalletAccount() {
    }

    public WalletAccount(long accountNumber, String name, long mobileNo, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.mobileNo = mobileNo;
        this.balance = balance;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(long mobileNo) {
        this.mobileNo = mobileNo;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
