package com.dstz.bi.controller;

import com.dstz.base.common.utils.UserContextUtils;
import com.dstz.bi.response.ResponseData;
import com.dstz.bi.response.UserProjectPermissionTreeResponse;
import com.dstz.bi.service.IUserProjectPermissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

/**
 * 用户权限相关接口
 * @author rorschachy
 * @version 1.0
 * @date 2025/5/8 17:44
 */
@RestController()
@RequestMapping("/bi/userProjectPermission")
@Slf4j
public class UserProjectPermissionController {
  
  @Autowired
  private IUserProjectPermissionService userProjectPermissionService;
  
  /**
   * 获取树型权限下拉选
   * @return
   */
  @PostMapping("/getUserProjectPermissionTree")
  public ResponseData<List<UserProjectPermissionTreeResponse>> getUserProjectPermission(@RequestBody Map<String, Object> params) {
    String userId = UserContextUtils.getUserId();
    List<UserProjectPermissionTreeResponse> result = null;
    Object o = params.get("treeType");
    if (o == null) {
      result = userProjectPermissionService.getUserProjectPermission(userId);
    } else if ("property".equals(o.toString())) {
      result = userProjectPermissionService.getUserProjectPermissionByProperty(userId);
    }
    return ResponseData.success(result);
  }
  
  
}
