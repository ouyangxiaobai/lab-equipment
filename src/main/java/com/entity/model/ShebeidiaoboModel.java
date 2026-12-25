package com.entity.model;

import com.entity.ShebeidiaoboEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 设备调拨
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
public class ShebeidiaoboModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 图片
	 */
	
	private String tupian;
		
	/**
	 * 分类
	 */
	
	private String fenlei;
		
	/**
	 * 调拨地
	 */
	
	private String diaobodi;
		
	/**
	 * 数量
	 */
	
	private Integer shuliang;
		
	/**
	 * 调拨日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date diaoboriqi;
		
	/**
	 * 调拨备注
	 */
	
	private String diaobobeizhu;
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
				
	
	/**
	 * 设置：分类
	 */
	 
	public void setFenlei(String fenlei) {
		this.fenlei = fenlei;
	}
	
	/**
	 * 获取：分类
	 */
	public String getFenlei() {
		return fenlei;
	}
				
	
	/**
	 * 设置：调拨地
	 */
	 
	public void setDiaobodi(String diaobodi) {
		this.diaobodi = diaobodi;
	}
	
	/**
	 * 获取：调拨地
	 */
	public String getDiaobodi() {
		return diaobodi;
	}
				
	
	/**
	 * 设置：数量
	 */
	 
	public void setShuliang(Integer shuliang) {
		this.shuliang = shuliang;
	}
	
	/**
	 * 获取：数量
	 */
	public Integer getShuliang() {
		return shuliang;
	}
				
	
	/**
	 * 设置：调拨日期
	 */
	 
	public void setDiaoboriqi(Date diaoboriqi) {
		this.diaoboriqi = diaoboriqi;
	}
	
	/**
	 * 获取：调拨日期
	 */
	public Date getDiaoboriqi() {
		return diaoboriqi;
	}
				
	
	/**
	 * 设置：调拨备注
	 */
	 
	public void setDiaobobeizhu(String diaobobeizhu) {
		this.diaobobeizhu = diaobobeizhu;
	}
	
	/**
	 * 获取：调拨备注
	 */
	public String getDiaobobeizhu() {
		return diaobobeizhu;
	}
			
}
