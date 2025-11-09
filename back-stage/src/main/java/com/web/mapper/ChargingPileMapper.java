package com.web.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.ChargingPile;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web.domain.Req.ChargingPileReq;
import com.web.domain.Resp.ChargingPileResp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

/**
 * <p>
 * 充电桩信息表 Mapper 接口
 * </p>
 */
@Mapper
public interface ChargingPileMapper extends BaseMapper<ChargingPile> {

    List<ChargingPileResp> selectRespList(Page page, @Param("req") ChargingPileReq req);

}
