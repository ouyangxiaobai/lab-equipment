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


import com.dao.ShebeigouzhiDao;
import com.entity.ShebeigouzhiEntity;
import com.service.ShebeigouzhiService;
import com.entity.vo.ShebeigouzhiVO;
import com.entity.view.ShebeigouzhiView;

@Service("shebeigouzhiService")
public class ShebeigouzhiServiceImpl extends ServiceImpl<ShebeigouzhiDao, ShebeigouzhiEntity> implements ShebeigouzhiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeigouzhiEntity> page = this.selectPage(
                new Query<ShebeigouzhiEntity>(params).getPage(),
                new EntityWrapper<ShebeigouzhiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeigouzhiEntity> wrapper) {
		  Page<ShebeigouzhiView> page =new Query<ShebeigouzhiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ShebeigouzhiVO> selectListVO(Wrapper<ShebeigouzhiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeigouzhiVO selectVO(Wrapper<ShebeigouzhiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeigouzhiView> selectListView(Wrapper<ShebeigouzhiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeigouzhiView selectView(Wrapper<ShebeigouzhiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}
