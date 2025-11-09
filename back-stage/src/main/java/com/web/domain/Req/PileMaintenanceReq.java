package com.web.domain.Req;

import io.swagger.annotations.ApiModelProperty;
import com.web.utils.PageInfo;
import lombok.Data;
import java.util.Date;

/**
* 充电桩维护记录表
*/
@Data
public class PileMaintenanceReq extends PageInfo {

    @ApiModelProperty("关联的充电桩ID")
    private Long pileId;
    @ApiModelProperty("维护人员")
    private String maintainer;
    @ApiModelProperty("维护内容")
    private String maintenanceContent;

    public PageInfo getPageInfo() {
        return this;
    }

}
