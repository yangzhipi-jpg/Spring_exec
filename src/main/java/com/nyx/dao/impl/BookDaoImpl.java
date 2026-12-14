package com.nyx.dao.impl;

import com.nyx.dao.BookDao;

public class BookDaoImpl implements BookDao {
    @Override
    public void add() {
        System.out.println("bookDao add()");
    }
}
