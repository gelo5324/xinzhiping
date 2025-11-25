package com.dstz.bi.model;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/11/5 10:53
 */

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 租售美居房屋换手报装统计
 * @author rorschachy
 * @Date 2025/11/5 10:53
 */
@Data
@TableName("xin_screen_house_customer_change_examine")
public class XinScreenHouseCustomerChangeExamine {
  
  /**
   * 主键
   */
  @TableId(value = "id_", type = IdType.NONE)
  private String id;
  
  /**
   * 考核年份
   */
  @TableField("year_")
  private Date year;
  
  /**
   * 已添加考核项目数量
   */
  @TableField("examine_number_")
  private Double examineNumber;
  
  /**
   * 更新人
   */
  @TableField("update_by_")
  private String updateBy;
  
  /**
   * 更新时间
   */
  @TableField("update_time_")
  private Date updateTime;
  
  /**
   * 创建人
   */
  @TableField("create_by_")
  private String createBy;
  
  /**
   * 创建时间
   */
  @TableField("create_time_")
  private Date createTime;
  
  /**
   * 类型
   */
  @TableField("type_")
  private String type;
}