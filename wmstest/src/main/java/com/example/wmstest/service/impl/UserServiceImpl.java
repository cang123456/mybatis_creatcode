package com.example.wmstest.service.impl;

import com.example.wmstest.entity.User;
import com.example.wmstest.mapper.UserMapper;
import com.example.wmstest.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author buyaola
 * @since 2026-03-11
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

}
