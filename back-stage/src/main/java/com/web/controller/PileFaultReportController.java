package com.web.controller;

import com.web.annotation.IgnoreAuth;
import com.web.domain.Req.PileFaultReportReq;
import com.web.utils.PageUtils;
import com.web.utils.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.Arrays;

import com.web.service.PileFaultReportService;
import com.web.domain.PileFaultReport;

import org.springframework.web.bind.annotation.RestController;
import java.util.Date;

/**
*
* 充电桩故障报备表
* @author admin admin@126.com
*/
@RestController
@RequestMapping("/pileFaultReport")
public class PileFaultReportController {

@Resource
private PileFaultReportService pileFaultReportService;

    /**
    * 后台分页查询
    * @return
    */
    @PostMapping("/page")
    public Result page(@RequestBody PileFaultReportReq req){
        PageUtils page = pileFaultReportService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 新增
    * @param pileFaultReport
    * @return
    */
    @PostMapping("/save")
    public Result save(@RequestBody PileFaultReport pileFaultReport ) {
        pileFaultReportService.save(pileFaultReport);
        return Result.success();
    }

    /**
    * 修改
    * @param pileFaultReport
    * @return
    */
    @PostMapping("/update")
    public Result update(@RequestBody PileFaultReport pileFaultReport) {
        pileFaultReportService.updateById(pileFaultReport);
        return Result.success();
    }

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @GetMapping("/info/{id}")
    public Result getById(@PathVariable Long id) {
        return Result.success(pileFaultReportService.info(id));
    }

    /**
    * 根据id删除
    * @param id
    * @return
    */
    @DeleteMapping("/del/{id}")
    public Result delete(@PathVariable Long id){
        return Result.success(pileFaultReportService.removeById(id));
    }


    /**
    * 批量删除
    * @param ids
    * @return
    */
    @RequestMapping("/del/batch")
    public Result deleteBatch(@RequestBody Long[] ids){
        return Result.success(pileFaultReportService.removeBatchByIds(Arrays.asList(ids)));
    }

    /**
    * 分页查询
    * @param req
    * @return
    */
    @IgnoreAuth
    @PostMapping("/list")
    public Result list(@RequestBody PileFaultReportReq req){
        PageUtils page = pileFaultReportService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 加载所有
    * @return
    */
    @GetMapping("/loadAll")
    public Result loadAll(){
        return Result.success(pileFaultReportService.list());
    }




}

