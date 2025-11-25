package com.dstz.bi.util.computeCollection;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.json.JSONUtil;
import com.dstz.bi.response.moduleFinance.MonthlyParkingFeeReportResponse;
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
 * @date 2025/9/26 14:51
 */
@Slf4j
public class MonthlyParkingFeeReportComputeCollection {
  
  
  @Data
  private static class LevelConfig {
    String levelName;
    List<MonthlyParkingFeeReportResponse> cachedList;
    String cachedValue;
    
    double factor;
    
    LevelConfig(String levelName, List<MonthlyParkingFeeReportResponse> cachedList, String cachedValue, double factor) {
      this.levelName = levelName;
      this.cachedList = cachedList;
      this.cachedValue = cachedValue;
      this.factor = factor;
    }
  }
  
  public static List<MonthlyParkingFeeReportResponse> getComputeCollection(List<MonthlyParkingFeeReportResponse> results) {
    List<MonthlyParkingFeeReportResponse> mergedList = new ArrayList<>();
    List<LevelConfig> levelConfigs = Arrays.asList(
        new LevelConfig("ProjectName", new ArrayList<>(), null, 1000),
        new LevelConfig("ProjectRegion", new ArrayList<>(), null, 1),
        new LevelConfig("CityCompany", new ArrayList<>(), null, 10),
        new LevelConfig("RegionalCompany", new ArrayList<>(), null, 100)
    );
    for (MonthlyParkingFeeReportResponse row : results) {
      // 处理每个层级
      for (LevelConfig config : levelConfigs) {
        String currentValue = getLevelValue(row, config.levelName);
        log.info("当前执行: {}, 合计缓存: {}", currentValue, config.cachedValue);
        // 检测层级变化时生成合计
        if (!currentValue.equals(config.cachedValue) && !config.cachedList.isEmpty()) {
          log.info("本次合计层级: {}", config.levelName);
          MonthlyParkingFeeReportResponse sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
          log.info("本次合计样本: {}", sampleItem);
          MonthlyParkingFeeReportResponse hrPersonChangeReportWeeklyResponse = getLevelTotal(config.cachedList, sampleItem);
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
        MonthlyParkingFeeReportResponse sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
        log.info("本次合计样本: {}", sampleItem);
        MonthlyParkingFeeReportResponse hrPersonChangeReportWeeklyResponse = getLevelTotal(config.cachedList, sampleItem);
        log.info("本次合计结果: {}", hrPersonChangeReportWeeklyResponse);
        mergedList.add(hrPersonChangeReportWeeklyResponse);
        config.cachedList.clear();
      }
    }
    
    return mergedList;
  }
  
  
  private static MonthlyParkingFeeReportResponse getLevelTotal(List<MonthlyParkingFeeReportResponse> group, MonthlyParkingFeeReportResponse sampleItem) {
    List<MonthlyParkingFeeReportResponse> filterBySamp = group;
    // 生成层级合计
    String empty = "-";
    MonthlyParkingFeeReportResponse levelTotal = new MonthlyParkingFeeReportResponse();
    levelTotal.setProjectName(sampleItem.getProjectName());
    levelTotal.setProjectRegion(sampleItem.getProjectRegion());
    levelTotal.setRegionalCompany(sampleItem.getRegionalCompany());
    levelTotal.setCityCompany(sampleItem.getCityCompany());
    
    
    for (MonthlyParkingFeeReportResponse row : filterBySamp) {
      levelTotal.setCumulativeFinish(NumberUtil.add(levelTotal.getCumulativeFinish(), row.getCumulativeFinish()));
      levelTotal.setCumulativeBudget(NumberUtil.add(levelTotal.getCumulativeBudget(), row.getCumulativeBudget()));
      levelTotal.setCumulativeSystem(NumberUtil.add(levelTotal.getCumulativeSystem(), row.getCumulativeSystem()));
      levelTotal.setCumulativeAdjust(NumberUtil.add(levelTotal.getCumulativeAdjust(), row.getCumulativeAdjust()));
      levelTotal.setCumulativeDifference(NumberUtil.add(levelTotal.getCumulativeDifference(), row.getCumulativeDifference()));
      levelTotal.setMonthlyCumulativeBudget(NumberUtil.add(levelTotal.getMonthlyCumulativeBudget(), row.getMonthlyCumulativeBudget()));
      levelTotal.setMonthlyCumulativeSystem(NumberUtil.add(levelTotal.getMonthlyCumulativeSystem(), row.getMonthlyCumulativeSystem()));
      levelTotal.setMonthlyCumulativeFinish(NumberUtil.add(levelTotal.getMonthlyCumulativeSystem(), row.getMonthlyCumulativeFinish()));
      levelTotal.setMonthlyCumulativeDifference(NumberUtil.add(levelTotal.getMonthlyCumulativeDifference(), row.getMonthlyCumulativeDifference()));
      levelTotal.setYoyCumulativeFinish(NumberUtil.add(levelTotal.getYoyCumulativeFinish(), row.getYoyCumulativeFinish()));
      
    }
    monthlyParkingFeeReportSetComputeData(levelTotal);
    
    return levelTotal;
    
  }
  
  private static String getLevelValue(MonthlyParkingFeeReportResponse item, String levelName) {
    switch (levelName) {
      case "RegionalCompany":
        return item.getRegionalCompany();
      case "CityCompany":
        return item.getRegionalCompany() + "-" + item.getCityCompany();
      case "ProjectRegion":
        return item.getRegionalCompany() + "-" + item.getCityCompany() + "-" + item.getProjectRegion();
      case "ProjectName":
        return item.getRegionalCompany() + "-" + item.getCityCompany() + "-" + item.getProjectRegion() + "-" + item.getProjectName();
      default:
        throw new IllegalArgumentException("未知层级类型");
    }
  }
  
  private static MonthlyParkingFeeReportResponse buildSampleItem(String levelName, MonthlyParkingFeeReportResponse item) {
    MonthlyParkingFeeReportResponse sampleItem = new MonthlyParkingFeeReportResponse();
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
  
  private static void monthlyParkingFeeReportSetComputeData(MonthlyParkingFeeReportResponse row) {
    if (row.getCumulativeBudget() != null && row.getCumulativeBudget() != 0) {
      // 累计完成率 (累计完成 / 累计预算)
      row.setCumulativeFinishRate(BigDecimal.valueOf(row.getCumulativeFinish() == null ? 0 : row.getCumulativeFinish())
          .divide(BigDecimal.valueOf(row.getCumulativeBudget() == null || row.getCumulativeBudget() == 0 ? 1 : row.getCumulativeBudget()), 2, RoundingMode.HALF_UP)
          .multiply(new BigDecimal(100))
          .setScale(2, RoundingMode.HALF_UP)
          .toPlainString());
    }
    // 累计差额 (累计完成 - 累计预算)
    row.setCumulativeDifference(BigDecimal.valueOf(row.getCumulativeFinish() == null ? 0 : row.getCumulativeFinish())
        .subtract(BigDecimal.valueOf(row.getCumulativeBudget() == null ? 0 : row.getCumulativeBudget()))
        .setScale(2, RoundingMode.HALF_UP)
        .doubleValue());
    
    if (row.getCumulativeBudget() != null && row.getCumulativeBudget() != 0) {
      // 当月完成率 (当月完成 / 当月预算)
      row.setMonthlyCumulativeFinishRate(BigDecimal.valueOf(row.getMonthlyCumulativeFinish() == null ? 0 : row.getMonthlyCumulativeFinish())
          .divide(BigDecimal.valueOf(row.getCumulativeBudget() == null || row.getCumulativeBudget() == 0 ? 1 : row.getCumulativeBudget()), 2, RoundingMode.HALF_UP)
          .multiply(new BigDecimal(100))
          .setScale(2, RoundingMode.HALF_UP)
          .toPlainString());
    }
    // 当月差额 (当月完成 - 当月预算)
    row.setMonthlyCumulativeDifference(BigDecimal.valueOf(row.getMonthlyCumulativeFinish() == null ? 0 : row.getMonthlyCumulativeFinish())
        .subtract(BigDecimal.valueOf(row.getMonthlyCumulativeBudget() == null ? 0 : row.getMonthlyCumulativeBudget()))
        .setScale(2, RoundingMode.HALF_UP)
        .doubleValue());
    
    // 增幅 (累计实收 - 同期金额)
    row.setIncrease(BigDecimal.valueOf(row.getCumulativeFinish() == null ? 0 : row.getCumulativeFinish())
        .subtract(BigDecimal.valueOf(row.getYoyCumulativeFinish() == null ? 0 : row.getYoyCumulativeFinish()))
        .setScale(2, RoundingMode.HALF_UP)
        .doubleValue());
    
  }
  
  
}
