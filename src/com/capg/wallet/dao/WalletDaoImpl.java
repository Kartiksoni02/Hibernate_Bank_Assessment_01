package com.capg.wallet.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.capg.wallet.entity.WalletAccount;
import com.capg.wallet.util.HibernateUtil;

public class WalletDaoImpl implements WalletDao {

    @Override
    public WalletAccount createAccount(WalletAccount account) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(account);

        tx.commit();
        session.close();

        return account;
    }

    @Override
    public WalletAccount findAccount(long accountNumber) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        WalletAccount account = (WalletAccount) session.get(WalletAccount.class, accountNumber);
        session.close();

        return account;
    }

    @Override
    public WalletAccount updateAccount(WalletAccount account) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(account);

        tx.commit();
        session.close();

        return account;
    }
}
