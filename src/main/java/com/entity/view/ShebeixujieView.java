package com.entity.view;

import com.entity.ShebeixujieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 设备续借
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
@TableName("shebeixujie")
public class ShebeixujieView  extends ShebeixujieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShebeixujieView(){
	}
 
 	public ShebeixujieView(ShebeixujieEntity shebeixujieEntity){
 	try {
			BeanUtils.copyProperties(this, shebeixujieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
