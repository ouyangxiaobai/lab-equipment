package com.dao;

import com.entity.ShebeidiaoboEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ShebeidiaoboVO;
import com.entity.view.ShebeidiaoboView;


/**
 * 设备调拨
 * 
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public interface ShebeidiaoboDao extends BaseMapper<ShebeidiaoboEntity> {
	
	List<ShebeidiaoboVO> selectListVO(@Param("ew") Wrapper<ShebeidiaoboEntity> wrapper);
	
	ShebeidiaoboVO selectVO(@Param("ew") Wrapper<ShebeidiaoboEntity> wrapper);
	
	List<ShebeidiaoboView> selectListView(@Param("ew") Wrapper<ShebeidiaoboEntity> wrapper);

	List<ShebeidiaoboView> selectListView(Pagination page,@Param("ew") Wrapper<ShebeidiaoboEntity> wrapper);
	
	ShebeidiaoboView selectView(@Param("ew") Wrapper<ShebeidiaoboEntity> wrapper);
	
}
