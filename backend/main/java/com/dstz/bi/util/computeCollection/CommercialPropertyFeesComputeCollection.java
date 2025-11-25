package com.dstz.bi.util.computeCollection;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.dstz.bi.response.modulePlanAssessment.CommercialPropertyFeesResponse;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/9/19 11:29
 */
@Slf4j
public class CommercialPropertyFeesComputeCollection {
  
  @Data
  private static class LevelConfig {
    String levelName;
    List<CommercialPropertyFeesResponse> cachedList;
    String cachedValue;
    
    double factor;
    
    LevelConfig(String levelName, List<CommercialPropertyFeesResponse> cachedList, String cachedValue, double factor) {
      this.levelName = levelName;
      this.cachedList = cachedList;
      this.cachedValue = cachedValue;
      this.factor = factor;
    }
  }
  
  public static List<CommercialPropertyFeesResponse> getComputeCollection(List<CommercialPropertyFeesResponse> results) {
    List<CommercialPropertyFeesResponse> mergedList = new ArrayList<>();
    List<LevelConfig> levelConfigs = Arrays.asList(
        new LevelConfig("ProjectName", new ArrayList<>(), null, 1000),
        new LevelConfig("ProjectRegion", new ArrayList<>(), null, 1),
        new LevelConfig("CityCompany", new ArrayList<>(), null, 10),
        new LevelConfig("RegionalCompany", new ArrayList<>(), null, 100)
    );
    for (CommercialPropertyFeesResponse row : results) {
      // 处理每个层级
      for (LevelConfig config : levelConfigs) {
        String currentValue = getLevelValue(row, config.levelName);
        log.info("当前执行: {}, 合计缓存: {}", currentValue, config.cachedValue);
        // 检测层级变化时生成合计
        if (!currentValue.equals(config.cachedValue) && !config.cachedList.isEmpty()) {
          log.info("本次合计层级: {}", config.levelName);
          CommercialPropertyFeesResponse sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
          log.info("本次合计样本: {}", sampleItem);
          CommercialPropertyFeesResponse hrPersonChangeReportWeeklyResponse = getLevelTotal(config.cachedList, sampleItem);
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
        CommercialPropertyFeesResponse sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
        log.info("本次合计样本: {}", sampleItem);
        CommercialPropertyFeesResponse hrPersonChangeReportWeeklyResponse = getLevelTotal(config.cachedList, sampleItem);
        log.info("本次合计结果: {}", hrPersonChangeReportWeeklyResponse);
        mergedList.add(hrPersonChangeReportWeeklyResponse);
        config.cachedList.clear();
      }
    }
    
    return mergedList;
  }
  
  private static CommercialPropertyFeesResponse getLevelTotal(List<CommercialPropertyFeesResponse> group, CommercialPropertyFeesResponse sampleItem) {
    // 生成层级合计
    CommercialPropertyFeesResponse levelTotal = new CommercialPropertyFeesResponse();
    levelTotal.setProjectName(sampleItem.getProjectName());
    levelTotal.setProjectRegion(sampleItem.getProjectRegion());
    levelTotal.setRegionalCompany(sampleItem.getRegionalCompany());
    levelTotal.setCityCompany(sampleItem.getCityCompany());
    for (CommercialPropertyFeesResponse o : group) {
      levelTotal.setYearReceived(o.getYearReceived());
      levelTotal.setYearAccrued(o.getYearAccrued());
      levelTotal.setMonthReceived(o.getMonthReceived());
      levelTotal.setDayReceived(o.getDayReceived());
      levelTotal.setAccruedHousehold(o.getAccruedHousehold());
      levelTotal.setReceivedHousehold(o.getReceivedHousehold());
    }
    if (levelTotal.getYearAccrued() != null && levelTotal.getYearReceived() != null &&
        levelTotal.getYearAccrued() > 0 && levelTotal.getYearReceived() > 0) {
      BigDecimal bigDecimal = BigDecimal.valueOf(levelTotal.getYearReceived())
          .divide(BigDecimal.valueOf(levelTotal.getYearAccrued()), 4, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP);
      levelTotal.setYearCollectionRate(bigDecimal.doubleValue());
    }
    
    if (levelTotal.getYearAccrued() != null && levelTotal.getMonthReceived() != null &&
        levelTotal.getYearAccrued() > 0 && levelTotal.getMonthReceived() > 0) {
      BigDecimal bigDecimal = BigDecimal.valueOf(levelTotal.getMonthReceived())
          .divide(BigDecimal.valueOf(levelTotal.getYearAccrued()), 4, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP);
      levelTotal.setMonthCollectionRate(bigDecimal.doubleValue());
    }
    
    if (levelTotal.getYearAccrued() != null && levelTotal.getDayReceived() != null &&
        levelTotal.getYearAccrued() > 0 && levelTotal.getDayReceived() > 0) {
      BigDecimal bigDecimal = BigDecimal.valueOf(levelTotal.getDayReceived())
          .divide(BigDecimal.valueOf(levelTotal.getYearAccrued()), 4, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP);
      levelTotal.setDayCollectionRate(bigDecimal.doubleValue());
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
  
  private static CommercialPropertyFeesResponse buildSampleItem(String levelName, CommercialPropertyFeesResponse item) {
    CommercialPropertyFeesResponse sampleItem = new CommercialPropertyFeesResponse();
    switch (levelName) {
      case "RegionalCompany":
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getRegionalCompany());
        sampleItem.setProjectRegion(item.getRegionalCompany());
        sampleItem.setProjectName(item.getRegionalCompany());
        break;
      case "CityCompany":
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getCityCompany());
        sampleItem.setProjectRegion(item.getCityCompany());
        sampleItem.setProjectName(item.getCityCompany());
        break;
      case "ProjectRegion":
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getCityCompany());
        sampleItem.setProjectRegion(item.getProjectRegion());
        sampleItem.setProjectName(item.getProjectRegion());
        break;
      case "ProjectName":
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getCityCompany());
        sampleItem.setProjectRegion(item.getProjectRegion());
        sampleItem.setProjectName(item.getProjectName());
        break;
      default:
        break;
    }
    return sampleItem;
  }
  
  
}
