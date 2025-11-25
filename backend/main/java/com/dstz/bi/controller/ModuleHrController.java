package com.dstz.bi.controller;

import com.dstz.bi.request.moduleHr.ChangeEnterExitForFormationRequest;
import com.dstz.bi.request.moduleHr.ChangeEnterExitForTransferDetailRequest;
import com.dstz.bi.request.moduleHr.HrPersonChangeReportWeeklyRequest;
import com.dstz.bi.response.HrPermissionTreeResponse;
import com.dstz.bi.response.ResponseData;
import com.dstz.bi.response.moduleHr.HrPersonChangeReportWeeklyResponse;
import com.dstz.bi.service.IModuleHrService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/5 09:56
 */
@RestController()
@RequestMapping("/bi/hr")
@Slf4j
public class ModuleHrController {
  
  @Autowired
  private IModuleHrService moduleHrService;
  
  /**
   * 人事看板-人事异动周报
   * @return
   */
  @PostMapping("/getHrPersonChangeReportWeekly")
  public ResponseData<?> getHrPersonChangeReportWeekly(@RequestBody HrPersonChangeReportWeeklyRequest request) {
    List<HrPersonChangeReportWeeklyResponse> hrPersonChangeReportWeekly = moduleHrService.getHrPersonChangeReportWeekly(request);
    
    return ResponseData.success(hrPersonChangeReportWeekly);
  }
  
  /**
   * 人事看板-人事异动周报导出
   * @return
   */
  @PostMapping("/getHrPersonChangeReportWeekly/export")
  public ResponseData<?> getHrPersonChangeReportWeeklyExport(@RequestBody HrPersonChangeReportWeeklyRequest request, HttpServletResponse response) {
    List<HrPersonChangeReportWeeklyResponse> hrPersonChangeReportWeekly = moduleHrService.getHrPersonChangeReportWeekly(request);
    moduleHrService.getHrPersonChangeReportWeeklyExport(hrPersonChangeReportWeekly, response);
    return ResponseData.success(hrPersonChangeReportWeekly);
  }
  
  /**
   * 获取HR权限树
   * 树层级结构为 物业公司 -> 区域公司 -> 城市公司 -> 所属大区 -> 项目名称
   *
   * @return HR权限树
   */
  @PostMapping("/getHrPermissionTree")
  public ResponseData<List<HrPermissionTreeResponse>> getHrPermissionTree() {
    try {
      List<HrPermissionTreeResponse> tree = moduleHrService.getHrPermissionTree();
      return ResponseData.success(tree);
    } catch (Exception e) {
      log.error("获取HR权限树失败", e);
      return ResponseData.error("获取HR权限树失败");
    }
  }
  
  /**
   * 修改人员编制时同步修改,入离职明细表
   * @return
   */
  @PostMapping("/changeEnterExitForFormation")
  public ResponseData<?> changeEnterExitForFormation(@RequestBody ChangeEnterExitForFormationRequest request) {
    try {
      int i = moduleHrService.changeEnterExitForFormation(request);
      return ResponseData.success(i);
    } catch (Exception e) {
      log.error("修改人员编制时同步修改失败", e);
      return ResponseData.error("修改人员编制时同步修改失败");
    }
  }
  
  /**
   * 新增人员调动明细表时同步修改,入离职明细表
   * @return
   */
  @PostMapping("/changeEnterExitForTransferDetail")
  public ResponseData<?> changeEnterExitForTransferDetail(@RequestBody ChangeEnterExitForTransferDetailRequest request) {
    try {
      int i = moduleHrService.changeEnterExitForTransferDetail(request);
      return ResponseData.success(i);
    } catch (Exception e) {
      log.error("新增人员调动明细表时同步修改失败", e);
      return ResponseData.error("新增人员调动明细表时同步修改失败");
    }
  }
  
}
