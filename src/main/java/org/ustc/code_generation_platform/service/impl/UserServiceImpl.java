package org.ustc.code_generation_platform.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import org.ustc.code_generation_platform.mapper.UserMapper;
import org.ustc.code_generation_platform.model.entity.User;
import org.ustc.code_generation_platform.service.UserService;

/**
 * 用户 服务层实现。
 *
 * @author YKai
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>  implements UserService {

}
