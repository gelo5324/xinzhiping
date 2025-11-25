package com.dstz.bi.service;

import cn.hutool.json.JSONObject;
import com.dstz.bi.request.FamilyPortraitRequest;
import com.dstz.bi.request.LabelDataRequest;
import com.dstz.bi.request.NationwideCustomerDistributionInfoRequest;
import com.dstz.bi.request.UserListRequest;
import com.dstz.bi.response.*;

import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2024/12/18 17:04
 */
public interface IUserPortraitService {
  
  /**
   * 获取家庭画像
   * @param request
   * @return
   */
  FamilyPortraitResponse getFamilyPortrait(FamilyPortraitRequest request);
  
  /**
   * 获取家庭成员信息
   * @param request
   * @return
   */
  List<UserInfoResponse> getFamilyMembersInfo(FamilyPortraitRequest request);
  
  /**
   * 获取用户画像
   * @param userId
   * @return
   */
  UserInfoResponse getUserPortraitInfo(String userId);
  
  /**
   * 获取客户列表
   * @param request
   * @return
   */
  JSONObject getUserList(UserListRequest request);
  
  /**
   * 获取全国客户分布情况
   * @param request
   * @return
   */
  List<NationwideCustomerDistributionInfoResponse> getNationwideCustomerDistributionInfo(NationwideCustomerDistributionInfoRequest request);
  
  /**
   * 客户年龄分布情况
   * @param labelGroupEnum
   * @return
   */
  List<LabelInfoResponse> getLabelDataAgeDistribution(LabelDataRequest labelGroupEnum);
  
  /**
   * 通过标签ID获取标签下数据
   * @param request
   * @param groupId
   * @return
   */
  List<LabelInfoResponse> getLabelDataByGroupId(LabelDataRequest request, String groupId);
  
  /**
   * 获取区域树
   * @param request
   * @return
   */
  List<LabelInfoResponse> getRegionTree(LabelDataRequest request);
  
  /**
   * 获取标签树
   * @param request
   * @return
   */
  List<LabelInfoResponse> getTagTree(LabelDataRequest request);
  
  /**
   * 获取标签用户量TOP15
   * @param request
   * @return
   */
  List<LabelInfoResponse> getTop15Tag(LabelDataRequest request);
  
  /**
   * 获取房屋下的人员信息
   * @param request
   * @return
   */
  List<UserInfoResponse> getMemberByHouseId(FamilyPortraitRequest request);
}
