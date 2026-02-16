package com.capg.wallet.service;

import com.capg.wallet.entity.WalletAccount;

public interface WalletService {

    WalletAccount createAccount(long accNo, String name, long mobile, double balance);

    double showBalance(long accNo);

    WalletAccount deposit(long accNo, double amount);

    WalletAccount withdraw(long accNo, double amount);
}
