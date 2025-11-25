package com.dstz.bi.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dstz.bi.model.XinScreenHrReportPermission;
import com.dstz.bi.model.XinScreenHrReportProjectFormation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/27 16:06
 */
@Mapper
public interface XinScreenHrReportProjectFormationMapper extends BaseMapper<XinScreenHrReportProjectFormation> {
  
  /**
   * 根据用户名查询所拥有的权限
   * @return 权限列表
   */
  List<XinScreenHrReportProjectFormation> selectPermissionSelect();
  
  
}
