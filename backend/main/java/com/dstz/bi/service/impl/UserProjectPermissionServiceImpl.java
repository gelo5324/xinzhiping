package com.dstz.bi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dstz.base.common.utils.UserContextUtils;
import com.dstz.bi.mapper.XinScreenUserProjectPermissionMapper;
import com.dstz.bi.model.XinScreenUserProjectPermission;
import com.dstz.bi.response.UserProjectPermissionTreeResponse;
import com.dstz.bi.service.IUserProjectPermissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/5/8 17:57
 */
@Service
@Slf4j
public class UserProjectPermissionServiceImpl implements IUserProjectPermissionService {
  
  @Autowired
  private XinScreenUserProjectPermissionMapper userProjectPermissionMapper;
  
  /**
   * 1. projectRegionCache
   * 2. cityCompanyCache
   * 3. regionalCompanyCacheList
   *
   * @param userId
   * @return
   */
  @Override
  public List<UserProjectPermissionTreeResponse> getUserProjectPermission(String userId) {
    List<XinScreenUserProjectPermission> permissions = userProjectPermissionMapper.selectList(
        new LambdaQueryWrapper<XinScreenUserProjectPermission>()
            .eq(XinScreenUserProjectPermission::getUserId, userId)
            .isNotNull(XinScreenUserProjectPermission::getProjectAlias400));
    
    // 使用多级分组优化数据结构
    Map<String, Map<String, Map<String, List<XinScreenUserProjectPermission>>>> groupedData = permissions.stream()
        .collect(Collectors.groupingBy(XinScreenUserProjectPermission::getRegionalCompany,
            Collectors.groupingBy(XinScreenUserProjectPermission::getCityCompany,
                Collectors.groupingBy(XinScreenUserProjectPermission::getProjectRegion))));
    
    List<UserProjectPermissionTreeResponse> result = new ArrayList<>();
    
    // 构建区域公司层级
    groupedData.forEach((regionalCompany, cityCompanies) -> {
      UserProjectPermissionTreeResponse regionalNode = new UserProjectPermissionTreeResponse();
      regionalNode.setRegionalCompany(regionalCompany);
      
      // 构建城市公司层级
      List<UserProjectPermissionTreeResponse> cityNodes = new ArrayList<>();
      cityCompanies.forEach((cityCompany, projectRegions) -> {
        UserProjectPermissionTreeResponse cityNode = new UserProjectPermissionTreeResponse();
        cityNode.setRegionalCompany(regionalCompany);
        cityNode.setCityCompany(cityCompany);
        
        // 构建项目大区层级
        List<UserProjectPermissionTreeResponse> regionNodes = new ArrayList<>();
        projectRegions.forEach((projectRegion, projects) -> {
          UserProjectPermissionTreeResponse regionNode = new UserProjectPermissionTreeResponse();
          regionNode.setRegionalCompany(regionalCompany);
          regionNode.setCityCompany(cityCompany);
          regionNode.setProjectRegion(projectRegion);
          
          // 构建项目名称列表
          List<UserProjectPermissionTreeResponse> projectNodes = projects.stream()
              .map(p -> {
                UserProjectPermissionTreeResponse projectNode = new UserProjectPermissionTreeResponse();
                projectNode.setRegionalCompany(regionalCompany);
                projectNode.setCityCompany(cityCompany);
                projectNode.setProjectRegion(projectRegion);
                projectNode.setProjectName(p.getProjectName());
                projectNode.setProjectId(p.getProjectId());
                return projectNode;
              })
              .collect(Collectors.toList());
          
          regionNode.setChildren(projectNodes);
          regionNodes.add(regionNode);
        });
        
        cityNode.setChildren(regionNodes);
        cityNodes.add(cityNode);
      });
      
      regionalNode.setChildren(cityNodes);
      result.add(regionalNode);
    });
    
    return result;
  }
  
  @Override
  public List<UserProjectPermissionTreeResponse> getUserProjectPermissionByProperty(String userId) {
    List<XinScreenUserProjectPermission> permissions = userProjectPermissionMapper.selectList(
        new LambdaQueryWrapper<XinScreenUserProjectPermission>()
            .eq(XinScreenUserProjectPermission::getUserId, userId)
            .isNotNull(XinScreenUserProjectPermission::getProjectAliasProperty));
    // 使用多级分组优化数据结构
    Map<String, List<XinScreenUserProjectPermission>> groupedData = permissions.stream()
        .collect(Collectors.groupingBy(XinScreenUserProjectPermission::getCityCompanyAliasProperty));
    // 构建城市公司层级
    List<UserProjectPermissionTreeResponse> cityNodes = new ArrayList<>();
    groupedData.forEach((cityCompany, projects) -> {
      UserProjectPermissionTreeResponse cityNode = new UserProjectPermissionTreeResponse();
      cityNode.setRegionalCompany("-");
      cityNode.setProjectRegion("-");
      cityNode.setCityCompany(cityCompany);
      List<UserProjectPermissionTreeResponse> projectNodes = projects.stream()
          .map(p -> {
            UserProjectPermissionTreeResponse projectNode = new UserProjectPermissionTreeResponse();
            projectNode.setRegionalCompany("-");
            projectNode.setCityCompany(cityCompany);
            projectNode.setProjectRegion("-");
            projectNode.setProjectName(p.getProjectName());
            projectNode.setProjectId(p.getProjectId());
            return projectNode;
          })
          .collect(Collectors.toList());
      cityNode.setChildren(projectNodes);
      cityNodes.add(cityNode);
    });
    return cityNodes;
  }
  
}
