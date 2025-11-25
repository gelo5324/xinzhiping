package com.dstz.bi.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dstz.bi.model.XinScreenUserProjectPermission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户项目权限表
 * @author rorschachy
 * @version 1.0
 * @date 2025/4/1 14:55
 */
@Mapper
public interface XinScreenUserProjectPermissionMapper extends BaseMapper<XinScreenUserProjectPermission> {
  
  List<XinScreenUserProjectPermission> selectUserPermissionsOrderBy(@Param("userId") String userId, @Param("modelName") String modelName);
  
}
