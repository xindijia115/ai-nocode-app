package com.xdj.ainocodeapp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xdj.ainocodeapp.model.entity.User;
import com.xdj.ainocodeapp.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author DJ
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2025-12-12 22:59:51
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IService<User> {

}




