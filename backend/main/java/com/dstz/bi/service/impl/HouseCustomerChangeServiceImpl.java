package com.dstz.bi.service.impl;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dstz.base.utils.AbDataSourceUtils;
import com.dstz.bi.mapper.XinScreenHouseCustomerChangeExamineMapper;
import com.dstz.bi.mapper.XinScreenHouseCustomerChangeRecordMapper;
import com.dstz.bi.model.XinScreenHouseCustomerChangeExamine;
import com.dstz.bi.model.XinScreenHouseCustomerChangeRecord;
import com.dstz.bi.request.HouseCustomerChangeRequest;
import com.dstz.bi.response.HouseCustomerChangeOverallResponse;
import com.dstz.bi.service.IDefaultSqlQueryService;
import com.dstz.bi.service.IHouseCustomerChangeService;
import com.dstz.bi.util.DataMiddlePlatformUtil;
import com.dstz.component.msg.api.vo.CardTemplateData;
import com.dstz.component.third.msg.engine.util.WxMsgUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/11/5 11:03
 */
@Service
@Slf4j
public class HouseCustomerChangeServiceImpl implements IHouseCustomerChangeService {
  
  @Autowired
  private XinScreenHouseCustomerChangeExamineMapper examineMapper;
  
  @Autowired
  private XinScreenHouseCustomerChangeRecordMapper recordMapper;
  
  @Override
  public HouseCustomerChangeOverallResponse getOverallData(HouseCustomerChangeRequest request) {
    String period = request.getPeriod();
    DateTime dateTime = DateTime.of(period, "yyyy-MM-dd");
    dateTime.setMutable(false);
    String endDate = dateTime.setField(DateField.DAY_OF_MONTH, dateTime.getLastDayOfMonth())
        .setField(DateField.HOUR, 23).setField(DateField.MINUTE, 59).setField(DateField.SECOND, 59)
        .toString("yyyy-MM-dd hh:mm:ss");
    String startDate = dateTime.toString("yyyy-01-01");
    List<JSONObject> clickHouseHouseCustomerChangeRecord = AbDataSourceUtils.switchDataSourceRunWith("clickhouse",
        () -> recordMapper.getClickHouseHouseCustomerChangeRecord(request.getType(), startDate, endDate));
    System.err.println(JSONUtil.toJsonStr(clickHouseHouseCustomerChangeRecord));
    XinScreenHouseCustomerChangeRecord houseCustomerChangeRecord = recordMapper.getHouseCustomerChangeRecordSum(request.getType(), dateTime.year());
    List<String>  projects = recordMapper.getProjects(request.getType(), dateTime.year());
    // 处理可能包含逗号分隔的重复项目名称的情况
    List<String> processedProjects = new ArrayList<>();
    for (String project : projects) {
      if (project != null && project.contains(",")) {
        // 如果项目名称包含逗号，按逗号分割并添加到列表中
        String[] projectArray = project.split(",");
        Collections.addAll(processedProjects, projectArray);
      } else {
        // 如果项目名称不包含逗号，直接添加到列表中
        processedProjects.add(project);
      }
    }
    // 去除重复的项目名称并去除首尾空格
    Set<String> finalProjects = processedProjects.stream()
        .filter(Objects::nonNull)
        .map(String::trim)
        .collect(Collectors.toSet());
    clickHouseHouseCustomerChangeRecord = clickHouseHouseCustomerChangeRecord.stream()
        .filter(item -> {
          String project = item.get("project_name").toString();
          return finalProjects.contains(project);
        })
        .collect(Collectors.toList());
    HouseCustomerChangeOverallResponse response = new HouseCustomerChangeOverallResponse();
    response.setYearActualChange(clickHouseHouseCustomerChangeRecord.size());
    response.setYearEstimateChange(houseCustomerChangeRecord.getYearAndoverCount() == null ? null : houseCustomerChangeRecord.getYearAndoverCount().intValue());
    // 年度换手(报装)预实比
    if (response.getYearActualChange() != null && response.getYearActualChange() != 0 &&
        response.getYearEstimateChange() != null && response.getYearEstimateChange() != 0) {
      double v = BigDecimal.valueOf(response.getYearActualChange())
          .divide(BigDecimal.valueOf(response.getYearEstimateChange()), 2, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP)
          .doubleValue();
      response.setYearPreActual(v + "%");
    } else {
      response.setYearPreActual("0");
    }
    // 年度预估换手(报装)率(%)
    if (houseCustomerChangeRecord.getYearAndoverCount() != null && houseCustomerChangeRecord.getHouseholdCount() != null) {
      double v = BigDecimal.valueOf(houseCustomerChangeRecord.getYearAndoverCount())
          .divide(BigDecimal.valueOf(Double.parseDouble(houseCustomerChangeRecord.getHouseholdCount())), 4, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP)
          .doubleValue();
      response.setYearEstimatePreActual(v + "%");
    } else {
      response.setYearEstimatePreActual("0");
    }
    // 年度实际换手(报装)率(%)
    if (response.getYearActualChange() != null && houseCustomerChangeRecord.getHouseholdCount() != null) {
      double v = BigDecimal.valueOf(response.getYearActualChange())
          .divide(BigDecimal.valueOf(Double.parseDouble(houseCustomerChangeRecord.getHouseholdCount())), 4, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP)
          .doubleValue();
      response.setYearChangeRate(v + "%");
    } else {
      response.setYearChangeRate("0");
    }
    response.setMonthEstimateChange(houseCustomerChangeRecord.getYearMinAndoverCount() == null ? null : houseCustomerChangeRecord.getYearMinAndoverCount().intValue());
    // 本月实际换手
    long count = clickHouseHouseCustomerChangeRecord.stream()
        .filter(item -> {
          DateTime dateTime1 = DateTime.of(item.getLong("create_time"));
          return dateTime1.toString("yyyy-MM").equals(dateTime.toString("yyyy-MM"));
        })
        .count();
    response.setMonthActualChange((int) count);
    // 本月换手(报装)预实比
    if (response.getMonthActualChange() != null && response.getMonthActualChange() != 0 && response.getMonthEstimateChange() != null) {
      double v = BigDecimal.valueOf(response.getMonthActualChange())
          .divide(BigDecimal.valueOf(response.getMonthEstimateChange()), 2, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP)
          .doubleValue();
      response.setMonthPreActual(v + "%");
    } else {
      response.setMonthPreActual("0");
    }
    
    // 上月实际换手
    long lastCount = clickHouseHouseCustomerChangeRecord.stream()
        .filter(item -> {
          DateTime dateTime1 = DateTime.of(item.getLong("create_time"));
          return dateTime1.toString("yyyy-MM").equals(dateTime.offset(DateField.MONTH, -1).toString("yyyy-MM"));
        })
        .distinct().count();
    response.setMonthActualChangeLast((int) lastCount);
    // 上月换手(报装)预实比(%)
    if (response.getMonthActualChangeLast() != null && response.getMonthActualChangeLast() != 0 && response.getMonthEstimateChange() != null) {
      double v = BigDecimal.valueOf(response.getMonthActualChangeLast())
          .divide(BigDecimal.valueOf(response.getMonthEstimateChange()), 2, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP)
          .doubleValue();
      response.setMonthPreActualLast(v + "%");
    } else {
      response.setMonthPreActualLast("0");
    }
    return response;
  }
  
  @Override
  public List<HouseCustomerChangeOverallResponse> getMonthData(HouseCustomerChangeRequest request) {
    String period = request.getPeriod();
    DateTime dateTime = DateTime.of(period, "yyyy-MM-dd");
    String endDate = dateTime.setField(DateField.DAY_OF_MONTH, dateTime.getLastDayOfMonth())
        .setField(DateField.HOUR, 23).setField(DateField.MINUTE, 59).setField(DateField.SECOND, 59)
        .toString("yyyy-MM-dd hh:mm:ss");
    String startDate = dateTime.toString("yyyy-01-01");
    List<JSONObject> clickHouseHouseCustomerChangeRecord = AbDataSourceUtils.switchDataSourceRunWith("clickhouse",
        () -> recordMapper.getClickHouseHouseCustomerChangeRecord(request.getType(), startDate, endDate));
    XinScreenHouseCustomerChangeRecord houseCustomerChangeRecord = recordMapper.getHouseCustomerChangeRecordSum(request.getType(), dateTime.year());
    List<String>  projects = recordMapper.getProjects(request.getType(), dateTime.year());
    // 处理可能包含逗号分隔的重复项目名称的情况
    List<String> processedProjects = new ArrayList<>();
    for (String project : projects) {
        if (project != null && project.contains(",")) {
            // 如果项目名称包含逗号，按逗号分割并添加到列表中
            String[] projectArray = project.split(",");
            Collections.addAll(processedProjects, projectArray);
        } else {
            // 如果项目名称不包含逗号，直接添加到列表中
            processedProjects.add(project);
        }
    }
    // 去除重复的项目名称并去除首尾空格
    Set<String> finalProjects = processedProjects.stream()
            .filter(Objects::nonNull)
            .map(String::trim)
            .collect(Collectors.toSet());
    Map<String, List<JSONObject>> createTime = clickHouseHouseCustomerChangeRecord.stream()
        .filter(item -> {
          String project = item.get("project_name").toString();
          return finalProjects.contains(project);
        })
        .collect(Collectors.groupingBy(item -> {
          DateTime dateTime1 = DateTime.of(item.getLong("create_time"));
          return dateTime1.toString("yyyy-MM");
        }));
    List<HouseCustomerChangeOverallResponse> responseList = createTime.values().stream()
        .map(jsonObjects -> {
          HouseCustomerChangeOverallResponse response = new HouseCustomerChangeOverallResponse();
          response.setMonth(jsonObjects.get(0).get("create_time").toString().substring(0, 7));
          response.setMonthActualChange(jsonObjects.size());
          response.setMonthEstimateChange(houseCustomerChangeRecord.getYearMinAndoverCount() == null ? null : houseCustomerChangeRecord.getYearMinAndoverCount().intValue());
          return response;
        })
        .sorted(Comparator.comparing(HouseCustomerChangeOverallResponse::getMonth)).collect(Collectors.toList());
    return responseList;
  }
  
  @Override
  public List<HouseCustomerChangeOverallResponse> getProjectData(HouseCustomerChangeRequest request) {
    String period = request.getPeriod();
    DateTime dateTime = DateTime.of(period, "yyyy-MM-dd");
    dateTime.setMutable(false);
    String startDate = dateTime.toString("yyyy-01-01");
    String endDate = dateTime.setField(DateField.DAY_OF_MONTH, dateTime.getLastDayOfMonth())
        .setField(DateField.HOUR, 23).setField(DateField.MINUTE, 59).setField(DateField.SECOND, 59)
        .toString("yyyy-MM-dd hh:mm:ss");
    List<JSONObject> clickHouseHouseCustomerChangeRecord = AbDataSourceUtils.switchDataSourceRunWith("clickhouse",
        () -> recordMapper.getClickHouseHouseCustomerChangeRecord(request.getType(), startDate, endDate));
//    String s = DataMiddlePlatformUtil.readFile();
//    List<JSONObject> clickHouseHouseCustomerChangeRecord = JSONUtil.toList(s, JSONObject.class);
    System.err.println("===============");
    System.err.println(JSONUtil.toJsonStr(clickHouseHouseCustomerChangeRecord));
    System.err.println("===============");
    List<XinScreenHouseCustomerChangeRecord> houseCustomerChangeRecord = recordMapper.getHouseCustomerChangeRecord(request.getType(), dateTime.year());
    List<HouseCustomerChangeOverallResponse> responseList = new ArrayList<>();
    for (XinScreenHouseCustomerChangeRecord row : houseCustomerChangeRecord) {
      String projectName = row.getProjectName();
      HouseCustomerChangeOverallResponse r = new HouseCustomerChangeOverallResponse();
      List<JSONObject> jsonObjects = new ArrayList<>();
      if (row.getLrProjectName() != null) {
        String[] split = row.getLrProjectName().split(",");
        List<String> list = Arrays.asList(split);
        jsonObjects = clickHouseHouseCustomerChangeRecord.stream()
            .filter(item -> list.contains(item.get("project_name").toString()))
            .collect(Collectors.toList());
      }
      r.setRegion(row.getRegion());
      r.setProject(projectName);
      r.setStore(projectName);
      r.setHouseholdCount(row.getHouseholdCount());
      r.setYearActualChange(jsonObjects.size());
      r.setYearEstimateChange(row.getYearAndoverCount().intValue());
      // 年度预估换手率(%)
      if (r.getYearEstimateChange() != null && r.getHouseholdCount() != null) {
        double v = BigDecimal.valueOf(r.getYearEstimateChange())
            .divide(BigDecimal.valueOf(Double.parseDouble(r.getHouseholdCount())), 4, RoundingMode.HALF_UP)
            .multiply(BigDecimal.valueOf(100))
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
        r.setYearEstimatePreActual(v + "%");
      } else {
        r.setYearEstimatePreActual("0");
      }
      // 年度实际换手率(%)
      if (r.getYearActualChange() != null && r.getHouseholdCount() != null) {
        double v = BigDecimal.valueOf(r.getYearActualChange())
            .divide(BigDecimal.valueOf(Double.parseDouble(r.getHouseholdCount())), 4, RoundingMode.HALF_UP)
            .multiply(BigDecimal.valueOf(100))
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
        r.setYearChangeRate(v + "%");
      } else {
        r.setYearChangeRate("0");
      }
      // 上月实际换手
      r.setMonthEstimateChange(row.getYearMinAndoverCount() == null ? null : row.getYearMinAndoverCount().intValue());
      long lastCount = jsonObjects.stream()
          .filter(item -> {
            DateTime dateTime1 = DateTime.of(item.getLong("create_time"));
            return dateTime1.toString("yyyy-MM").equals(dateTime.offset(DateField.MONTH, -1).toString("yyyy-MM"));
          })
          .distinct().count();
      r.setMonthActualChangeLast((int) lastCount);
      // 上月换手预实比(%)
      if (r.getMonthActualChangeLast() != null && r.getMonthActualChangeLast() != 0 && r.getMonthEstimateChange() != null) {
        double v = BigDecimal.valueOf(r.getMonthActualChangeLast())
            .divide(BigDecimal.valueOf(r.getMonthEstimateChange()), 2, RoundingMode.HALF_UP)
            .multiply(BigDecimal.valueOf(100))
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
        r.setMonthPreActual(v + "%");
      } else {
        r.setMonthPreActual("0");
      }
      // 本月实际换手
      long count = jsonObjects.stream()
          .filter(item -> {
            DateTime dateTime1 = DateTime.of(item.getLong("create_time"));
            return dateTime1.toString("yyyy-MM").equals(dateTime.toString("yyyy-MM"));
          }).distinct()
          .count();
      r.setMonthActualChange((int) count);
      // 本月换手(报装)预实比
      if (r.getMonthActualChange() != null && r.getMonthActualChange() != 0 && r.getMonthEstimateChange() != null) {
        double v = BigDecimal.valueOf(r.getMonthActualChange())
            .divide(BigDecimal.valueOf(r.getMonthEstimateChange()), 4, RoundingMode.HALF_UP)
            .multiply(BigDecimal.valueOf(100))
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
        r.setMonthPreActualLast(v + "%");
        if (v >= 100) {
          r.setWarning("红");
        } else if (v >= 50) {
          r.setWarning("橙");
        } else {
          r.setWarning("绿");
        }
      } else {
        r.setMonthPreActualLast("0");
      }
      responseList.add(r);
    }
    return responseList;
  }
  
  @Override
  public void sendMessage(HouseCustomerChangeRequest request) {
    CardTemplateData content = new CardTemplateData();
    content.setCardTitle("项目换手率");
    content.setCardContent("hello");
    content.setCardUrl("http://117.158.24.187:21104/xinmeta/agile-bpm-5-10/agile-bpm/-/jobs/12513");
    
    WxMsgUtil.sendMsg_QY("HuiChangGeDeGu", content);
  }
}
