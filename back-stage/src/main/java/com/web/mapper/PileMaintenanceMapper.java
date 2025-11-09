package com.web.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.PileMaintenance;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web.domain.Req.PileMaintenanceReq;
import com.web.domain.Resp.PileMaintenanceResp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

/**
 * <p>
 * 充电桩维护记录表 Mapper 接口
 * </p>
 */
@Mapper
public interface PileMaintenanceMapper extends BaseMapper<PileMaintenance> {

    List<PileMaintenanceResp> selectRespList(Page page, @Param("req") PileMaintenanceReq req);
}
