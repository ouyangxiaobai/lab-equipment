package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeituikuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeituikuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeituikuView;


/**
 * 设备退库
 *
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeituikuService extends IService<ShebeituikuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeituikuVO> selectListVO(Wrapper<ShebeituikuEntity> wrapper);
   	
   	ShebeituikuVO selectVO(@Param("ew") Wrapper<ShebeituikuEntity> wrapper);
   	
   	List<ShebeituikuView> selectListView(Wrapper<ShebeituikuEntity> wrapper);
   	
   	ShebeituikuView selectView(@Param("ew") Wrapper<ShebeituikuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeituikuEntity> wrapper);
   	
}

