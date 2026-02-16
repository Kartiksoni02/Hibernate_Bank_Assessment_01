package com.capg.wallet.service;

import com.capg.wallet.dao.WalletDao;
import com.capg.wallet.dao.WalletDaoImpl;
import com.capg.wallet.entity.WalletAccount;

public class WalletServiceImpl implements WalletService {

    private WalletDao dao = new WalletDaoImpl();

    @Override
    public WalletAccount createAccount(long accNo, String name, long mobile, double balance) {
        WalletAccount account = new WalletAccount(accNo, name, mobile, balance);
        return dao.createAccount(account);
    }

    @Override
    public double showBalance(long accNo) {
        WalletAccount account = dao.findAccount(accNo);
        return account.getBalance();
    }

    @Override
    public WalletAccount deposit(long accNo, double amount) {
        WalletAccount account = dao.findAccount(accNo);
        account.setBalance(account.getBalance() + amount);
        return dao.updateAccount(account);
    }

    @Override
    public WalletAccount withdraw(long accNo, double amount) {
        WalletAccount account = dao.findAccount(accNo);
        account.setBalance(account.getBalance() - amount);
        return dao.updateAccount(account);
    }
}
