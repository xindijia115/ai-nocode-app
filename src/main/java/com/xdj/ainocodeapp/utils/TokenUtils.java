package com.xdj.ainocodeapp.utils;

import com.xdj.ainocodeapp.constant.Role;
import com.xdj.ainocodeapp.exception.ServiceException;
import com.xdj.ainocodeapp.model.vo.LoginUserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * @author: DJ
 * @date: 2025-11-30  22:24
 * @description: token工具类
 */
@Component
@RequiredArgsConstructor
public class TokenUtils {

    private final RedisUtils redisUtils;

    /**
     * 默认为不可重复登录
     */
    public LoginUserVO grantToken(LoginUserVO loginUserVO) {
        return this.grantToken(loginUserVO, false);
    }

    /**
     * 发放token
     *
     * @param loginUserVO
     * @param replace 是否保留上一token
     * @return 获取到的token
     */
    public LoginUserVO grantToken(LoginUserVO loginUserVO, boolean replace) {
        Long uid = loginUserVO.getId();
        String role = loginUserVO.getRole();
        String token = UUID.randomUUID().toString().replace("-", "");
        loginUserVO.setToken(token);
        // token有效期为1周
        redisUtils.set(token, loginUserVO, 60 * 60 * 24 * 7L);

        String prefix = Role.codeOf(role).getPrefix();
        if (!replace) {
            // 删掉之前如果有效的token
            String formerToken = redisUtils.get(String.format(prefix, uid));
            if (formerToken != null) {
                destroyToken(formerToken);
            }
        }
        redisUtils.set(String.format(prefix, uid), token);
        return loginUserVO;
    }

    /**
     * 获取token信息
     *
     * @param key token
     * @return uid和role的map
     */
    public Object retrieveToken(String key) {
        return redisUtils.get(key);
    }

    /**
     * 获取token对应的权限
     *
     * @param key token
     * @return 权限
     */
    public String getTokenRole(String key) {
        String role;
        try {
            LoginUserVO obj = (LoginUserVO)retrieveToken(key);
            role = obj.getRole();
        } catch (NullPointerException e) {
            throw new ServiceException("token无效");
        }
        return role;
    }

    /**
     * 获取token对应的id
     *
     * @param key token
     * @return id
     */
    public long getTokenUid(String key) {
        LoginUserVO obj = (LoginUserVO) retrieveToken(key);
        return obj.getId();
    }

    /**
     * 删除token
     *
     * @param key 缓存key
     */
    private void destroyToken(String key) {
        redisUtils.del(key);
    }

    /**
     * 刷新token时间
     */
    public void refreshToken(String token, long uid, Role role) {
        Long last = redisUtils.getExpire(token); // 获取token剩余时间
        if (last <= (60 * 60 * 24)) { // 有效期小于一天
            // 更新有效期
            redisUtils.setExpire(token, 60 * 60 * 24 * 7);
            String prefix = role.getPrefix();
            redisUtils.setExpire(String.format(prefix, uid), 60 * 60 * 24 * 7);
        }
    }

    /**
     * 安全退出
     *
     * @param uid uid
     */
    public void safeExit(long uid, Role role) {
        String prefix = role.getPrefix();
        String formerToken = (String) redisUtils.get(String.format(prefix, uid));
        redisUtils.del(String.format(prefix, uid));
        destroyToken(formerToken);
    }
}
