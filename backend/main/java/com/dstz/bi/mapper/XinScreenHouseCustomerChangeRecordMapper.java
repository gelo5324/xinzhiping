package com.dstz.bi.mapper;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dstz.bi.model.XinScreenHouseCustomerChangeRecord;
import com.dstz.bi.model.XinScreenHrReportEmployeeEntryExit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/11/5 10:59
 */
@Mapper
public interface XinScreenHouseCustomerChangeRecordMapper extends BaseMapper<XinScreenHouseCustomerChangeRecord> {
  
  List<JSONObject> getClickHouseHouseCustomerChangeRecord(@Param("type") String type, @Param("startDate") String startDate, @Param("endDate") String endDate);
  List<JSONObject> getClickHouseHouseCustomerChangeRecordAllType(@Param("startDate") String startDate, @Param("endDate") String endDate);
  
  List<XinScreenHouseCustomerChangeRecord> getHouseCustomerChangeRecord(@Param("type") String type,@Param("year")  int year);
  
  List<XinScreenHouseCustomerChangeRecord> getHouseCustomerChangeRecordAllType(@Param("year")  int year);
  
  XinScreenHouseCustomerChangeRecord getHouseCustomerChangeRecordSum(@Param("type") String type,@Param("year")  int year);
  XinScreenHouseCustomerChangeRecord getOneByProject(@Param("type") String type,@Param("year")  int year ,@Param("project")  String project);
  
  List<String> getProjects(@Param("type") String type, @Param("year") int year);
}
