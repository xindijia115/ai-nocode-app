package com.xdj.ainocodeapp.exception;

import com.alibaba.fastjson2.JSON;
import com.xdj.ainocodeapp.common.Response;
import com.xdj.ainocodeapp.config.SystemConfig;
import com.xdj.ainocodeapp.utils.WechatBot;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: DJ
 * @date: 2025-11-30  22:10
 * @description:
 */
@Slf4j
@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final SystemConfig systemConfig;
    private static final String ERROR_MESSAGE_TEMPLATE = "%s\n[Msg]%s\n[File]%s\n[LogId]%s\n[Url]%s\n[Ip]%s\n[Args]%s\n[Token]%s";

    // todo 异常落库
    @ExceptionHandler(Exception.class)
    public @ResponseBody
    Response<Object> errorResult(Exception e) throws IOException {
        log.error(e.getMessage());
        if (systemConfig.getDebug()) { // 本地调试只输出错误信息
            e.printStackTrace();
        } else {
            WechatBot.send(createErrorMessage(e));
        }
        return Response.serverError(String.format("操作失败，请重试[%s]", e.getMessage()));
    }

    // 数据校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public @ResponseBody
    Response<Object> validationErrorResult(MethodArgumentNotValidException e) {
        return buildParamErrorResp(e);
    }

    @ExceptionHandler(BindException.class)
    public @ResponseBody
    Response<Object> handleBindException(BindException ex) {
        return buildParamErrorResp(ex);
    }

    /**
     * 参数异常响应信息
     */
    private Response<Object> buildParamErrorResp(BindException ex) {
        BindingResult result = ex.getBindingResult();
        StringBuilder sb = new StringBuilder();
        if (result.getFieldErrorCount() > 0) {
            List<FieldError> fieldErrors = result.getFieldErrors();
            for (FieldError fieldError : fieldErrors) {
                sb.append(fieldError.getDefaultMessage());
            }
        }
        return Response.paramError(String.format("参数校验错误[%s]", sb));
    }


    // 自定义异常处理类
    @ExceptionHandler(ServiceException.class)
    public @ResponseBody
    Response<Object> apiErrorResult(ServiceException e) {
        return Response.fail(e.getMessage());
    }


    // 权限异常校验类
    @ExceptionHandler(PermissionException.class)
    public @ResponseBody
    Response<Object> permissionError(PermissionException e) {
        return Response.permissionDenied(e.getMessage());
    }


    //参数异常
    @ExceptionHandler(ParamErrorException.class)
    public @ResponseBody
    Response<Object> ParamError(ParamErrorException e) {
        return Response.paramError(e.getMessage());
    }

    private String createErrorMessage(Exception e) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        assert attributes != null;
        HttpServletRequest request = attributes.getRequest();
        String logId = (String) request.getAttribute("requestId");
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        String currentDate = formatter.format(date);
        String msg = String.format(ERROR_MESSAGE_TEMPLATE,
                currentDate,
                e.getMessage(),
                e.getStackTrace()[0].getFileName() + "." + e.getStackTrace()[0].getMethodName() + " (line: " + e.getStackTrace()[0].getLineNumber() + ")",
                logId,
                request.getRequestURL().toString(),
                request.getHeader("X-Real-IP"),
                request.getAttribute("args"),
                request.getHeader("Token"));
        Map<String, Object> req = new HashMap<>();
        req.put("msgtype", "text");
        Map<String, String> content = new HashMap<>();
        content.put("content", msg);
        req.put("text", content);
        return JSON.toJSONString(req);
    }
}