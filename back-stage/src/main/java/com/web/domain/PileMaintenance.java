package com.web.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;

/**
* <p>
* 充电桩维护记录表
* </p>
*
* @author admin admin@126.com
*
*/
@Data
@TableName("pile_maintenance")
@ApiModel(value = "PileMaintenance对象", description = "充电桩维护记录表")
public class PileMaintenance implements Serializable {

private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(type = IdType.AUTO)
    private Long id;
    @ApiModelProperty("关联的充电桩ID")
    private Long pileId;
    @ApiModelProperty("维护人员")
    private String maintainer;
    @ApiModelProperty("维护时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "maintenance_time",fill = FieldFill.INSERT)
    private Date maintenanceTime;
    @ApiModelProperty("维护内容")
    private String maintenanceContent;
    @ApiModelProperty("下次维护日期")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "next_maintenance_date",fill = FieldFill.INSERT)
    private Date nextMaintenanceDate;

}
