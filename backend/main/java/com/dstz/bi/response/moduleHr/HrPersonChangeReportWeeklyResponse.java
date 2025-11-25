package com.dstz.bi.response.moduleHr;

import lombok.Data;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/5 10:25
 */
@Data
public class HrPersonChangeReportWeeklyResponse {
  
  /**
   * 物业公司
   */
  private String belong;
  
  /**
   * 区域公司
   */
  private String regionalCompany;
  
  /**
   * 城市公司
   */
  private String cityCompany;
  
  /**
   * 所属大区
   */
  private String projectRegion;
  
  /**
   * 项目ID
   */
  private String projectId;
  
  /**
   * 部门名称
   */
  private String projectName;
  
  /**
   * 层级
   */
  private String level;
  
  /**
   * 岗位
   */
  private String post;
  
  /**
   * 定编人数
   */
  private String staffNumber;
  
  /**
   * 上周人数
   */
  private String lastWeekNumber;
  
  /**
   * 新聘人数
   */
  private String newHiresNumber;
  
  /**
   * 离职人数
   */
  private String leaversNumber;
  
  /**
   * 调入人数
   */
  private String transferInNumber;
  
  /**
   * 调出人数
   */
  private String transferOutNumber;
  
  /**
   * 现有人数
   */
  private String availableNumber;
  
  /***
   * 缺/超编人数
   * 定编人数 - 现有人数 = 缺/超编人数
   */
  private String lackOfOverStaffing;
  
  /**
   * 考勤率
   * 现有人数 / 定编人数 = 考勤率
   */
  private String attendanceRate;
  
  /**
   * 新聘率
   * 新聘人数 / ( 上周人数 + 现有人数 )
   */
  private String newHiresRate;
  
  /**
   * 离职率
   * 离职人数 / ( 上周人数 + 现有人数 )
   */
  private String leaversRate;
  
  /**
   * 流失率
   * 离职人数 / ( 离职人数 + 现有人数 )
   */
  private String churnRate;
  
  
}
