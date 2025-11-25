package com.dstz.bi.service;

import com.dstz.bi.request.HouseCustomerChangeRequest;
import com.dstz.bi.response.HouseCustomerChangeOverallResponse;

import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/11/5 11:02
 */
public interface IHouseCustomerChangeService {
  HouseCustomerChangeOverallResponse getOverallData(HouseCustomerChangeRequest request);
  
  List<HouseCustomerChangeOverallResponse> getMonthData(HouseCustomerChangeRequest request);
  
  List<HouseCustomerChangeOverallResponse> getProjectData(HouseCustomerChangeRequest request);
  
  void sendMessage(HouseCustomerChangeRequest request);
}
