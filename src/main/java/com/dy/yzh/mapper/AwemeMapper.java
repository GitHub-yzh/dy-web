package com.dy.yzh.mapper;

import com.dy.yzh.domain.Aweme;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@Mapper
public interface AwemeMapper {


    void insert(@Param("aweme") Aweme aweme);

    List<Aweme> selectAll();

    List<Aweme> selectAllByStatus();

    /**
     * 查询作者项目监控抖视频
     * @return
     */
    List<Aweme> selectAllByAuthorTypeAndUser(Aweme aweme);

    List<Aweme> selectByUserId(String userId);
    List<Aweme> selectByUserId1(String userId);

    Aweme selectAwemeByUserAndAwemeId(Aweme aweme);
    boolean deleteAweme(Aweme aweme);
    boolean allIsDeleteAweme(Aweme aweme);
    boolean deleteAwemeByAuthor(Aweme aweme);

    boolean addAweme(Aweme aweme);
    boolean update(Aweme aweme);

    boolean updateAwemeStatus(String awemeId);
}

