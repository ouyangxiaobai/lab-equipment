package com.entity.view;

import com.entity.ShebeidiaoboEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 设备调拨
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
@TableName("shebeidiaobo")
public class ShebeidiaoboView  extends ShebeidiaoboEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShebeidiaoboView(){
	}
 
 	public ShebeidiaoboView(ShebeidiaoboEntity shebeidiaoboEntity){
 	try {
			BeanUtils.copyProperties(this, shebeidiaoboEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
