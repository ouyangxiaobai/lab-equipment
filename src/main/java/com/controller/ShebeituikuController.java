package com.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.ShebeituikuEntity;
import com.entity.view.ShebeituikuView;

import com.service.ShebeituikuService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.CommonUtil;


/**
 * 设备退库
 * 后端接口
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
@RestController
@RequestMapping("/shebeituiku")
public class ShebeituikuController {
    @Autowired
    private ShebeituikuService shebeituikuService;
    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShebeituikuEntity shebeituiku, HttpServletRequest request){
        EntityWrapper<ShebeituikuEntity> ew = new EntityWrapper<ShebeituikuEntity>();
		PageUtils page = shebeituikuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeituiku), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShebeituikuEntity shebeituiku, HttpServletRequest request){
        EntityWrapper<ShebeituikuEntity> ew = new EntityWrapper<ShebeituikuEntity>();
		PageUtils page = shebeituikuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shebeituiku), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShebeituikuEntity shebeituiku){
       	EntityWrapper<ShebeituikuEntity> ew = new EntityWrapper<ShebeituikuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shebeituiku, "shebeituiku")); 
        return R.ok().put("data", shebeituikuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShebeituikuEntity shebeituiku){
        EntityWrapper< ShebeituikuEntity> ew = new EntityWrapper< ShebeituikuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shebeituiku, "shebeituiku")); 
		ShebeituikuView shebeituikuView =  shebeituikuService.selectView(ew);
		return R.ok("查询设备退库成功").put("data", shebeituikuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShebeituikuEntity shebeituiku = shebeituikuService.selectById(id);
        return R.ok().put("data", shebeituiku);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShebeituikuEntity shebeituiku = shebeituikuService.selectById(id);
        return R.ok().put("data", shebeituiku);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShebeituikuEntity shebeituiku, HttpServletRequest request){
    	shebeituiku.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shebeituiku);
        shebeituikuService.insert(shebeituiku);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShebeituikuEntity shebeituiku, HttpServletRequest request){
    	shebeituiku.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shebeituiku);
        shebeituikuService.insert(shebeituiku);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody ShebeituikuEntity shebeituiku, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shebeituiku);
        shebeituikuService.updateById(shebeituiku);//全部更新
        return R.ok();
    }
    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shebeituikuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 提醒接口
     */
	@RequestMapping("/remind/{columnName}/{type}")
	public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request, 
						 @PathVariable("type") String type,@RequestParam Map<String, Object> map) {
		map.put("column", columnName);
		map.put("type", type);
		
		if(type.equals("2")) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			Date remindStartDate = null;
			Date remindEndDate = null;
			if(map.get("remindstart")!=null) {
				Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
				c.setTime(new Date()); 
				c.add(Calendar.DAY_OF_MONTH,remindStart);
				remindStartDate = c.getTime();
				map.put("remindstart", sdf.format(remindStartDate));
			}
			if(map.get("remindend")!=null) {
				Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
				c.setTime(new Date());
				c.add(Calendar.DAY_OF_MONTH,remindEnd);
				remindEndDate = c.getTime();
				map.put("remindend", sdf.format(remindEndDate));
			}
		}
		
		Wrapper<ShebeituikuEntity> wrapper = new EntityWrapper<ShebeituikuEntity>();
		if(map.get("remindstart")!=null) {
			wrapper.ge(columnName, map.get("remindstart"));
		}
		if(map.get("remindend")!=null) {
			wrapper.le(columnName, map.get("remindend"));
		}


		int count = shebeituikuService.selectCount(wrapper);
		return R.ok().put("count", count);
	}
	


}
