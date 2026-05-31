package com.dy.yzh.service;

import com.dy.yzh.domain.Author;
import com.dy.yzh.domain.User;

import java.util.List;

public interface AuthorService {

    /**
     * 添加单条数据
     */
    void add(String url,String token);
    void fans(String dyh);

    /**
     * 作者更新视频添加，追加
     */
    void authorNewAwemeAdd(Author author, User user);


    void update(Author author);
    void delete(Author author);



    /**
     * 条件查询
     */
    List<Author> findBy(Author author);
}

