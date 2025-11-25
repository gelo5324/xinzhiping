package com.dstz.bi.request.moduleHr;

import com.dstz.bi.model.XinScreenHrReportProjectFormation;
import com.dstz.bi.model.XinScreenHrReportTransferDetail;
import lombok.Data;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/10/27 14:28
 */
@Data
public class ChangeEnterExitForTransferDetailRequest {
  /**
   * 变更前数据
   */
  private String id;
  
  /**
   * 变更后数据
   */
  private XinScreenHrReportTransferDetail change;
}
