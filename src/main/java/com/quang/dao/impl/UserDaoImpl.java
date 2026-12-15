package com.quang.dao.impl;

import com.quang.dao.UserDao;

public class UserDaoImpl implements UserDao {
    @Override
    public void save() {
        System.out.println("dao save()");
    }
}
