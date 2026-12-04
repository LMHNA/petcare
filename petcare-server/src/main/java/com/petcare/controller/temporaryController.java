package com.petcare.controller;

import com.petcare.entity.TServiceItem;
import com.petcare.mapper.TServiceItemMapper;
import com.petcare.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@Slf4j
public class temporaryController {
@Autowired
private TServiceItemMapper tServiceItemMapper;
    @GetMapping
    public Result<Object> test(){
        TServiceItem tServiceItem = tServiceItemMapper.selectById(1);
        return Result.ok(tServiceItem);
    }

}
