package com.dstz.bi.util.computeCollection;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.dstz.bi.service.impl.ModulePlanAssessmentServiceImpl;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

/**
 * 督办任务汇总工具
 * @author rorschachy
 * @version 1.0
 * @date 2025/9/19 11:25
 */
@Slf4j
public class SuperviseTaskComputeCollection {
  
  @Data
  private static class LevelConfig {
    String levelName;
    JSONArray cachedList;
    String cachedValue;
    
    double factor;
    
    LevelConfig(String levelName, JSONArray cachedList, String cachedValue, double factor) {
      this.levelName = levelName;
      this.cachedList = cachedList;
      this.cachedValue = cachedValue;
      this.factor = factor;
    }
  }
  
  public static JSONArray getComputeCollection(JSONArray results) {
    JSONArray mergedList = new JSONArray();
    List<LevelConfig> levelConfigs = Arrays.asList(
        new LevelConfig("ProjectName", new JSONArray(), null, 1000),
        new LevelConfig("ProjectRegion", new JSONArray(), null, 1),
        new LevelConfig("CityCompany", new JSONArray(), null, 10),
        new LevelConfig("RegionalCompany", new JSONArray(), null, 100)
    );
    for (Object row : results) {
      // 处理每个层级
      for (LevelConfig config : levelConfigs) {
        String currentValue = getLevelValue(row, config.levelName);
        log.info("当前执行: {}, 合计缓存: {}", currentValue, config.cachedValue);
        // 检测层级变化时生成合计
        if (!currentValue.equals(config.cachedValue) && !config.cachedList.isEmpty()) {
          log.info("本次合计层级: {}", config.levelName);
          JSONObject sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
          log.info("本次合计样本: {}", sampleItem);
          JSONObject hrPersonChangeReportWeeklyResponse = getLevelTotal(config.cachedList, sampleItem);
          log.info("本次合计结果: {}", hrPersonChangeReportWeeklyResponse);
          mergedList.add(hrPersonChangeReportWeeklyResponse);
          config.cachedList.clear();
        }
        // 更新缓存值并添加当前项
        config.cachedValue = currentValue;
        config.cachedList.add(row);
      }
      mergedList.add(row);
    }
    for (LevelConfig config : levelConfigs) {
      if (!config.cachedList.isEmpty()) {
        log.info("本次合计层级: {}", config.levelName);
        JSONObject sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
        log.info("本次合计样本: {}", sampleItem);
        JSONObject hrPersonChangeReportWeeklyResponse = getLevelTotal(config.cachedList, sampleItem);
        log.info("本次合计结果: {}", hrPersonChangeReportWeeklyResponse);
        mergedList.add(hrPersonChangeReportWeeklyResponse);
        config.cachedList.clear();
      }
    }
    
    return mergedList;
  }
  
  
  private static JSONObject getLevelTotal(JSONArray group, JSONObject sampleItem) {
    JSONArray filterBySamp = group;
    // 生成层级合计
    String empty = "-";
    JSONObject levelTotal = new JSONObject();
    levelTotal.putAll(sampleItem);
    
    for (Object o : filterBySamp) {
      JSONObject row = JSONUtil.parseObj(o);
      if (!empty.equals(row.getStr("total_num"))) {
        levelTotal.set("total_num", (NumberUtil.add(levelTotal.getStr("total_num"), row.getStr("total_num")).toString()));
      }
      if (!empty.equals(row.getStr("complete_flag"))) {
        levelTotal.set("complete_flag", (NumberUtil.add(levelTotal.getStr("complete_flag"), row.getStr("complete_flag")).toString()));
      }
      
    }
    int totalNum = Integer.parseInt(levelTotal.getStr("total_num"));
    int completeFlag = Integer.parseInt(levelTotal.getStr("complete_flag"));
    levelTotal.set("complete_rate", "0");
    if (completeFlag > 0) {
      BigDecimal bigDecimal = BigDecimal.valueOf(completeFlag)
          .divide(BigDecimal.valueOf(totalNum), 4, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP);
      levelTotal.set("complete_rate", bigDecimal.toPlainString());
    }
    
    return levelTotal;
    
  }
  
  private static String getLevelValue(Object item, String levelName) {
    JSONObject jsonObject = JSONUtil.parseObj(item);
    switch (levelName) {
      case "RegionalCompany":
        return jsonObject.getStr("regionalCompany");
      case "CityCompany":
        return jsonObject.getStr("regionalCompany") + "-" + jsonObject.getStr("cityCompany");
      case "ProjectRegion":
        return jsonObject.getStr("regionalCompany") + "-" + jsonObject.getStr("cityCompany") + "-" + jsonObject.getStr("projectRegion");
      case "ProjectName":
        return jsonObject.getStr("regionalCompany") + "-" + jsonObject.getStr("cityCompany") + "-" + jsonObject.getStr("projectRegion") + "-" + jsonObject.getStr("projectName");
      default:
        throw new IllegalArgumentException("未知层级类型");
    }
  }
  
  private static JSONObject buildSampleItem(String levelName, Object item) {
    JSONObject sampleItem = new JSONObject();
    JSONObject jsonObject = JSONUtil.parseObj(item);
    switch (levelName) {
      case "RegionalCompany":
        sampleItem.set("regionalCompany", jsonObject.getStr("regionalCompany"));
        sampleItem.set("cityCompany", jsonObject.getStr("regionalCompany"));
        sampleItem.set("projectRegion", jsonObject.getStr("regionalCompany"));
        sampleItem.set("projectName", jsonObject.getStr("regionalCompany"));
        break;
      case "CityCompany":
        sampleItem.set("regionalCompany", jsonObject.getStr("regionalCompany"));
        sampleItem.set("cityCompany", jsonObject.getStr("cityCompany"));
        sampleItem.set("projectRegion", jsonObject.getStr("cityCompany"));
        sampleItem.set("projectName", jsonObject.getStr("cityCompany"));
        break;
      case "ProjectRegion":
        sampleItem.set("regionalCompany", jsonObject.getStr("regionalCompany"));
        sampleItem.set("cityCompany", jsonObject.getStr("cityCompany"));
        sampleItem.set("projectRegion", jsonObject.getStr("projectRegion"));
        sampleItem.set("projectName", jsonObject.getStr("projectRegion"));
        break;
      case "ProjectName":
        sampleItem.set("regionalCompany", jsonObject.getStr("regionalCompany"));
        sampleItem.set("cityCompany", jsonObject.getStr("cityCompany"));
        sampleItem.set("projectRegion", jsonObject.getStr("projectRegion"));
        sampleItem.set("projectName", jsonObject.getStr("projectName"));
        break;
      default:
        break;
    }
    return sampleItem;
  }

}
