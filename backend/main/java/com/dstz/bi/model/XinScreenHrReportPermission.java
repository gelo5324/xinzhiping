package com.dstz.bi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 员工管理-人事异动周报权限表
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/18 17:56
 */
@Data
@TableName("xin_screen_hr_report_permission")
public class XinScreenHrReportPermission {
  
  /** 主键 */
  @TableId(value = "id_", type = IdType.NONE)
  private String id;
  
  /** 区域公司 */
  @TableField("regional_company_")
  private String regionalCompany;
  
  /** 城市公司 */
  @TableField("city_company_")
  private String cityCompany;
  
  /** 所属大区 */
  @TableField("project_region_")
  private String projectRegion;
  
  /** 项目ID */
  @TableField("project_id_")
  private String projectId;
  
  /** 项目名称 */
  @TableField("projectname_")
  private String projectName;
  
  /** 所属人事名称 */
  @TableField("user_name_")
  private String userName;
  
  /** 修改时间 */
  @TableField("update_time_")
  private Date updateTime;
  
  /** 修改人 */
  @TableField("update_name_")
  private String updateName;
  
}
