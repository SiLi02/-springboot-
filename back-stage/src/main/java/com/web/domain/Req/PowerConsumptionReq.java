package com.web.domain.Req;

import io.swagger.annotations.ApiModelProperty;
import com.web.utils.PageInfo;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

/**
* 用户用电量记录表
*/
@Data
public class PowerConsumptionReq extends PageInfo {

    @ApiModelProperty("主键")
    private Long id;
    @ApiModelProperty("用户ID")
    private Long userId;
    @ApiModelProperty("充电桩ID")
    private Long pileId;
    @ApiModelProperty("用电量度")
    private BigDecimal consumption;
    @ApiModelProperty("充电开始时间")
    private String startTime;
    @ApiModelProperty("充电结束时间")
    private String endTime;

    public PageInfo getPageInfo() {
        return this;
    }

}
