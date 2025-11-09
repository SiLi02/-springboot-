package com.web.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
* <p>
* 充电桩信息表
* </p>
*
* @author admin admin@126.com
*
*/
@Data
@TableName("charging_pile")
@ApiModel(value = "ChargingPile对象", description = "充电桩信息表")
public class ChargingPile implements Serializable {

private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(type = IdType.AUTO)
    private Long id;
    @ApiModelProperty("充电桩编号")
    private String pileCode;
    @ApiModelProperty("电压V")
    private String voltage;
    @ApiModelProperty("电流A")
    private String curren;
    @ApiModelProperty("功率kW")
    private String power;
    @ApiModelProperty("运行状态故障/充电中/空闲")
    private String status;
    @ApiModelProperty("安装位置")
    private String location;
    @ApiModelProperty("创建时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    private Date createTime;
    @ApiModelProperty("更新时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time",fill = FieldFill.INSERT)
    private Date updateTime;


}
