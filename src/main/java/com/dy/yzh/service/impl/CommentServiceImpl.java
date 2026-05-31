package com.dy.yzh.service.impl;

import com.dy.yzh.domain.Comment;
import com.dy.yzh.mapper.CommentMapper;
import com.dy.yzh.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;


    /**
     * 单条添加
     */
    @Override
    public void add(Comment comment) {
        commentMapper.insert(comment);
    }

    /**
     * 批量添加
     */
    @Override
    public void addBatch(List<Comment> comments) {
        if (comments.isEmpty()) {
            return;
        }
        commentMapper.insertBatch(comments);
    }

    /**
     * 单条更新
     */
    @Override
    public void update(Comment comment) {
        commentMapper.update(comment);
    }

    /**
     * 批量更新
     */
    @Override
    public void updateBatch(List<Comment> comments) {
        if (comments.isEmpty()) {
            return;
        }
        commentMapper.updateBatch(comments);
    }

    /**
     * 条件查询
     */
    @Override
    public List<Comment> findBy(Comment comment) {
        return commentMapper.findBy(comment);
    }
    @Override
    public List<Comment> findByAllThis(Comment comment) {
        return commentMapper.findByAllThis(comment);
    }

    @Override
    public String sumComment(Comment comment) {
        return commentMapper.sumComment(comment);
    }
}
