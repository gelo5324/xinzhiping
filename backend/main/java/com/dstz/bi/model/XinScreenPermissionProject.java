package com.dstz.bi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户项目权限表
 * @author rorschachy
 * @version 1.0
 * @date 2025/5/6 14:41
 */
@Data
@TableName("xin_screen_permission_project")
public class XinScreenPermissionProject {
  
  @TableId(value = "id_", type = IdType.ASSIGN_ID)
  private String id;
  
  /**
   * 项目名称
   */
  @TableField("project_name_")
  private String projectName;
  
  /**
   * 所属大区
   */
  @TableField("project_region_")
  private String projectRegion;
  
  /**
   * 区域公司
   */
  @TableField("regional_company_")
  private String regionalCompany;
  
  /**
   * 城市公司
   */
  @TableField("city_company_")
  private String cityCompany;
  
  /**
   * 地市公司
   */
  @TableField("prefectural_company_")
  private String prefecturalCompany;
  
  /**
   * 省份
   */
  @TableField("province_")
  private String province;
  
  /**
   * 城市
   */
  @TableField("city_")
  private String city;
  
  /**
   * 区县
   */
  @TableField("county_")
  private String county;
  
  /**
   * 物业费组织别名
   */
  @TableField("project_alias_property_")
  private String projectAliasProperty;
  
  /**
   * 物业费城市公司
   */
  @TableField("city_company_alias_property_")
  private String cityCompanyAliasProperty;
  
  /**
   * 物业费组织别名
   */
  @TableField("project_alias_400_")
  private String projectAlias400;
  
  @TableField("order_by_")
  private Double orderBy;
  
  
}
