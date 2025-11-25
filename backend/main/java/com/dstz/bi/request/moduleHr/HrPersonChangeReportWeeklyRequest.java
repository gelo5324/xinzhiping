package com.dstz.bi.request.moduleHr;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/5 10:14
 */
@Data
public class HrPersonChangeReportWeeklyRequest {
  
  /**
   * 开始时间
   */
  private String startDate;
  
  /**
   * 结束时间
   */
  private String endDate;
  
  /**
   * 查询项目
   */
  private List<String> projectNames;
  
}
