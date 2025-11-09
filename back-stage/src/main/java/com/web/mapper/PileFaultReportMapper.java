package com.web.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.web.domain.PileFaultReport;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.web.domain.Req.PileFaultReportReq;
import com.web.domain.Resp.PileFaultReportResp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

/**
 * <p>
 * 充电桩故障报备表 Mapper 接口
 * </p>
 */
@Mapper
public interface PileFaultReportMapper extends BaseMapper<PileFaultReport> {

    List<PileFaultReportResp> selectRespList(Page page, @Param("req") PileFaultReportReq req);
}
