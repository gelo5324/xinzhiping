package com.dstz.bi.response;

import com.baomidou.mybatisplus.annotation.TableField;
import com.dstz.bi.model.XinScreenUserProjectPermission;
import lombok.Data;

import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/5/8 17:59
 */
@Data
public class UserProjectPermissionTreeResponse extends XinScreenUserProjectPermission {
  
  /**
   * 项目ID
   */
  private String projectId;
  
  /**
   * 项目名称
   */
  private String projectName;
  
  /**
   * 所属大区
   */
  private String projectRegion;
  
  /**
   * 区域公司
   */
  private String regionalCompany;
  
  /**
   * 城市公司
   */
  private String cityCompany;
  
  /**
   * 下级分类
   */
  private List<UserProjectPermissionTreeResponse> children;

}
