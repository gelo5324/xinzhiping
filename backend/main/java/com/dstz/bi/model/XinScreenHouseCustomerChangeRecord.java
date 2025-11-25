package com.dstz.bi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 租售美居房屋换手报装明细
 * @author rorschachy
 * @version 1.0
 * @date 2025/11/5 10:57
 */
@Data
@TableName("xin_screen_house_customer_change_record")
public class XinScreenHouseCustomerChangeRecord {
  
  /**
   * 主键
   */
  @TableId(value = "id_", type = IdType.NONE)
  private String id;
  
  /**
   * 战区
   */
  @TableField("region_")
  private String region;
  
  /**
   * 项目名称
   */
  @TableField("project_name_")
  private String projectName;
  
  /**
   * 门店
   */
  @TableField("store_")
  private String store;
  
  /**
   * 乐软项目名
   */
  @TableField("lr_project_name_")
  private String lrProjectName;
  
  /**
   * 户数
   */
  @TableField("household_count_")
  private String householdCount;
  
  /**
   * 年度预估换手率
   */
  @TableField("year_estimate_andover_rate_")
  private Double yearEstimateAndoverRate;
  
  /**
   * 年度换手套数
   */
  @TableField("year_andover_count_")
  private Double yearAndoverCount;
  
  /**
   * 月度最低换手套数
   */
  @TableField("year_min_andover_count_")
  private Double yearMinAndoverCount;
  
  /**
   * 预警通知人
   */
  @TableField("notifier_user_")
  private String notifierUser;
  
  /**
   * 预警通知人ID
   */
  @TableField("notifier_user_id_")
  private String notifierUserId;
  
  /**
   * 类型
   */
  @TableField("type_")
  private String type;
  
  /**
   * 考核ID
   */
  @TableField("examine_id_")
  private String examineId;
}
