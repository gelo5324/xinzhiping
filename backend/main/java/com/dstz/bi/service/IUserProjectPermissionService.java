package com.dstz.bi.service;

import com.dstz.bi.response.UserProjectPermissionTreeResponse;

import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/5/8 17:56
 */
public interface IUserProjectPermissionService {
  List<UserProjectPermissionTreeResponse> getUserProjectPermission(String userId);
  
  List<UserProjectPermissionTreeResponse> getUserProjectPermissionByProperty(String userId);
}
