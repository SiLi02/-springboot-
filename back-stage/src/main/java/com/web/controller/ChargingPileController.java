package com.web.controller;

import com.web.annotation.IgnoreAuth;
import com.web.domain.Req.ChargingPileReq;
import com.web.utils.PageUtils;
import com.web.utils.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.Arrays;

import com.web.service.ChargingPileService;
import com.web.domain.ChargingPile;

import org.springframework.web.bind.annotation.RestController;
import java.util.Date;

/**
*
* 充电桩信息表
* @author admin admin@126.com
*/
@RestController
@RequestMapping("/chargingPile")
public class ChargingPileController {

@Resource
private ChargingPileService chargingPileService;

    /**
    * 后台分页查询
    * @return
    */
    @PostMapping("/page")
    public Result page(@RequestBody ChargingPileReq req){
        PageUtils page = chargingPileService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 新增
    * @param chargingPile
    * @return
    */
    @PostMapping("/save")
    public Result save(@RequestBody ChargingPile chargingPile ) {
        chargingPileService.save(chargingPile);
        return Result.success();
    }

    /**
    * 修改
    * @param chargingPile
    * @return
    */
    @PostMapping("/update")
    public Result update(@RequestBody ChargingPile chargingPile) {
        chargingPileService.updateById(chargingPile);
        return Result.success();
    }

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @GetMapping("/info/{id}")
    public Result getById(@PathVariable Long id) {
        return Result.success(chargingPileService.info(id));
    }

    /**
    * 根据id删除
    * @param id
    * @return
    */
    @DeleteMapping("/del/{id}")
    public Result delete(@PathVariable Long id){
        return Result.success(chargingPileService.removeById(id));
    }


    /**
    * 批量删除
    * @param ids
    * @return
    */
    @RequestMapping("/del/batch")
    public Result deleteBatch(@RequestBody Long[] ids){
        return Result.success(chargingPileService.removeBatchByIds(Arrays.asList(ids)));
    }

    /**
    * 分页查询
    * @param req
    * @return
    */
    @IgnoreAuth
    @PostMapping("/list")
    public Result list(@RequestBody ChargingPileReq req){
        PageUtils page = chargingPileService.selectPage(req);
        return Result.success(page);
    }

    /**
    * 加载所有
    * @return
    */
    @GetMapping("/loadAll")
    public Result loadAll(){
        return Result.success(chargingPileService.list());
    }




}

