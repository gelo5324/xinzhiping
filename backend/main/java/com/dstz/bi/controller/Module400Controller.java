package com.dstz.bi.controller;

import cn.hutool.json.JSONObject;
import com.dstz.bi.request.FamilyPortraitRequest;
import com.dstz.bi.request.module400.WorkOrder400Request;
import com.dstz.bi.response.ResponseData;
import com.dstz.bi.response.UserInfoResponse;
import com.dstz.bi.response.module400.WorkOrder400Response;
import com.dstz.bi.service.IWorkOrder400Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/3/31 16:25
 */
@RestController()
@RequestMapping("/bi/Module400")
@Slf4j
public class Module400Controller {
  
  @Autowired
  private IWorkOrder400Service workOrder400Service;
  
  /**
   * 400-前台工单
   *
   * @param request
   * @param httpServletRequest
   * @return
   */
  @PostMapping("/getWorkOrderReceptionist")
  public ResponseData<?> getWorkOrderReceptionist(@RequestBody WorkOrder400Request request, HttpServletRequest httpServletRequest) {
    
    return ResponseData.success(workOrder400Service.getWorkOrderReceptionist(request));
  }
  
  /**
   * 400-前台工单导出
   *
   * @param request
   * @return
   */
  @PostMapping("/getWorkOrderReceptionist/export")
  public void getWorkOrderReceptionistExport(@RequestBody WorkOrder400Request request, HttpServletResponse response) {
    List<WorkOrder400Response> workOrderReceptionist = workOrder400Service.getWorkOrderReceptionist(request);
    workOrder400Service.getWorkOrderExport(workOrderReceptionist, response);
  }
  
  /**
   * 400-工单模块
   *
   * @param request
   * @param httpServletRequest
   * @return
   */
  @PostMapping("/getWorkOrder400")
  public ResponseData<?> getWorkOrder400(@RequestBody WorkOrder400Request request, HttpServletRequest httpServletRequest) {
    
    return ResponseData.success(workOrder400Service.getWorkOrder400(request));
  }
  
  /**
   * 400-工单模块导出
   *
   * @param request
   */
  @PostMapping("/getWorkOrder400/export")
  public void getWorkOrder400Export(@RequestBody WorkOrder400Request request, HttpServletResponse response) {
    List<WorkOrder400Response> resList = workOrder400Service.getWorkOrder400(request);
    workOrder400Service.getWorkOrderExport(resList, response);
  }
  
  /**
   * 400-第三方报事报表
   *
   * @param request
   */
  @PostMapping("/getThirdReporting")
  public ResponseData<?> getThirdReporting(@RequestBody WorkOrder400Request request, HttpServletResponse response) {
    List<WorkOrder400Response> thirdReporting = workOrder400Service.getThirdReporting(request);
    return ResponseData.success(thirdReporting);
  }
  
  
  /**
   * 400-第三方报事报表导出
   *
   * @param request
   */
  @PostMapping("/getThirdReporting/export")
  public void getThirdReportingExport(@RequestBody WorkOrder400Request request, HttpServletResponse response) {
    List<WorkOrder400Response> thirdReporting = workOrder400Service.getThirdReporting(request);
    workOrder400Service.getThirdReportingExport(thirdReporting, response);
  }
  
  /**
   * 400-千户报事
   * @param params
   * @param response
   */
  @PostMapping("/thousandHouseholdsReportIncident")
  public ResponseData<?> thousandHouseholdsReportIncident(@RequestBody WorkOrder400Request request, HttpServletResponse response) {
    List<JSONObject> jsonObjects = workOrder400Service.thousandHouseholdsReportIncident(request);
    return ResponseData.success(jsonObjects);
  }
  
  /**
   * 400-千户报事导出
   * @param params
   * @param response
   */
  @PostMapping("/thousandHouseholdsReportIncident/export")
  public ResponseData<?> thousandHouseholdsReportIncidentExport(@RequestBody WorkOrder400Request request, HttpServletResponse response) {
    List<JSONObject> jsonObjects = workOrder400Service.thousandHouseholdsReportIncident(request);
    workOrder400Service.thousandHouseholdsReportIncidentExport(jsonObjects, response);
    return ResponseData.success(jsonObjects);
  }
  
}
