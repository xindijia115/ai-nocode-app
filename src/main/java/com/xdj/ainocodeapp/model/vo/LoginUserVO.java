package com.xdj.ainocodeapp.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author: DJ
 * @date: 2025-11-30  22:15
 * @description:
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginUserVO implements Serializable {

    private Long id;

    private String number;

    private String name;

    private String role;

    /**
     * 班级名称
     */
    private String classesName;

    /**
     * 性别 0 男 1 女
     */
    private Integer gender;

    /**
     * token令牌
     */
    private String token;

    private static final long serialVersionUID = 1L;
}

