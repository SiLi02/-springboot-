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
* 充电桩故障报备表
* </p>
*
* @author admin admin@126.com
*
*/
@Data
@TableName("pile_fault_report")
@ApiModel(value = "PileFaultReport对象", description = "充电桩故障报备表")
public class PileFaultReport implements Serializable {

private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(type = IdType.AUTO)
    private Long id;
    @ApiModelProperty("关联的充电桩ID")
    private Long pileId;
    @ApiModelProperty("报备人姓名")
    private String reporterName;
    @ApiModelProperty("联系电话")
    private String contactPhone;
    @ApiModelProperty("故障描述")
    private String faultDescription;
    @ApiModelProperty("报备时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "report_time",fill = FieldFill.INSERT)
    private Date reportTime;
    @ApiModelProperty("处理状态待处理/已处理/已取消")
    private String status;
    @ApiModelProperty("处理结果")
    private String processResult;
    @ApiModelProperty("处理时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "process_time",fill = FieldFill.INSERT)
    private Date processTime;

}
