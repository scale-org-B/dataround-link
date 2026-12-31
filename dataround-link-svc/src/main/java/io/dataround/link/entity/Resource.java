/*
 * Copyright (C) 2025 yuehan124@gmail.com
 *
 * This repository is licensed under the Dataround Open Source License
 */

package io.dataround.link.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * Resource entity
 * 
 * @author yuehan124@gmail.com
 * @since 2025/02/19
 */
@Data
@TableName("public.resource")
public class Resource {

    @TableId(type = IdType.AUTO)
    private Long id;
    // Parent resource ID, 0 for root
    private Long pid;
    // i18n name
    private String i18nName;
    // resource key (e.g., menu:user, btn:user:add)
    private String resKey;
    private String description;
    private Date createTime;
}
