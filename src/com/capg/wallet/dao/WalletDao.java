package com.capg.wallet.dao;

import com.capg.wallet.entity.WalletAccount;

public interface WalletDao {

    WalletAccount createAccount(WalletAccount account);

    WalletAccount findAccount(long accountNumber);

    WalletAccount updateAccount(WalletAccount account);
}
