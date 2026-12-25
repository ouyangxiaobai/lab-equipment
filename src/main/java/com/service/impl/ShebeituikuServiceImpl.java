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


import com.dao.ShebeituikuDao;
import com.entity.ShebeituikuEntity;
import com.service.ShebeituikuService;
import com.entity.vo.ShebeituikuVO;
import com.entity.view.ShebeituikuView;

@Service("shebeituikuService")
public class ShebeituikuServiceImpl extends ServiceImpl<ShebeituikuDao, ShebeituikuEntity> implements ShebeituikuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeituikuEntity> page = this.selectPage(
                new Query<ShebeituikuEntity>(params).getPage(),
                new EntityWrapper<ShebeituikuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeituikuEntity> wrapper) {
		  Page<ShebeituikuView> page =new Query<ShebeituikuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ShebeituikuVO> selectListVO(Wrapper<ShebeituikuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeituikuVO selectVO(Wrapper<ShebeituikuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeituikuView> selectListView(Wrapper<ShebeituikuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeituikuView selectView(Wrapper<ShebeituikuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}
