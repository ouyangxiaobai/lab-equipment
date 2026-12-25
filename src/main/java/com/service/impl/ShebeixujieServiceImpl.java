package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ShebeixujieDao;
import com.entity.ShebeixujieEntity;
import com.service.ShebeixujieService;
import com.entity.vo.ShebeixujieVO;
import com.entity.view.ShebeixujieView;

@Service("shebeixujieService")
public class ShebeixujieServiceImpl extends ServiceImpl<ShebeixujieDao, ShebeixujieEntity> implements ShebeixujieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeixujieEntity> page = this.selectPage(
                new Query<ShebeixujieEntity>(params).getPage(),
                new EntityWrapper<ShebeixujieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeixujieEntity> wrapper) {
		  Page<ShebeixujieView> page =new Query<ShebeixujieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ShebeixujieVO> selectListVO(Wrapper<ShebeixujieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeixujieVO selectVO(Wrapper<ShebeixujieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeixujieView> selectListView(Wrapper<ShebeixujieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeixujieView selectView(Wrapper<ShebeixujieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}
