package com.ggyb.zhongyao.service.impl.service;

import com.ggyb.zhongyao.entity.sysUser;
import com.ggyb.zhongyao.mapper.YongHuMapper;
import com.ggyb.zhongyao.service.impl.YongHuService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YongHuServiceimpl implements YongHuService {

    private final YongHuMapper yongHuMapper;
    public YongHuServiceimpl(YongHuMapper yongHuMapper) {
        this.yongHuMapper = yongHuMapper;
    }
    @Override
    public List<sysUser> getlistuser() {
        return yongHuMapper.getUser();
    }

}
