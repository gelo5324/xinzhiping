package com.dstz.bi.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.dstz.bi.config.LabelGroupEnum;
import com.dstz.bi.request.FamilyPortraitRequest;
import com.dstz.bi.request.LabelDataRequest;
import com.dstz.bi.request.NationwideCustomerDistributionInfoRequest;
import com.dstz.bi.request.UserListRequest;
import com.dstz.bi.response.*;
import com.dstz.bi.service.IUserPortraitService;
import com.dstz.bi.util.DataMiddlePlatformUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.ListUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2024/12/18 17:04
 */
@Service
@Slf4j
public class UserPortraitServiceImpl implements IUserPortraitService {
  
  @Value("${remote-url.data-middle-platform}")
  private String urlPrefix;
  
  @Override
  public FamilyPortraitResponse getFamilyPortrait(FamilyPortraitRequest request) {
    String url = "/portrait/findHouseProfile";
    FamilyPortraitResponse dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, FamilyPortraitResponse.class);
    if (dataForPost == null) {
      return new FamilyPortraitResponse();
    }
    List<LabelInfoResponse> labelInfoResponses = LabelInfoResponse.flattenTree(dataForPost.getLabelList());
    Map<String, List<LabelInfoResponse>> collect = labelInfoResponses.stream()
        .filter(e -> LabelGroupEnum.getGroupKeyByName(e.getLabelName()) != null)
        .collect(Collectors.groupingBy(e -> LabelGroupEnum.getGroupKeyByName(e.getLabelName())));
    List<LabelInfoResponse> familyLabelList = new ArrayList<LabelInfoResponse>();
    for (Map.Entry<String, List<LabelInfoResponse>> entry : collect.entrySet()) {
      String key = entry.getKey();
      List<LabelInfoResponse> value = entry.getValue();
      LabelInfoResponse labelInfo = new LabelInfoResponse();
      labelInfo.setLabelName(key);
      if ("familyInfo".equals(key)) {
        Map<String, List<LabelInfoResponse>> groupByLabelGroup = value.stream().collect(Collectors.groupingBy(e -> LabelGroupEnum.getLabelGroupByName(e.getLabelName())));
        List<LabelInfoResponse> ageChild = groupByLabelGroup.get("小孩年龄段");
        groupByLabelGroup.remove("小孩年龄段");
        List<LabelInfoResponse> elderlyUser = groupByLabelGroup.get("长者用户");
        groupByLabelGroup.remove("长者用户");
        value.clear();
        groupByLabelGroup.values().forEach(value::addAll);
        LabelInfoResponse ageChildLabelInfo = new LabelInfoResponse();
        labelInfo.setLabelName("小孩年龄段");
        labelInfo.setSubList(ageChild);
        labelInfo.setZIndex(2);
        value.add(ageChildLabelInfo);
        LabelInfoResponse elderlyUserLabelInfo = new LabelInfoResponse();
        labelInfo.setLabelName("长者用户");
        labelInfo.setSubList(elderlyUser);
        labelInfo.setZIndex(2);
        value.add(elderlyUserLabelInfo);
      }
      labelInfo.setSubList(value);
      familyLabelList.add(labelInfo);
    }
    dataForPost.setLabelList(familyLabelList);
    return dataForPost;
  }
  
  @Override
  public List<UserInfoResponse> getFamilyMembersInfo(FamilyPortraitRequest request) {
    String url = "/portrait/findFamilyMemberProfile";
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<UserInfoResponse> responses = new ArrayList<UserInfoResponse>();
    for (Object o : dataForPost) {
      String jsonStr = JSONUtil.toJsonStr(o);
      UserInfoResponse bean = JSONUtil.toBean(jsonStr, UserInfoResponse.class);
      responses.add(bean);
    }
    return responses;
  }
  
  @Override
  public UserInfoResponse getUserPortraitInfo(String userId) {
    String url = "/portrait/findCustomerPortrait";
    JSONObject params = new JSONObject();
    params.set("userId", userId);
    UserInfoResponse dataForPost = DataMiddlePlatformUtil.getDataForPost(params, urlPrefix + url, UserInfoResponse.class);
    if (dataForPost == null) {
      return new UserInfoResponse();
    }
    List<LabelInfoResponse> labelInfoResponses = LabelInfoResponse.flattenTree(dataForPost.getLabelList());
    Map<String, List<LabelInfoResponse>> collect = labelInfoResponses.stream()
        .filter(e -> LabelGroupEnum.getGroupKeyByName(e.getLabelName()) != null)
        .collect(Collectors.groupingBy(e -> LabelGroupEnum.getGroupKeyByName(e.getLabelName())));
    List<LabelInfoResponse> userLabelList = new ArrayList<LabelInfoResponse>();
    for (Map.Entry<String, List<LabelInfoResponse>> entry : collect.entrySet()) {
      String key = entry.getKey();
      List<LabelInfoResponse> value = entry.getValue();
      LabelInfoResponse labelInfo = new LabelInfoResponse();
      labelInfo.setLabelName(key);
      if ("familyInfo".equals(key)) {
        Map<String, List<LabelInfoResponse>> groupByLabelGroup = value.stream().collect(Collectors.groupingBy(e -> LabelGroupEnum.getLabelGroupByName(e.getLabelName())));
        List<LabelInfoResponse> ageChild = groupByLabelGroup.get("小孩年龄段");
        groupByLabelGroup.remove("小孩年龄段");
        List<LabelInfoResponse> elderlyUser = groupByLabelGroup.get("长者用户");
        groupByLabelGroup.remove("长者用户");
        value.clear();
        groupByLabelGroup.values().forEach(value::addAll);
        LabelInfoResponse ageChildLabelInfo = new LabelInfoResponse();
        ageChildLabelInfo.setLabelName("小孩年龄段");
        ageChildLabelInfo.setSubList(ageChild);
        ageChildLabelInfo.setZIndex(2);
        value.add(ageChildLabelInfo);
        LabelInfoResponse elderlyUserLabelInfo = new LabelInfoResponse();
        elderlyUserLabelInfo.setLabelName("长者用户");
        elderlyUserLabelInfo.setSubList(elderlyUser);
        elderlyUserLabelInfo.setZIndex(2);
        value.add(elderlyUserLabelInfo);
      }
      labelInfo.setSubList(value);
      userLabelList.add(labelInfo);
    }
    dataForPost.setLabelList(userLabelList);
    return dataForPost;
  }
  
  @Override
  public JSONObject getUserList(UserListRequest request) {
    String url = "/portrait/findCustomerListByTag";
    JSONObject dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONObject.class);
    if (dataForPost == null) {
      return new JSONObject();
    }
    dataForPost.set("householdQuantity", dataForPost.getInt("total"));
    JSONArray data = dataForPost.getJSONArray("data");
    JSONArray resultData = new JSONArray();
    for (Object datum : data) {
      JSONObject jsonObject = JSONUtil.parseObj(datum);
      String projectName = jsonObject.getStr("projectName");
      if (projectName != null) {
        jsonObject.set("houseName", projectName);
        String[] split = projectName.split("/");
        if (split.length > 0) {
          jsonObject.set("projectName", projectName.split("/")[0]);
        }
        
      }
      resultData.add(jsonObject);
    }
    dataForPost.set("data", resultData);
    return dataForPost;
  }
  
  @Override
  public List<NationwideCustomerDistributionInfoResponse> getNationwideCustomerDistributionInfo(NationwideCustomerDistributionInfoRequest request) {
    String url = "/portrait/findCustomerDistributionNationwide";
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<NationwideCustomerDistributionInfoResponse> responses = new ArrayList<>(dataForPost.size());
    for (Object o : dataForPost) {
      String jsonStr = JSONUtil.toJsonStr(o);
      NationwideCustomerDistributionInfoResponse bean = JSONUtil.toBean(jsonStr, NationwideCustomerDistributionInfoResponse.class);
      responses.add(bean);
    }
    return responses;
  }
  
  @Override
  public List<LabelInfoResponse> getLabelDataAgeDistribution(LabelDataRequest request) {
    String url = "/portrait/findAgeDistribution";
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<LabelInfoResponse> collect = dataForPost.stream().map(e -> {
          LabelInfoResponse bean = JSONUtil.toBean(JSONUtil.toJsonStr(e), LabelInfoResponse.class);
          if ("青年（19~39岁）".equals(bean.getLabelName())) {
            bean.setLabelName("青年(19~39岁)");
          } else if ("中年（40~49岁）".equals(bean.getLabelName())) {
            bean.setLabelName("中年(40~49岁)");
          } else if ("老年（50岁以上）".equals(bean.getLabelName())) {
            bean.setLabelName("老年(50岁以上)");
          } else if ("少年（小于18岁）".equals(bean.getLabelName())) {
            bean.setLabelName("少年(小于18岁)");
          } else if ("60-69：[花甲]".equals(bean.getLabelName())) {
            bean.setLabelName("花甲(60~69岁)");
          } else if ("70-79：[古稀]".equals(bean.getLabelName())) {
            bean.setLabelName("古稀(70~79岁)");
          } else if ("80岁以上：[耄耋]".equals(bean.getLabelName())) {
            bean.setLabelName("耄耋(80岁以上)");
          }
          JSONObject e1 = (JSONObject) e;
          bean.setTaggedQuantity(Integer.valueOf(e1.getStr("quantity")));
          return bean;
        })
        .collect(Collectors.toList());
    //    Map<String, Integer> ageGroupMap = new HashMap<>();
//    for (int i = 0; i < dataForPost.size(); i++) {
//      JSONObject jsonObject = dataForPost.getJSONObject(i);
//      String age = jsonObject.getStr("age");
//      int quantity = jsonObject.getInt("quantity");
//      String ageGroupKey = calculateAgeGroupKey(age);
//      // 累加数量
//      ageGroupMap.put(ageGroupKey, ageGroupMap.getOrDefault(ageGroupKey, 0) + quantity);
//    }
//    LabelInfoResponse result = new LabelInfoResponse();
//    result.setLabelName("年龄组");
//    result.setZIndex(2);
//    result.setTaggedQuantity(ageGroupMap.values().stream().mapToInt(value -> value).sum());
//    List<LabelInfoResponse> labelInfoResponses = new ArrayList<>();
//    for (Map.Entry<String, Integer> entry : ageGroupMap.entrySet()) {
//      LabelInfoResponse row = new LabelInfoResponse();
//      row.setLabelName(entry.getKey());
//      row.setZIndex(3);
//      row.setTaggedQuantity(entry.getValue());
//      labelInfoResponses.add(row);
//    }
//    result.setSubList(labelInfoResponses);
    return collect;
  }
  
  @Override
  public List<LabelInfoResponse> getLabelDataByGroupId(LabelDataRequest request, String groupId) {
    String url = "/portrait/findTagGroupUserCount";
    if (groupId != null) {
      request.setLabelGroupId(groupId);
    }
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<LabelInfoResponse> collect = dataForPost.stream()
        .map(e -> JSONUtil.toBean(JSONUtil.toJsonStr(e), LabelInfoResponse.class))
        .collect(Collectors.toList());
//    ThreadLocalUtil.setData();
    return collect;
  }
  
  @Override
  public List<LabelInfoResponse> getRegionTree(LabelDataRequest request) {
    String url = "/portrait/findRegionTree";
    JSONObject jsonObject = JSONUtil.parseObj(request);
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(jsonObject, urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<LabelInfoResponse> collect = dataForPost.stream()
        .map(e -> JSONUtil.toBean(JSONUtil.toJsonStr(e), LabelInfoResponse.class))
        .collect(Collectors.toList());
    return collect;
  }
  
  @Override
  public List<LabelInfoResponse> getTagTree(LabelDataRequest request) {
    String url = "/portrait/findTagTree";
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<LabelInfoResponse> collect = dataForPost.stream()
        .map(e -> JSONUtil.toBean(JSONUtil.toJsonStr(e), LabelInfoResponse.class))
        .collect(Collectors.toList());
    return collect;
  }
  
  @Override
  public List<LabelInfoResponse> getTop15Tag(LabelDataRequest request) {
    String url = "/portrait/findTop15TagUserCount";
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<LabelInfoResponse> collect = dataForPost.stream()
        .map(e -> JSONUtil.toBean(JSONUtil.toJsonStr(e), LabelInfoResponse.class))
        .collect(Collectors.toList());
    Map<String, LabelInfoResponse> stringLabelInfoResponseMap = buildTagMap(getTagTree(new LabelDataRequest()));
    for (LabelInfoResponse labelInfoResponse : collect) {
      LabelInfoResponse parent = stringLabelInfoResponseMap.get(labelInfoResponse.getLabelId());
      if (parent != null) {
        labelInfoResponse.setParentId(parent.getLabelId());
        labelInfoResponse.setParentName(parent.getLabelName());
      }
    }
    return collect;
  }
  
  @Override
  public List<UserInfoResponse> getMemberByHouseId(FamilyPortraitRequest request) {
    String url = "/portrait/findMemberByHouseId";
    JSONArray dataForPost = DataMiddlePlatformUtil.getDataForPost(JSONUtil.parseObj(request), urlPrefix + url, JSONArray.class);
    if (dataForPost == null) {
      return new ArrayList<>();
    }
    List<UserInfoResponse> responses = new ArrayList<UserInfoResponse>();
    for (Object o : dataForPost) {
      String jsonStr = JSONUtil.toJsonStr(o);
      UserInfoResponse bean = JSONUtil.toBean(jsonStr, UserInfoResponse.class);
      responses.add(bean);
    }
    return responses;
  }
  
  /**
   * 计算年龄组
   * @param age
   * @return
   */
  private static String calculateAgeGroupKey(String age) {
    int ageInt = Integer.parseInt(age);
    int start = ageInt - (ageInt % 10);
    int end = start + 9;
    return start + "-" + end;
  }
  
  private Map<String, LabelInfoResponse> buildTagMap(List<LabelInfoResponse> regionTree) {
    List<LabelInfoResponse> secondList = new ArrayList<LabelInfoResponse>();
    for (LabelInfoResponse labelInfoResponse : regionTree) {
      secondList.addAll(labelInfoResponse.getSubList());
    }
    Map<String, LabelInfoResponse> result = new HashMap<>();
    for (LabelInfoResponse labelInfoResponse : secondList) {
      for (LabelInfoResponse subLabel : labelInfoResponse.getSubList()) {
        result.put(subLabel.getLabelId(), labelInfoResponse);
      }
    }
    return result;
  }
  
}
