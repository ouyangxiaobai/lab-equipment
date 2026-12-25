package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeidiaoboEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeidiaoboVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeidiaoboView;


/**
 * 设备调拨
 *
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeidiaoboService extends IService<ShebeidiaoboEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeidiaoboVO> selectListVO(Wrapper<ShebeidiaoboEntity> wrapper);
   	
   	ShebeidiaoboVO selectVO(@Param("ew") Wrapper<ShebeidiaoboEntity> wrapper);
   	
   	List<ShebeidiaoboView> selectListView(Wrapper<ShebeidiaoboEntity> wrapper);
   	
   	ShebeidiaoboView selectView(@Param("ew") Wrapper<ShebeidiaoboEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeidiaoboEntity> wrapper);
   	
}

