package com.dy.yzh.service.impl;

import com.dy.yzh.domain.Commentks;
import com.dy.yzh.mapper.CommentksMapper;
import com.dy.yzh.service.CommentksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentksServiceImpl implements CommentksService {

    @Autowired
    private CommentksMapper commentksMapper;


    /**
     * 单条添加
     */
    @Override
    public void add(Commentks commentks) {
        commentksMapper.insert(commentks);
    }

    /**
     * 批量添加
     */
    @Override
    public void addBatch(List<Commentks> commentkss) {
        if (commentkss.isEmpty()) {
            return;
        }
        commentksMapper.insertBatch(commentkss);
    }

    /**
     * 单条更新
     */
    @Override
    public void update(Commentks commentks) {
        commentksMapper.update(commentks);
    }

    /**
     * 批量更新
     */
    @Override
    public void updateBatch(List<Commentks> commentkss) {
        if (commentkss.isEmpty()) {
            return;
        }
        commentksMapper.updateBatch(commentkss);
    }

    /**
     * 条件查询
     */
    @Override
    public List<Commentks> findBy(Commentks commentks) {
        return commentksMapper.findBy(commentks);
    }
}
