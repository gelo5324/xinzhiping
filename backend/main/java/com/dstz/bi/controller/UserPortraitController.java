package com.dstz.bi.controller;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.dstz.base.api.vo.ApiResponse;
import com.dstz.bi.config.EnableCache;
import com.dstz.bi.config.RequestWrapper;
import com.dstz.bi.request.FamilyPortraitRequest;
import com.dstz.bi.request.LabelDataRequest;
import com.dstz.bi.request.NationwideCustomerDistributionInfoRequest;
import com.dstz.bi.request.UserListRequest;
import com.dstz.bi.response.*;
import com.dstz.bi.service.IUserPortraitService;
import com.dstz.bi.util.ThreadLocalUtil;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Base64;
import java.util.List;

import static com.dstz.base.common.constats.AbAppRestConstant.BIZ_SERVICE_PREFIX;

/**
 * 用户画像前端调用接口
 * @author rorschachy
 * @version 1.0
 * @date 2024/12/18 14:10
 */
@RestController()
@RequestMapping("/bi/userPortrait")
@Slf4j
public class UserPortraitController {
  
  /**
   * 缓存组
   */
  private static final String CACHE_REGION = "DATAVIEW_USER_PORTRAITS";
  
  @Autowired
  private IUserPortraitService userPortraitService;
  
  
  /**
   * 获取家庭画像
   * @param request
   * @return
   */
  @PostMapping("/getFamilyPortrait")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<FamilyPortraitResponse> getFamilyPortrait(@RequestBody FamilyPortraitRequest request, HttpServletRequest httpServletRequest) {
    FamilyPortraitResponse response = userPortraitService.getFamilyPortrait(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getFamilyPortrait:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), response);
    }
    return ResponseData.success(response);
  };
  
  /**
   * 获取家庭成员信息
   * @param request
   * @return
   */
  @PostMapping("/getFamilyMembersInfo")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<List<UserInfoResponse>> getFamilyMembersInfo(@RequestBody FamilyPortraitRequest request, HttpServletRequest httpServletRequest){
    List<UserInfoResponse> familyMembersInfo = userPortraitService.getFamilyMembersInfo(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getFamilyMembersInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), familyMembersInfo);
    }
    return ResponseData.success(familyMembersInfo);
  }
  
  /**
   * 获取用户画像
   * @param userId
   * @return
   */
  @GetMapping("/getUserPortraitInfo/{userId}")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<UserInfoResponse> getUserPortraitInfo(@PathVariable("userId") String userId, HttpServletRequest httpServletRequest) {
    UserInfoResponse userPortraitInfo = userPortraitService.getUserPortraitInfo(userId);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getUserPortraitInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), userPortraitInfo);
    }
    return ResponseData.success(userPortraitInfo);
  }
  
  /**
   * 获取客户列表
   * @param request
   * @return
   */
  @PostMapping("/getUserList")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<JSONObject> getUserList(@RequestBody UserListRequest request, HttpServletRequest httpServletRequest) {
    JSONObject userList = userPortraitService.getUserList(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getUserList:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), userList);
    }
    return ResponseData.success(userList);
  }
  
  /**
   * 获取全国客户分布情况
   * @return
   */
  @PostMapping("/getNationwideCustomerDistributionInfo")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<?> getNationwideCustomerDistributionInfo(@RequestBody NationwideCustomerDistributionInfoRequest request, HttpServletRequest httpServletRequest) {
    List<NationwideCustomerDistributionInfoResponse> nationwideCustomerDistributionInfo = userPortraitService.getNationwideCustomerDistributionInfo(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getNationwideCustomerDistributionInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), nationwideCustomerDistributionInfo);
    }
    return ResponseData.success(nationwideCustomerDistributionInfo);
  }
  
  /**
   * 客户年龄分布情况
   * @param labelGroupEnum
   * @return
   */
  @PostMapping("/getLabelData/ageDistribution")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<List<LabelInfoResponse>> getLabelDataAge(@RequestBody LabelDataRequest labelGroupEnum, HttpServletRequest httpServletRequest) {
    List<LabelInfoResponse> labelDataByGroupId = userPortraitService.getLabelDataByGroupId(labelGroupEnum, "YJBQZ0011");
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getLabelDataAge:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), httpServletRequest);
    }
    return ResponseData.success(labelDataByGroupId);
  }
  
  /**
   * 通过标签ID获取标签下数据
   * @param request
   * @param groupId
   * @return
   */
  @PostMapping("/getLabelData/{groupId}")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<List<LabelInfoResponse>> getLabelDataByGroupId(@RequestBody LabelDataRequest request, @PathVariable("groupId") String groupId, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
    List<LabelInfoResponse> labelDataByGroupId = userPortraitService.getLabelDataByGroupId(request, groupId);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getLabelDataByGroupId:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), labelDataByGroupId);
    }
    return ResponseData.success(labelDataByGroupId);
  }
  
  
  /**
   * 获取区域树
   * @param request
   * @return
   */
  @PostMapping("/RegionTree")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<List<LabelInfoResponse>> getRegionTree(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
    List<LabelInfoResponse> regionTree = userPortraitService.getRegionTree(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getRegionTree:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), regionTree);
    }
    return ResponseData.success(regionTree);
  }
  
  /**
   * 获取标签树
   * @param request
   * @return
   */
  @PostMapping("/getTagTree")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<List<LabelInfoResponse>> getTagTree(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
    List<LabelInfoResponse> tagTree = userPortraitService.getTagTree(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getTagTree:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), tagTree);
    }
    return ResponseData.success(tagTree);
  }
  
  /**
   * 获取标签用户量TOP15
   * @param request
   * @return
   */
  @PostMapping("/getTop15Tag")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<List<LabelInfoResponse>> getTop15Tag(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
    List<LabelInfoResponse> top15Tag = userPortraitService.getTop15Tag(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getTop15Tag:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), top15Tag);
    }
    return ResponseData.success(top15Tag);
  }
  
  /**
   * 家庭人口情况
   * @param request
   * @return
   */
  @PostMapping("/getLabelData/householdPersonnelInfo")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<LabelInfoResponse> getHouseholdPersonnelInfo(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
//    "labelId": "79461bb830204a4fa98961dd2a5b8b74",
//    "labelName": "家庭结构",
    List<LabelInfoResponse> labelDataByGroupId = userPortraitService.getLabelDataByGroupId(request, "YJBQZ0021");
    if (!labelDataByGroupId.isEmpty()) {
      if (httpServletRequest instanceof RequestWrapper) {
        String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
        ThreadLocalUtil.setData("getHouseholdPersonnelInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), labelDataByGroupId.get(0));
      }
      return ResponseData.success(labelDataByGroupId.get(0));
    }
    return ResponseData.success();
  }
  
  /**
   * 孩童年龄分布情况
   * @param request
   * @return
   */
  @PostMapping("/getLabelData/ageDistributionChildrenInfo")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<LabelInfoResponse> getAgeDistributionChildrenInfo(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
//    "labelId": "c15012bb77c24a1d8eb10ac8d004e60a",
//    "labelName": "子女年龄阶段",
    List<LabelInfoResponse> labelDataByGroupId = userPortraitService.getLabelDataByGroupId(request, "YJBQZ0022");
    if (!labelDataByGroupId.isEmpty()) {
      if (httpServletRequest instanceof RequestWrapper) {
        String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
        ThreadLocalUtil.setData("getAgeDistributionChildrenInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), labelDataByGroupId.get(0));
      }
      return ResponseData.success(labelDataByGroupId.get(0));
    }
    return ResponseData.success();
  }
  
  /**
   * 职业类型分布情况
   * @param request
   * @return
   */
  @PostMapping("/getLabelData/occupationalDistributionInfo")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<LabelInfoResponse> getOccupationalDistributionInfo(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
//    "labelId": "2a3287f7ace64becb5238b0a62ddaea0",
//    "labelName": "职业",
    List<LabelInfoResponse> labelDataByGroupId = userPortraitService.getLabelDataByGroupId(request, "YJBQZ0034");
    if (!labelDataByGroupId.isEmpty()) {
      if (httpServletRequest instanceof RequestWrapper) {
        String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
        ThreadLocalUtil.setData("getOccupationalDistributionInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), labelDataByGroupId.get(0));
      }
      return ResponseData.success(labelDataByGroupId.get(0));
    }
    return ResponseData.success();
  }
  
  /**
   * 车辆购置情况
   * @param request
   * @return
   */
  @PostMapping("/getLabelData/carPurchaseInfo")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<LabelInfoResponse> getCarPurchaseInfo(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
//    "labelId": "b674aa92a3374c18b4ab5a76552dbf2c",
//    "labelName": "有车用户",
    List<LabelInfoResponse> labelDataByGroupId = userPortraitService.getLabelDataByGroupId(request, "YJBQZ0032");
    if (!labelDataByGroupId.isEmpty()) {
      if (httpServletRequest instanceof RequestWrapper) {
        String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
        ThreadLocalUtil.setData("getCarPurchaseInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), labelDataByGroupId.get(0));
      }
      return ResponseData.success(labelDataByGroupId.get(0));
    }
    return ResponseData.success();
  }
  
  /**
   * 养宠情况
   * @param request
   * @return
   */
  @PostMapping("/getLabelData/raisePetsInfo")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<LabelInfoResponse> getRaisePetsInfo(@RequestBody LabelDataRequest request, HttpServletRequest httpServletRequest) {
    log.info("request: {}", request);
//    "labelId": "43cd577f5e464cb490753b8b9b0af4fa",
//    "labelName": "是否养宠物",
    List<LabelInfoResponse> labelDataByGroupId = userPortraitService.getLabelDataByGroupId(request, "YJBQZ0025");
    if (!labelDataByGroupId.isEmpty()) {
      if (httpServletRequest instanceof RequestWrapper) {
        String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
        ThreadLocalUtil.setData("getRaisePetsInfo:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), labelDataByGroupId.get(0));
      }
      return ResponseData.success(labelDataByGroupId.get(0));
    }
    return ResponseData.success();
  }
  
  /**
   * 获取房屋下的人员信息
   * @param request
   * @return
   */
  @PostMapping("/getMemberByHouseId")
  //@EnableCache(CACHE_REGION = CACHE_REGION)
  public ResponseData<List<UserInfoResponse>> getMemberByHouseId(@RequestBody FamilyPortraitRequest request, HttpServletRequest httpServletRequest){
    List<UserInfoResponse> familyMembersInfo = userPortraitService.getMemberByHouseId(request);
    if (httpServletRequest instanceof RequestWrapper) {
      String jsonStr = JSONUtil.toJsonStr(((RequestWrapper) httpServletRequest).getBody());
      ThreadLocalUtil.setData("getMemberByHouseId:" + Base64.getEncoder().encodeToString(jsonStr.getBytes()), familyMembersInfo);
    }
    return ResponseData.success(familyMembersInfo);
  }
  
  

}
