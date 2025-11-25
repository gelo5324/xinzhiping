package com.dstz.bi.request.moduleHr;

import com.baomidou.mybatisplus.annotation.TableField;
import com.dstz.bi.model.XinScreenHrReportProjectFormation;
import lombok.Data;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/10/27 10:49
 */
@Data
public class ChangeEnterExitForFormationRequest {
  
  /**
   * 变更前数据
   */
  private String id;
  
  /**
   * 变更后数据
   */
  private XinScreenHrReportProjectFormation change;
  
}
