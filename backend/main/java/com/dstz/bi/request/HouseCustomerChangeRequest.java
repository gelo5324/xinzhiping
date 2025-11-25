package com.dstz.bi.request;

import lombok.Data;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/11/5 11:08
 */
@Data
public class HouseCustomerChangeRequest {
  
  /**
   *  类型
   */
  private String type;
  
  /**
   * 时间段
   */
  private String period;
  
}
