package com.dstz.bi.response;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 *
 * @author rorschachy
 * @version 1.0
 * @date 2025/11/5 14:26
 */
@Data
@JsonInclude(JsonInclude.Include.ALWAYS)
public class HouseCustomerChangeOverallResponse {
  
  /**
   * 年度预估换手 数
   */
  private Integer yearEstimateChange;
  
  /**
   * 年度实际换手 数
   */
  private Integer yearActualChange;
  
  /**
   * 年度换手(报装)预实比
   * 年度实际/预估值
   */
  private String yearPreActual;
  
  /**
   * 年度预估换手(报装)率(%)
   * 所有项目年度预估换手(报装)数/总户数*100%
   */
  private String yearEstimatePreActual;
  
  /**
   * 年度实际换手(报装)率(%)
   * 所有项目的年度实际换手(报装)数/总户数*100%
   */
  private String yearChangeRate;
  
  /**
   * 月度最低换手
   */
  private Integer monthEstimateChange;
  
  /**
   * 本月实际换手
   */
  private Integer monthActualChange;
  
  /**
   * 上月换手(报装)预实比
   * 实际/预估值
   */
  private String monthPreActual;
  
  /**
   * 上月实际换手
   */
  private Integer monthActualChangeLast;
  
  /**
   * 本月换手(报装)预实比(%)
   * 实际/预估值
   */
  private String monthPreActualLast;
  
  /**
   * 排序月份
   */
  private String month;
  
  /**
   * 门店
   */
  private String store;
  
  /**
   * 项目
   */
  private String project;
  
  /**
   * 户数
   */
  private String householdCount;
  
  /**
   * 预警
   */
  private String warning;
  
  /**
   * 战区
   */
  private String region;
  
}
