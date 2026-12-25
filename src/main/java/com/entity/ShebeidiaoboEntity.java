package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 设备调拨
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2021-02-23 16:09:28
 */
@TableName("shebeidiaobo")
public class ShebeidiaoboEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShebeidiaoboEntity() {
		
	}
	
	public ShebeidiaoboEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 设备名称
	 */
					
	private String shebeimingcheng;
	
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
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date diaoboriqi;
	
	/**
	 * 调拨备注
	 */
					
	private String diaobobeizhu;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：设备名称
	 */
	public void setShebeimingcheng(String shebeimingcheng) {
		this.shebeimingcheng = shebeimingcheng;
	}
	/**
	 * 获取：设备名称
	 */
	public String getShebeimingcheng() {
		return shebeimingcheng;
	}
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
