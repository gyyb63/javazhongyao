package com.ggyb.zhongyao.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class sysUser {
    ///用户表
    private Integer id;//用户id
    private String username;//用户名
    private String password;//密码
    private String email;//邮箱
    private String phone;//电话
    private Integer status;//状态，1=正常，其他=禁用
    private String name;//真是姓名
    private LocalDateTime  createTime;//创建时间
    private LocalDateTime updateTime;//更新时间
}
