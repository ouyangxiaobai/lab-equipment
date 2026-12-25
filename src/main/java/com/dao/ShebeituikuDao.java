package com.dao;

import com.entity.ShebeituikuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeituikuVO;
import com.entity.view.ShebeituikuView;


/**
 * 设备退库
 * 
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeituikuDao extends BaseMapper<ShebeituikuEntity> {
	
	List<ShebeituikuVO> selectListVO(@Param("ew") Wrapper<ShebeituikuEntity> wrapper);
	
	ShebeituikuVO selectVO(@Param("ew") Wrapper<ShebeituikuEntity> wrapper);
	
	List<ShebeituikuView> selectListView(@Param("ew") Wrapper<ShebeituikuEntity> wrapper);

	List<ShebeituikuView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeituikuEntity> wrapper);
	
	ShebeituikuView selectView(@Param("ew") Wrapper<ShebeituikuEntity> wrapper);
	
}
