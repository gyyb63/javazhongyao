package com.ggyb.zhongyao.controller;

import com.ggyb.zhongyao.dto.impl.YongHuDTO;
import com.ggyb.zhongyao.dto.impl.impl.YongHuDTOimpl;
import com.ggyb.zhongyao.entity.sysUser;
import com.ggyb.zhongyao.mapper.YongHuMapper;
import com.ggyb.zhongyao.service.impl.YongHuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class YongHuController {
    private YongHuDTO x=new YongHuDTOimpl();
    @Autowired
    private YongHuService yongHuService;
    @RequestMapping("/")
    public String index(String name) {
        return "Hello World!"+name;
    }
    @RequestMapping("/shuj")
    public List<sysUser> shuj() {
        List<sysUser> list = yongHuService.getlistuser();

        return list;
    }
}
