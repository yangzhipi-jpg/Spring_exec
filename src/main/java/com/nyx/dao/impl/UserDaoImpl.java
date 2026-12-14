package com.nyx.dao.impl;

import com.nyx.dao.UserDao;

public class UserDaoImpl implements UserDao {
    private String connectionDriver;
    private int number;

    public UserDaoImpl(String connectionDriver, int number) {
        this.connectionDriver = connectionDriver;
        this.number = number;
    }

    @Override
    public void save() {
        System.out.println("userDao save()"+connectionDriver+"   "+number);
    }
}
