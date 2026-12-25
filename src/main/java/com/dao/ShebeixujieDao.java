package com.dao;

import com.entity.ShebeixujieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeixujieVO;
import com.entity.view.ShebeixujieView;


/**
 * 设备续借
 * 
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeixujieDao extends BaseMapper<ShebeixujieEntity> {
	
	List<ShebeixujieVO> selectListVO(@Param("ew") Wrapper<ShebeixujieEntity> wrapper);
	
	ShebeixujieVO selectVO(@Param("ew") Wrapper<ShebeixujieEntity> wrapper);
	
	List<ShebeixujieView> selectListView(@Param("ew") Wrapper<ShebeixujieEntity> wrapper);

	List<ShebeixujieView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeixujieEntity> wrapper);
	
	ShebeixujieView selectView(@Param("ew") Wrapper<ShebeixujieEntity> wrapper);
	
}
