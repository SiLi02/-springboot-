package com.web.domain.Resp;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
* <p>
* 充电桩故障报备表返回对象
* </p>
*
* @author admin admin@126.com
*
*/
@Data
public class PileFaultReportResp implements Serializable {

private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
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
    private Date reportTime;


    @ApiModelProperty("处理状态待处理/已处理/已取消")
    private String status;


    @ApiModelProperty("处理结果")
    private String processResult;


    @ApiModelProperty("处理时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date processTime;



}
