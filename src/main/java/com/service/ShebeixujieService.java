package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ShebeixujieEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ShebeixujieVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ShebeixujieView;


/**
 * 设备续借
 *
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeixujieService extends IService<ShebeixujieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShebeixujieVO> selectListVO(Wrapper<ShebeixujieEntity> wrapper);
   	
   	ShebeixujieVO selectVO(@Param("ew") Wrapper<ShebeixujieEntity> wrapper);
   	
   	List<ShebeixujieView> selectListView(Wrapper<ShebeixujieEntity> wrapper);
   	
   	ShebeixujieView selectView(@Param("ew") Wrapper<ShebeixujieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShebeixujieEntity> wrapper);
   	
}

