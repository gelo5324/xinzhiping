package com.dstz.bi.request;

import lombok.Data;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/6/10 14:38
 */
@Data
public class PrefecturalCompanyCurrentFinish {
  
  /**
   * 统计日期
   */
  private String costYearMonth;
  
  /**
   * 查询月份
   */
  private String month;
  
  /**
   * 清欠查询月份
   */
  private String clearMonth;
  
}
