package com.dy.yzh.controller;

import com.dy.yzh.domain.Author;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Comment;
import com.dy.yzh.domain.Result;
import com.dy.yzh.service.AuthorService;
import com.dy.yzh.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;


    @PostMapping("/add")
    public Result<String> add(@RequestBody String url, @RequestHeader("token")String token) {
        try{
            authorService.add(url,token);
            return  Result.success("添加监控成功");
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }

    }
    @PostMapping("/delete")
    public Result<String> delete(@RequestBody Author author, @RequestHeader("token")String token) {
        try{
            authorService.delete(author);
            return  Result.success("删除监控作者和其下方视频");
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }

    }

    @PutMapping
    public void update(@RequestBody Author author) {
        authorService.update(author);
    }


    @PostMapping("/select")
    public Result<List<Author>> findBy(@RequestHeader("token") String token){
        String name = JWTUtil.getTokenInfo(token).get("name").asString();
        Author author = new Author();
        author.setUserId(name);
        List<Author> by = authorService.findBy(author);
        return Result.success(by);
    }

    @GetMapping("/fans")
    public Result<List<Comment>> fans(String url){
        authorService.fans(url);
        return null;
    }
}
