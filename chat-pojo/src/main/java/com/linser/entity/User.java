package com.linser.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 账号
     */
    private String account;

    /**
     * 账号
     */
    private String chatName;

    /**
     * 电话
     */
    private String phone;

    /**
     * 密码
     */
    private String password;

    /**
     * 头像地址
     */
    private String icon;

    /**
     * 用户登录状态(0:在线， 1：退出，  3：不允许查看)
     */
    private Integer status;

    /**
     * 性别（0：男， 1：女）
     */
    private Integer gender;

    /**
     * 创建时间
     */
    private LocalDateTime creatTime;

    /**
     * 跟新时间
     */
    private LocalDateTime updateTime;
}
