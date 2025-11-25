package com.dstz.bi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 员工管理-项目人员编制
 * 业务模块说明：员工管理-项目人员编制
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/27 16:05
 */
@Data
@TableName("xin_screen_hr_report_project_formation")
public class XinScreenHrReportProjectFormation {
  
  
  /** 主键 */
  @TableId(value = "id_", type = IdType.NONE)
  private String id;
  
  /** 物业公司 */
  @TableField("belong_")
  private String belong;
  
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
  
  /** 项目名称/部门 */
  @TableField("project_name_")
  private String projectName;
  
  /** 职位 */
  @TableField("position_")
  private String position;
  
  /** 年份 */
  @TableField("year_")
  private Double year;
  
  /** 编制人数 */
  @TableField("formation_num_")
  private Double formationNum;
  
  /** 现有人数 */
  @TableField("now_num_")
  private Double nowNum;
  
  /** 岗位级别包括主管级以上、一般管理人员、基层人员 */
  @TableField("level_")
  private String level;
  
}
