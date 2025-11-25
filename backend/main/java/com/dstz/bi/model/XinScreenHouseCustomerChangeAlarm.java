package com.dstz.bi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.Date;


/**
 * 租售美居房屋换手报装预警
 *
 * @author rorschachy
 * @since 2025-11-10
 */
@Data
@TableName("xin_screen_house_customer_change_alarm")
public class XinScreenHouseCustomerChangeAlarm {
  
  /**
   * 主键
   */
  @TableId(value = "id_", type = IdType.NONE)
  private String id;
  
  /**
   * 预警信息
   */
  @TableField("alarm_message_")
  private String alarmMessage;
  
  /**
   * 预警项目
   */
  @TableField("project_name_")
  private String projectName;
  
  /**
   * 预警周期
   */
  @TableField("period_")
  private Date period;
  
  /**
   * 预警通知人
   */
  @TableField("alarm_user_")
  private String alarmUser;
  
  /**
   * 预警通知人ID
   */
  @TableField("alarm_user_id_")
  private String alarmUserId;
  
  /**
   * 预警值
   */
  @TableField("alarm_value_")
  private Double alarmValue;
  
  /**
   * 实际值
   */
  @TableField("actual_value_")
  private Double actualValue;
  
  /**
   * 创建时间
   */
  @TableField("create_time_")
  private Date createTime;
  
  /**
   * 更新时间
   */
  @TableField("updatetime_")
  private Date updatetime;
  
  /**
   * 预警推送状态0成功1失败
   */
  @TableField("alarm_satus_")
  private String alarmStatus;
  
  /**
   * 微信返回信息
   */
  @TableField("wx_result_")
  private String wxResult;
  
  
  /**
   * 预警类型
   */
  @TableField("alarm_type_")
  private String alarmType;
  
  /**
   * 业务类型
   */
  @TableField("business_type_")
  private String businessType;
  
}
