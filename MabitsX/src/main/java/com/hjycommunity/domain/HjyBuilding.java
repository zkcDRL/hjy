package com.hjycommunity.domain;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.math.BigDecimal;
import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.validator.constraints.Length;

/**
* 楼栋 
* @TableName hjy_building
*/
public class HjyBuilding implements Serializable {

    /**
    * 楼栋id
    */
    @ApiModelProperty("楼栋id")
    private Long buildingId;
    /**
    * 楼栋名称
    */
    @Size(max= 32,message="编码长度不能超过32")
    @ApiModelProperty("楼栋名称")
    @Length(max= 32,message="编码长度不能超过32")
    private String buildingName;
    /**
    * 楼栋编码
    */
    @Size(max= 32,message="编码长度不能超过32")
    @ApiModelProperty("楼栋编码")
    @Length(max= 32,message="编码长度不能超过32")
    private String buildingCode;
    /**
    * 楼栋面积
    */
    @ApiModelProperty("楼栋面积")
    private BigDecimal buildingAcreage;
    /**
    * 小区id
    */
    @ApiModelProperty("小区id")
    private Long communityId;
    /**
    * 创建者
    */
    @Size(max= 32,message="编码长度不能超过32")
    @ApiModelProperty("创建者")
    @Length(max= 32,message="编码长度不能超过32")
    private String createBy;
    /**
    * 创建时间
    */
    @ApiModelProperty("创建时间")
    private Date createTime;
    /**
    * 更新者
    */
    @Size(max= 32,message="编码长度不能超过32")
    @ApiModelProperty("更新者")
    @Length(max= 32,message="编码长度不能超过32")
    private String updateBy;
    /**
    * 更新时间
    */
    @ApiModelProperty("更新时间")
    private Date updateTime;
    /**
    * 备注
    */
    @Size(max= 1024,message="编码长度不能超过1024")
    @ApiModelProperty("备注")
    @Length(max= 1,024,message="编码长度不能超过1,024")
    private String remark;

    /**
    * 楼栋id
    */
    private void setBuildingId(Long buildingId){
    this.buildingId = buildingId;
    }

    /**
    * 楼栋名称
    */
    private void setBuildingName(String buildingName){
    this.buildingName = buildingName;
    }

    /**
    * 楼栋编码
    */
    private void setBuildingCode(String buildingCode){
    this.buildingCode = buildingCode;
    }

    /**
    * 楼栋面积
    */
    private void setBuildingAcreage(BigDecimal buildingAcreage){
    this.buildingAcreage = buildingAcreage;
    }

    /**
    * 小区id
    */
    private void setCommunityId(Long communityId){
    this.communityId = communityId;
    }

    /**
    * 创建者
    */
    private void setCreateBy(String createBy){
    this.createBy = createBy;
    }

    /**
    * 创建时间
    */
    private void setCreateTime(Date createTime){
    this.createTime = createTime;
    }

    /**
    * 更新者
    */
    private void setUpdateBy(String updateBy){
    this.updateBy = updateBy;
    }

    /**
    * 更新时间
    */
    private void setUpdateTime(Date updateTime){
    this.updateTime = updateTime;
    }

    /**
    * 备注
    */
    private void setRemark(String remark){
    this.remark = remark;
    }


    /**
    * 楼栋id
    */
    private Long getBuildingId(){
    return this.buildingId;
    }

    /**
    * 楼栋名称
    */
    private String getBuildingName(){
    return this.buildingName;
    }

    /**
    * 楼栋编码
    */
    private String getBuildingCode(){
    return this.buildingCode;
    }

    /**
    * 楼栋面积
    */
    private BigDecimal getBuildingAcreage(){
    return this.buildingAcreage;
    }

    /**
    * 小区id
    */
    private Long getCommunityId(){
    return this.communityId;
    }

    /**
    * 创建者
    */
    private String getCreateBy(){
    return this.createBy;
    }

    /**
    * 创建时间
    */
    private Date getCreateTime(){
    return this.createTime;
    }

    /**
    * 更新者
    */
    private String getUpdateBy(){
    return this.updateBy;
    }

    /**
    * 更新时间
    */
    private Date getUpdateTime(){
    return this.updateTime;
    }

    /**
    * 备注
    */
    private String getRemark(){
    return this.remark;
    }

}
