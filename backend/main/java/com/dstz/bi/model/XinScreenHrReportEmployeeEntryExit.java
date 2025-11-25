package com.dstz.bi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.Date;

/**
 * 员工管理-员工入离职明细表
 * @author rorschachy
 * @version 1.0
 * @date 2025/10/27 14:03
 */
@Data
@TableName("xin_screen_hr_report_employee_entry_exit")
@JsonInclude(JsonInclude.Include.ALWAYS)
public class XinScreenHrReportEmployeeEntryExit {
  
  /**
   * 主键
   */
  @TableId(value = "id_", type = IdType.NONE)
  @TableField("id_")
  private String id;
  
  /**
   * 物业公司
   */
  @TableField("belong_")
  private String belong;
  
  /**
   * 区域公司
   */
  @TableField("regional_company_")
  private String regionalCompany;
  
  /**
   * 地市公司
   */
  @TableField("prefectural_company_")
  private String prefecturalCompany;
  
  /**
   * 城市公司
   */
  @TableField("city_company_")
  private String cityCompany;
  
  /**
   * 所属大区
   */
  @TableField("project_region_")
  private String projectRegion;
  
  /**
   * 项目名称/部门
   */
  @TableField("project_name_")
  private String projectName;
  
  /**
   * 职位
   */
  @TableField("position_")
  private String position;
  
  /**
   * 姓名
   */
  @TableField("name_")
  private String name;
  
  /**
   * 性别
   */
  @TableField("sex_")
  private String sex;
  
  /**
   * 身份证号
   */
  @TableField("idcard_")
  private String idcard;
  
  /**
   * 入职日期
   */
  @TableField("hiredate_")
  private Date hiredate;
  
  /**
   * 离职日期
   */
  @TableField("termdate_")
  private Date termdate;
  
  /**
   * 合同签订日期
   */
  @TableField("contract_startdate_")
  private Date contractStartdate;
  
  /**
   * 合同终止日期
   */
  @TableField("contract_enddate_")
  private Date contractEnddate;
  
  /**
   * 职位级别
   */
  @TableField("level_")
  private String level;
  
  /**
   * 出生日期
   */
  @TableField("birthday_")
  private Date birthday;
  
  /**
   * 年龄
   */
  @TableField("age_")
  private Double age;
  
  /**
   * 第一学历
   */
  @TableField("first_education_")
  private String firstEducation;
  
  /**
   * 毕业日期
   */
  @TableField("graduate_date_")
  private Date graduateDate;
  
  /**
   * 毕业学校及专业
   */
  @TableField("graduate_professional_")
  private String graduateProfessional;
  
  /**
   * 最高学历
   */
  @TableField("highest_education_")
  private String highestEducation;
  
  /**
   * 最高学历毕业时间
   */
  @TableField("highest_graduate_date_")
  private Date highestGraduateDate;
  
  /**
   * 最高学历学校及专业
   */
  @TableField("highest_graduate_professional_")
  private String highestGraduateProfessional;
  
  /**
   * 最高学历类型
   */
  @TableField("highest_education_type_")
  private String highestEducationType;
  
  /**
   * 有无证书
   */
  @TableField("is_certificate_")
  private String isCertificate;
  
  /**
   * 职称/注册资格
   */
  @TableField("regis_qualification_")
  private String regisQualification;
  
  /**
   * 政治面貌
   */
  @TableField("policital_status_")
  private String policitalStatus;
  
  /**
   * 紧急联系人
   */
  @TableField("emer_concat_")
  private String emerConcat;
  
  /**
   * 紧急联系人方式
   */
  @TableField("emer_cocat_cellphone_")
  private String emerCocatCellphone;
  
  /**
   * 招聘渠道
   */
  @TableField("recruit_channel_")
  private String recruitChannel;
  
  /**
   * 转正日期
   */
  @TableField("formal_date_")
  private Date formalDate;
  
  /**
   * 调入日期
   */
  @TableField("movein_date_")
  private Date moveinDate;
  
  /**
   * 调出日期
   */
  @TableField("moveout_date_")
  private Date moveoutDate;
  
  /**
   * 合同类型
   */
  @TableField("contract_type_")
  private String contractType;
  
  /**
   * 联系方式
   */
  @TableField("cellphone_")
  private String cellphone;
  
  /**
   * 婚姻状况
   */
  @TableField("marital_status_")
  private String maritalStatus;
  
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
   * 离职原因
   */
  @TableField("leaf_reason_")
  private String leafReason;
  
  /**
   * 禁用状态
   */
  @TableField("forbidden_")
  private String forbidden;
  
  /**
   * 失败原因
   */
  @TableField("fail_cause_")
  private String failCause;
  
  /**
   * 等级
   */
  @TableField("rank_")
  private String rank;
  
  /**
   * 项目ID
   */
  @TableField("project_id_")
  private String projectId;
  
  /**
   * 职级序列
   */
  @TableField("position_sequence_")
  private String positionSequence;
  
  /**
   * 第一学历类型
   */
  @TableField("first_education_type_")
  private String firstEducationType;
  
}
