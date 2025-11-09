package com.web.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.PowerConsumption;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web.domain.Req.PowerConsumptionReq;
import com.web.domain.Resp.PowerConsumptionResp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 用户用电量记录表 Mapper 接口
 * </p>
 */
@Mapper
public interface PowerConsumptionMapper extends BaseMapper<PowerConsumption> {

    List<PowerConsumptionResp> selectRespList(Page page, @Param("req") PowerConsumptionReq req);
}
