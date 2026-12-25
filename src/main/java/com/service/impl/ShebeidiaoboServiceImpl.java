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


import com.dao.ShebeidiaoboDao;
import com.entity.ShebeidiaoboEntity;
import com.service.ShebeidiaoboService;
import com.entity.vo.ShebeidiaoboVO;
import com.entity.view.ShebeidiaoboView;

@Service("shebeidiaoboService")
public class ShebeidiaoboServiceImpl extends ServiceImpl<ShebeidiaoboDao, ShebeidiaoboEntity> implements ShebeidiaoboService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShebeidiaoboEntity> page = this.selectPage(
                new Query<ShebeidiaoboEntity>(params).getPage(),
                new EntityWrapper<ShebeidiaoboEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShebeidiaoboEntity> wrapper) {
		  Page<ShebeidiaoboView> page =new Query<ShebeidiaoboView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ShebeidiaoboVO> selectListVO(Wrapper<ShebeidiaoboEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShebeidiaoboVO selectVO(Wrapper<ShebeidiaoboEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShebeidiaoboView> selectListView(Wrapper<ShebeidiaoboEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShebeidiaoboView selectView(Wrapper<ShebeidiaoboEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}
