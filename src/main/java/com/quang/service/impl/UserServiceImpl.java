package com.quang.service.impl;

import com.quang.dao.UserDao;
import com.quang.dao.impl.UserDaoImpl;
import com.quang.service.UserService;

public class UserServiceImpl implements UserService {
    private UserDao userDao;

    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void save() {
        System.out.println("service save()");
        userDao.save();
    }
}
