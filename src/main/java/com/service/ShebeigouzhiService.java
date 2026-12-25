package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeigouzhiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeigouzhiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeigouzhiView;


/**
 * 设备购置
 *
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeigouzhiService extends IService<ShebeigouzhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeigouzhiVO> selectListVO(Wrapper<ShebeigouzhiEntity> wrapper);
   	
   	ShebeigouzhiVO selectVO(@Param("ew") Wrapper<ShebeigouzhiEntity> wrapper);
   	
   	List<ShebeigouzhiView> selectListView(Wrapper<ShebeigouzhiEntity> wrapper);
   	
   	ShebeigouzhiView selectView(@Param("ew") Wrapper<ShebeigouzhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeigouzhiEntity> wrapper);
   	
}

