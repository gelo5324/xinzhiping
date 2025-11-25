package com.dstz.bi.mapper;

import com.dstz.bi.model.XinScreenRemoteQuerySqlLr;
import com.dstz.bi.provider.DynamicQuerySqlProvider;
import com.dstz.bi.request.module400.WorkOrder400Request;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectProvider;

import java.util.List;
import java.util.Map;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/4/1 15:36
 */
@Mapper
public interface DynamicQueryMapper {
  
  /**
   * 获取工单400数据
   *
   * @param sql
   * @return
   */
  @SelectProvider(type = DynamicQuerySqlProvider.class, method = "getWorkOrder400sql")
  List<Map<String, Object>> getWorkOrder400sql(
      @Param("sql") String sql);
}
