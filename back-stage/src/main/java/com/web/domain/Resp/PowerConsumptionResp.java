package com.web.domain.Resp;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
* <p>
* 用户用电量记录表返回对象
* </p>
*
* @author admin admin@126.com
*
*/
@Data
public class PowerConsumptionResp implements Serializable {

private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    private Long id;


    @ApiModelProperty("用户ID")
    private Long userId;


    @ApiModelProperty("充电桩ID")
    private Long pileId;


    @ApiModelProperty("用电量度")
    private BigDecimal consumption;


    @ApiModelProperty("充电开始时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;


    @ApiModelProperty("充电结束时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;


    @ApiModelProperty("记录创建时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;



}
