package com.cxhan.luban.model.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * <p>
 * 工具实体类
 * </p>
 *
 * @author cxhan
 * @since 2023-11-22 03:24:48
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("tool")
@ApiModel(value = "Tool对象", description = "")
public class Tool implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("工具名称")
    @TableField("tool_name")
    private String toolName;

    @ApiModelProperty("工具地址")
    @TableField("tool_url")
    private String toolUrl;

    @ApiModelProperty("工具描述")
    @TableField("tool_desc")
    private String toolDesc;

    @ApiModelProperty("工具状态，1-可用，0-不可用，默认-1")
    @TableField("tool_status")
    private Integer toolStatus;

    @ApiModelProperty("创建时间")
    @TableField(value = "gmt_create", fill = FieldFill.INSERT)
    private Date gmtCreate;

    @ApiModelProperty("更新时间")
    @TableField(value = "gmt_modified", fill = FieldFill.INSERT_UPDATE)
    private Date gmtModified;
}
