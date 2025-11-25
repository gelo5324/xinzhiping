package com.dstz.bi.service;

import com.dstz.bi.request.moduleHr.ChangeEnterExitForFormationRequest;
import com.dstz.bi.request.moduleHr.ChangeEnterExitForTransferDetailRequest;
import com.dstz.bi.response.HrPermissionTreeResponse;
import com.dstz.bi.response.moduleHr.HrPersonChangeReportWeeklyResponse;
import com.dstz.bi.request.moduleHr.HrPersonChangeReportWeeklyRequest;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/5 10:08
 */
public interface IModuleHrService {
  
  List<HrPersonChangeReportWeeklyResponse> getHrPersonChangeReportWeekly(HrPersonChangeReportWeeklyRequest request);
  
  void getHrPersonChangeReportWeeklyExport(List<HrPersonChangeReportWeeklyResponse> hrPersonChangeReportWeekly, HttpServletResponse response);
  
  List<HrPermissionTreeResponse> getHrPermissionTree();
  
  int changeEnterExitForFormation(ChangeEnterExitForFormationRequest request);
  
  int changeEnterExitForTransferDetail(ChangeEnterExitForTransferDetailRequest request);
}