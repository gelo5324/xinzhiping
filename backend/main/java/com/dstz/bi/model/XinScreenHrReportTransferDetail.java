package com.dstz.bi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 员工管理-人员调动明细表
 * @author rorschachy
 * @version 1.0
 * @date 2025/10/27 14:32
 */
@Data
@TableName("xin_screen_hr_report_transfer_detail")
public class XinScreenHrReportTransferDetail {
  
  /**
   * 主键
   */
  @TableId(value = "id_", type = IdType.ASSIGN_ID)
  private String id;
  
  /**
   * 调出项目/部门
   */
  @TableField("project_name_out_")
  private String projectNameOut;
  
  /**
   * 调出岗位
   */
  @TableField("position_out_")
  private String positionOut;
  
  /**
   * 调入项目/部门
   */
  @TableField("project_name_in_")
  private String projectNameIn;
  
  /**
   * 调入岗位
   */
  @TableField("position_in_")
  private String positionIn;
  
  /**
   * 姓名
   */
  @TableField("name_")
  private String name;
  
  /**
   * 调动时间
   */
  @TableField("move_date_")
  private Date moveDate;
  
  /**
   * 岗位级别
   */
  @TableField("level_")
  private String level;
  
  /**
   * 调出区域公司
   */
  @TableField("regional_company_out_")
  private String regionalCompanyOut;
  
  /**
   * 调出城市公司
   */
  @TableField("city_company_out_")
  private String cityCompanyOut;
  
  /**
   * 调出所属大区
   */
  @TableField("project_region_out_")
  private String projectRegionOut;
  
  /**
   * 调入区域公司
   */
  @TableField("regional_company_in_")
  private String regionalCompanyIn;
  
  /**
   * 调入城市公司
   */
  @TableField("city_company_in_")
  private String cityCompanyIn;
  
  /**
   * 调入所属大区
   */
  @TableField("project_region_in_")
  private String projectRegionIn;
  
  /**
   * 操作人
   */
  @TableField("fr_username_")
  private String frUsername;
  
  /**
   * 操作时间
   */
  @TableField("fr_datetime_")
  private Date frDatetime;
  
  /**
   * 身份证号
   */
  @TableField("idcard_")
  private String idcard;
  
  /**
   * 调出项目Id
   */
  @TableField("project_id_out_")
  private String projectIdOut;
  
  /**
   * 调入项目id
   */
  @TableField("project_id_in_")
  private String projectIdIn;
  
}
