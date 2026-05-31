package com.dy.yzh.service.impl;

import com.dy.yzh.domain.Commentxhs;
import com.dy.yzh.mapper.CommentxhsMapper;
import com.dy.yzh.service.CommentxhsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentxhsServiceImpl implements CommentxhsService {

    @Autowired
    private CommentxhsMapper commentxhsMapper;


    /**
     * 单条添加
     */
    @Override
    public void add(Commentxhs commentxhs) {
        commentxhsMapper.insert(commentxhs);
    }

    /**
     * 批量添加
     */
    @Override
    public void addBatch(List<Commentxhs> commentxhss) {
        if (commentxhss.isEmpty()) {
            return;
        }
        commentxhsMapper.insertBatch(commentxhss);
    }

    /**
     * 单条更新
     */
    @Override
    public void update(Commentxhs commentxhs) {
        commentxhsMapper.update(commentxhs);
    }

    /**
     * 批量更新
     */
    @Override
    public void updateBatch(List<Commentxhs> commentxhss) {
        if (commentxhss.isEmpty()) {
            return;
        }
        commentxhsMapper.updateBatch(commentxhss);
    }

    /**
     * 条件查询
     */
    @Override
    public List<Commentxhs> findBy(Commentxhs commentxhs) {
        return commentxhsMapper.findBy(commentxhs);
    }
}
