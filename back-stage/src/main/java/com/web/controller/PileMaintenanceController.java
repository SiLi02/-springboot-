package com.web.controller;

import com.web.annotation.IgnoreAuth;
import com.web.domain.Req.PileMaintenanceReq;
import com.web.utils.PageUtils;
import com.web.utils.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.Arrays;

import com.web.service.PileMaintenanceService;
import com.web.domain.PileMaintenance;

import org.springframework.web.bind.annotation.RestController;
import java.util.Date;

/**
*
* 充电桩维护记录表
* @author admin admin@126.com
*/
@RestController
@RequestMapping("/pileMaintenance")
public class PileMaintenanceController {

@Resource
private PileMaintenanceService pileMaintenanceService;

    /**
    * 后台分页查询
    * @return
    */
    @PostMapping("/page")
    public Result page(@RequestBody PileMaintenanceReq req){
        PageUtils page = pileMaintenanceService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 新增
    * @param pileMaintenance
    * @return
    */
    @PostMapping("/save")
    public Result save(@RequestBody PileMaintenance pileMaintenance ) {
        pileMaintenanceService.save(pileMaintenance);
        return Result.success();
    }

    /**
    * 修改
    * @param pileMaintenance
    * @return
    */
    @PostMapping("/update")
    public Result update(@RequestBody PileMaintenance pileMaintenance) {
        pileMaintenanceService.updateById(pileMaintenance);
        return Result.success();
    }

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @GetMapping("/info/{id}")
    public Result getById(@PathVariable Long id) {
        return Result.success(pileMaintenanceService.info(id));
    }

    /**
    * 根据id删除
    * @param id
    * @return
    */
    @DeleteMapping("/del/{id}")
    public Result delete(@PathVariable Long id){
        return Result.success(pileMaintenanceService.removeById(id));
    }


    /**
    * 批量删除
    * @param ids
    * @return
    */
    @RequestMapping("/del/batch")
    public Result deleteBatch(@RequestBody Long[] ids){
        return Result.success(pileMaintenanceService.removeBatchByIds(Arrays.asList(ids)));
    }

    /**
    * 分页查询
    * @param req
    * @return
    */
    @IgnoreAuth
    @PostMapping("/list")
    public Result list(@RequestBody PileMaintenanceReq req){
        PageUtils page = pileMaintenanceService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 加载所有
    * @return
    */
    @GetMapping("/loadAll")
    public Result loadAll(){
        return Result.success(pileMaintenanceService.list());
    }




}

