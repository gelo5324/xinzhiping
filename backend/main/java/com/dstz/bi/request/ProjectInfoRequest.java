package com.dstz.bi.request;

import lombok.Data;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/6/9 16:27
 */
@Data
public class ProjectInfoRequest {
  
  /**
   * 项目ID
   */
  private String projectId;
  
  /**
   * 项目名称
   */
  private String projectName;
  
  /**
   * 城市公司
   */
  private String cityCompany;
  
  
  /**
   * 大区
   */
  private String projectRegion;
  
}
