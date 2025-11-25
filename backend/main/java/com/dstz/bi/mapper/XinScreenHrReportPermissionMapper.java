package com.dstz.bi.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dstz.bi.model.XinScreenHrReportPermission;
import com.dstz.bi.model.XinScreenMiddlePlatformPerson;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/18 18:00
 */
@Mapper
public interface XinScreenHrReportPermissionMapper extends BaseMapper<XinScreenHrReportPermission> {
  
  /**
   * 根据用户名查询所拥有的权限
   * @param username 用户名
   * @return 权限列表
   */
  List<XinScreenHrReportPermission> selectPermissionByUsername(@Param("username") String username);
  
}
