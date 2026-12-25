package com.dao;

import com.entity.ShebeigouzhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeigouzhiVO;
import com.entity.view.ShebeigouzhiView;


/**
 * 设备购置
 * 
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeigouzhiDao extends BaseMapper<ShebeigouzhiEntity> {
	
	List<ShebeigouzhiVO> selectListVO(@Param("ew") Wrapper<ShebeigouzhiEntity> wrapper);
	
	ShebeigouzhiVO selectVO(@Param("ew") Wrapper<ShebeigouzhiEntity> wrapper);
	
	List<ShebeigouzhiView> selectListView(@Param("ew") Wrapper<ShebeigouzhiEntity> wrapper);

	List<ShebeigouzhiView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeigouzhiEntity> wrapper);
	
	ShebeigouzhiView selectView(@Param("ew") Wrapper<ShebeigouzhiEntity> wrapper);
	
}
