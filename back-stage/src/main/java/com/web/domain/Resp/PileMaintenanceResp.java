package com.web.domain.Resp;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
* <p>
* 充电桩维护记录表返回对象
* </p>
*
* @author admin admin@126.com
*
*/
@Data
public class PileMaintenanceResp implements Serializable {

private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    private Long id;


    @ApiModelProperty("关联的充电桩ID")
    private Long pileId;


    @ApiModelProperty("维护人员")
    private String maintainer;


    @ApiModelProperty("维护时间")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date maintenanceTime;


    @ApiModelProperty("维护内容")
    private String maintenanceContent;


    @ApiModelProperty("下次维护日期")
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date nextMaintenanceDate;



}
