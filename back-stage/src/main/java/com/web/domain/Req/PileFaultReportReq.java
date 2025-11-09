package com.web.domain.Req;

import io.swagger.annotations.ApiModelProperty;
import com.web.utils.PageInfo;
import lombok.Data;
import java.util.Date;

/**
* 充电桩故障报备表
*/
@Data
public class PileFaultReportReq extends PageInfo {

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
    private String reportTime;
    @ApiModelProperty("处理状态待处理/已处理/已取消")
    private String status;
    @ApiModelProperty("处理结果")
    private String processResult;

    public PageInfo getPageInfo() {
        return this;
    }

}
