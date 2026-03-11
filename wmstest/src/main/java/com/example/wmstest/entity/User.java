package com.example.wmstest.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author buyaola
 * @since 2026-03-11
 */
@Getter
@Setter
@ToString
@TableName("user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 账号
     */
    @TableField("no")
    private String no;

    /**
     * 名字
     */
    @TableField("name")
    private String name;

    /**
     * 密码
     */
    @TableField("password")
    private String password;

    /**
     * 性别
     */
    @TableField("age")
    private Integer age;

    /**
     * 电话
     */
    @TableField("sex")
    private Integer sex;

    /**
     * 角色 0超级管理员,1管理员,2普通账号
     */
    @TableField("phone")
    private String phone;

    /**
     * 是否有效,Y有效,其他无效
     */
    @TableField("role_id")
    private Integer roleId;

    @TableField("isValid")
    private String isValid;
}
