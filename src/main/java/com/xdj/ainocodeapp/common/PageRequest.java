package com.xdj.ainocodeapp.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: DJ
 * @date: 2025-11-30  21:56
 * @description: 请求页dto
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageRequest {
    /**
     * 当前页号
     */
    private int page = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

}

