package com.xdj.ainocodeapp.intercepter;

import com.xdj.ainocodeapp.annotations.Permission;
import com.xdj.ainocodeapp.common.Response;
import com.xdj.ainocodeapp.constant.AuthConstants;
import com.xdj.ainocodeapp.constant.Role;
import com.xdj.ainocodeapp.model.vo.LoginUserVO;
import com.xdj.ainocodeapp.utils.JacksonUtils;
import com.xdj.ainocodeapp.utils.TokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import static com.xdj.ainocodeapp.constant.UserConstant.USER_LOGIN_STATE;

/**
 * @author: DJ
 * @date: 2025-11-30  22:13
 * @description:
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {
    private final TokenUtils tokenUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 判断是否是OPTIONS 是则放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            log.info("OPTIONS: ");
            return true;
        }
        // 设置响应头为json
        response.setHeader("Content-type", "application/json;charset=UTF-8");
        // 设置响应头编码
        response.setCharacterEncoding("UTF-8");
        // 无token参数拒绝，放通的接口除外
        if (request.getHeader(AuthConstants.TOKEN_KEY) == null || request.getHeader(AuthConstants.TOKEN_KEY).isEmpty()) {
            log.debug("");
            response.getWriter().write(JacksonUtils.toJsonStr(Response.unauthorized("缺少token参数")));
            return false;
        }

        // 提取请求头token
        String token = request.getHeader(AuthConstants.TOKEN_KEY);
        System.out.println(token);

        LoginUserVO userInfo = (LoginUserVO)tokenUtils.retrieveToken(token);
        if (userInfo == null || userInfo.getId() == null || userInfo.getRole() == null) {
            // 登陆过期
            response.getWriter().write(JacksonUtils.toJsonStr(Response.loginExpire("登录过期")));
            return false;
        }
        long uid = userInfo.getId();
        String role = userInfo.getRole();
        Role roleEnum = Role.codeOf(role);
        if (!hasPermission(handler, roleEnum)) {
            // 没通过权限验证 返回权限不足
            response.getWriter().write(JacksonUtils.toJsonStr(Response.permissionDenied()));
            return false;
        }

        // 刷新token
        tokenUtils.refreshToken(token, uid, roleEnum);
        // 权限塞request里传给controller
        request.setAttribute(USER_LOGIN_STATE, userInfo);
        return true;
    }

    /**
     * 权限验证方法 todo 用切面替换
     */
    private boolean hasPermission(Object handler, Role role) {
        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            Permission permission = handlerMethod.getMethod().getAnnotation(Permission.class);
            if (permission == null) {
                permission = handlerMethod.getMethod().getDeclaringClass().getAnnotation(Permission.class);
            }
            if (permission != null) {
                for (Role p : permission.value()) {
                    if (role.equals(p)) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }
}

