package com.web.domain.Req;

import io.swagger.annotations.ApiModelProperty;
import com.web.utils.PageInfo;
import lombok.Data;
import java.util.Date;

/**
* 充电桩信息表
*/
@Data
public class ChargingPileReq extends PageInfo {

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

    public PageInfo getPageInfo() {
        return this;
    }

}
