package com.ggyb.zhongyao.mapper;

import com.ggyb.zhongyao.entity.sysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface YongHuMapper {
    @Select("select *from herb.sys_user")
    public List<sysUser> getUser();
}
