package com.nyx.service.impl;

import com.nyx.dao.BookDao;
import com.nyx.dao.UserDao;
import com.nyx.service.BookService;

public class BookServiceImpl implements BookService {
    private BookDao bookDao;
    private UserDao userDao;

    public BookServiceImpl(BookDao bookDao, UserDao userDao) {
        this.bookDao = bookDao;
        this.userDao = userDao;
    }

    @Override
    public void add() {
        System.out.println("bookService add()");
        bookDao.add();
        userDao.save();
        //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
    }
}
