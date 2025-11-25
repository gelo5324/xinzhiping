package com.dstz.bi.service.impl;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dstz.base.common.utils.UserContextUtils;
import com.dstz.base.utils.AbDataSourceUtils;
import com.dstz.bi.mapper.*;
import com.dstz.bi.model.*;
import com.dstz.bi.request.moduleHr.ChangeEnterExitForFormationRequest;
import com.dstz.bi.request.moduleHr.ChangeEnterExitForTransferDetailRequest;
import com.dstz.bi.request.moduleHr.HrPersonChangeReportWeeklyRequest;
import com.dstz.bi.response.HrPermissionTreeResponse;
import com.dstz.bi.response.module400.WorkOrder400Response;
import com.dstz.bi.response.moduleHr.HrPersonChangeReportWeeklyResponse;
import com.dstz.bi.service.IModuleHrService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/5 10:08
 */
@Service
@Slf4j
public class ModuleHrServiceImpl implements IModuleHrService {
  
  @Autowired
  private XinScreenRemoteQuerySqlLrMapper remoteQuerySqlLrMapper;
  
  @Autowired
  private XinScreenHrReportPermissionMapper hrReportPermissionMapper;
  
  @Autowired
  private XinScreenHrReportProjectFormationMapper hrReportProjectFormationMapper;
  
  @Autowired
  private XinScreenHrReportEmployeeEntryExitMapper hrReportEmployeeEntryExitMapper;
  
  @Autowired
  private XinScreenHrReportTransferDetailMapper hrReportTransferDetailMapper;
  
  @Autowired
  private DynamicQueryMapper dynamicQueryMapper;
  
  
  @Override
  public List<HrPersonChangeReportWeeklyResponse> getHrPersonChangeReportWeekly(HrPersonChangeReportWeeklyRequest request) {
    List<HrPersonChangeReportWeeklyResponse> results = null;
    try {
      XinScreenRemoteQuerySqlLr xinScreenRemoteQuerySqlLr = remoteQuerySqlLrMapper.selectOne(
          new LambdaQueryWrapper<XinScreenRemoteQuerySqlLr>()
              .eq(XinScreenRemoteQuerySqlLr::getSearchCode, "hr_person_change_report_weekly"));
      // 构建SQL
      String sql = buildSql(xinScreenRemoteQuerySqlLr, request);
      
      // 执行查询
      List<Map<String, Object>> maps = AbDataSourceUtils.switchDataSourceRunWith(
          xinScreenRemoteQuerySqlLr.getSourceCode(),
          () -> dynamicQueryMapper.getWorkOrder400sql(sql));
//      System.err.println("============================");
//      System.err.println(JSONUtil.toJsonStr(maps));
//      System.err.println("============================");
//      String s = readFileToString("/Users/rorschachy/git/xy/agile-bpm/ab-bi/src/main/java/com/dstz/bi/service/impl/readtext.txt");
//      List<Map> maps = JSONUtil.toList(s, Map.class);
      
      results = processResults(maps);
      results = computeCollection(results);
    } catch (Exception e) {
      log.error("人力资源周报处理异常: {}", e.getMessage(), e);
    }
    return results;
  }
  
  @Override
  public void getHrPersonChangeReportWeeklyExport(List<HrPersonChangeReportWeeklyResponse> hrPersonChangeReportWeekly, HttpServletResponse response) {
    // 新增导出逻辑
    try {
      // 设置响应头
      response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
      response.setCharacterEncoding("utf-8");
      String fileName = "人事异动周报汇总表.xlsx";
      String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
      response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName);
      
      
      // 使用POI导出
      Workbook workbook = new XSSFWorkbook();
      Sheet sheet = workbook.createSheet("人事异动周报汇总表");
      
      // 创建表头
      Row headerRow = sheet.createRow(0);
      String[] headersFirstRow = {"项目/部门名称", "层级", "岗位", "定编人数", "上周人数", "新聘人数", "离职人数", "调入人数", "调出人数", "现有人数", "超/缺编人数", "到岗率", "新聘率", "离职率", "流失率"};
      for (int i = 0; i < headersFirstRow.length; i++) {
        headerRow.createCell(i).setCellValue(headersFirstRow[i]);
      }
      
      // 设置表头背景颜色
      CellStyle headerStyle = workbook.createCellStyle();
      headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
      headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
      
      for (int i = 0; i < headersFirstRow.length; i++) {
        headerRow.getCell(i).setCellStyle(headerStyle);
      }
      
      // 填充数据
      int rowNum = 1;
      
      for (HrPersonChangeReportWeeklyResponse hrPersonChangeReportWeeklyResponse : hrPersonChangeReportWeekly) {
        Row row = sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(hrPersonChangeReportWeeklyResponse.getProjectName());
        row.createCell(1).setCellValue(hrPersonChangeReportWeeklyResponse.getLevel());
        row.createCell(2).setCellValue(hrPersonChangeReportWeeklyResponse.getPost());
        row.createCell(3).setCellValue(hrPersonChangeReportWeeklyResponse.getStaffNumber());
        row.createCell(4).setCellValue(hrPersonChangeReportWeeklyResponse.getLastWeekNumber());
        row.createCell(5).setCellValue(hrPersonChangeReportWeeklyResponse.getNewHiresNumber());
        row.createCell(6).setCellValue(hrPersonChangeReportWeeklyResponse.getLeaversNumber());
        row.createCell(7).setCellValue(hrPersonChangeReportWeeklyResponse.getTransferInNumber());
        row.createCell(8).setCellValue(hrPersonChangeReportWeeklyResponse.getTransferOutNumber());
        row.createCell(9).setCellValue(hrPersonChangeReportWeeklyResponse.getAvailableNumber());
        row.createCell(10).setCellValue(hrPersonChangeReportWeeklyResponse.getLackOfOverStaffing());
        row.createCell(11).setCellValue(hrPersonChangeReportWeeklyResponse.getAttendanceRate());
        row.createCell(12).setCellValue(hrPersonChangeReportWeeklyResponse.getNewHiresRate());
        row.createCell(13).setCellValue(hrPersonChangeReportWeeklyResponse.getLeaversRate());
        row.createCell(14).setCellValue(hrPersonChangeReportWeeklyResponse.getChurnRate());
      }
      // 写入输出流
      workbook.write(response.getOutputStream());
      workbook.close();
    } catch (Exception ex) {
      ex.printStackTrace();
    }
  }
  
  @Override
  public List<HrPermissionTreeResponse> getHrPermissionTree() {
    // 使用DISTINCT查询获取唯一的 belong_, regional_company_, city_company_, project_region_, projectname_ 组合
    List<XinScreenHrReportProjectFormation> xinScreenHrReportPermissions = hrReportProjectFormationMapper.selectPermissionSelect();
    
    // 使用多级分组构建树形结构：物业公司 -> 区域公司 -> 城市公司 -> 所属大区 -> 项目名称
    Map<String, Map<String, Map<String, Map<String, List<XinScreenHrReportProjectFormation>>>>> groupedData = xinScreenHrReportPermissions.stream()
        .collect(Collectors.groupingBy(XinScreenHrReportProjectFormation::getBelong,
            Collectors.groupingBy(XinScreenHrReportProjectFormation::getRegionalCompany,
                Collectors.groupingBy(XinScreenHrReportProjectFormation::getCityCompany,
                    Collectors.groupingBy(XinScreenHrReportProjectFormation::getProjectRegion)))));
    
    List<HrPermissionTreeResponse> result = new ArrayList<>();
    
    // 构建物业公司层级
    groupedData.forEach((belong, regionalCompanies) -> {
      HrPermissionTreeResponse belongNode = new HrPermissionTreeResponse();
      belongNode.setName(belong);
      belongNode.setType("BELONG");
      belongNode.setBelong(belong);
      
      // 构建区域公司层级
      List<HrPermissionTreeResponse> regionalNodes = new ArrayList<>();
      regionalCompanies.forEach((regionalCompany, cityCompanies) -> {
        HrPermissionTreeResponse regionalNode = new HrPermissionTreeResponse();
        regionalNode.setName(regionalCompany);
        regionalNode.setType("REGIONAL_COMPANY");
        regionalNode.setBelong(belong);
        regionalNode.setRegionalCompany(regionalCompany);
        
        // 构建城市公司层级
        List<HrPermissionTreeResponse> cityNodes = new ArrayList<>();
        cityCompanies.forEach((cityCompany, projectRegions) -> {
          HrPermissionTreeResponse cityNode = new HrPermissionTreeResponse();
          cityNode.setName(cityCompany);
          cityNode.setType("CITY_COMPANY");
          cityNode.setBelong(belong);
          cityNode.setRegionalCompany(regionalCompany);
          cityNode.setCityCompany(cityCompany);
          
          // 构建所属大区层级
          List<HrPermissionTreeResponse> regionNodes = new ArrayList<>();
          projectRegions.forEach((projectRegion, projects) -> {
            HrPermissionTreeResponse regionNode = new HrPermissionTreeResponse();
            regionNode.setName(projectRegion);
            regionNode.setType("PROJECT_REGION");
            regionNode.setBelong(belong);
            regionNode.setRegionalCompany(regionalCompany);
            regionNode.setCityCompany(cityCompany);
            regionNode.setProjectRegion(projectRegion);
            
            // 构建项目名称列表
            List<HrPermissionTreeResponse> projectNodes = projects.stream()
                .map(p -> {
                  HrPermissionTreeResponse projectNode = new HrPermissionTreeResponse();
                  projectNode.setName(p.getProjectName());
                  projectNode.setType("PROJECT_NAME");
                  projectNode.setBelong(belong);
                  projectNode.setRegionalCompany(regionalCompany);
                  projectNode.setCityCompany(cityCompany);
                  projectNode.setProjectRegion(projectRegion);
                  projectNode.setProjectName(p.getProjectName());
                  projectNode.setProjectId(p.getProjectId());
                  return projectNode;
                })
                .collect(Collectors.toList());
            
            regionNode.setChildren(projectNodes);
            regionNodes.add(regionNode);
          });
          
          cityNode.setChildren(regionNodes);
          cityNodes.add(cityNode);
        });
        
        regionalNode.setChildren(cityNodes);
        regionalNodes.add(regionalNode);
      });
      
      belongNode.setChildren(regionalNodes);
      result.add(belongNode);
    });
    
    return result;
  }
  
  @Override
  public int changeEnterExitForFormation(ChangeEnterExitForFormationRequest request) {
    XinScreenHrReportProjectFormation rawFormation = hrReportProjectFormationMapper
        .selectById(request.getId());
    if (rawFormation == null) {
      return 0;
    }
    XinScreenHrReportProjectFormation change = request.getChange();
    XinScreenHrReportEmployeeEntryExit updater = new XinScreenHrReportEmployeeEntryExit();
    if (!rawFormation.getBelong().equals(change.getBelong())) {
      updater.setBelong(change.getBelong());
    }
    if (!rawFormation.getRegionalCompany().equals(change.getRegionalCompany())) {
      updater.setRegionalCompany(change.getRegionalCompany());
    }
    if (!rawFormation.getCityCompany().equals(change.getCityCompany())) {
      updater.setCityCompany(change.getCityCompany());
    }
    if (!rawFormation.getProjectRegion().equals(change.getProjectRegion())) {
      updater.setProjectRegion(change.getProjectRegion());
    }
    if (!rawFormation.getProjectName().equals(change.getProjectName())) {
      updater.setProjectName(change.getProjectName());
    }
    
    return hrReportEmployeeEntryExitMapper.update(updater, new LambdaQueryWrapper<XinScreenHrReportEmployeeEntryExit>()
        .eq(XinScreenHrReportEmployeeEntryExit::getBelong, rawFormation.getBelong())
        .eq(XinScreenHrReportEmployeeEntryExit::getRegionalCompany, rawFormation.getRegionalCompany())
        .eq(XinScreenHrReportEmployeeEntryExit::getCityCompany, rawFormation.getCityCompany())
        .eq(XinScreenHrReportEmployeeEntryExit::getProjectRegion, rawFormation.getProjectRegion())
        .eq(XinScreenHrReportEmployeeEntryExit::getProjectName, rawFormation.getProjectName())
        .eq(XinScreenHrReportEmployeeEntryExit::getPosition, rawFormation.getPosition()));
    
    
  }
  
  @Override
  public int changeEnterExitForTransferDetail(ChangeEnterExitForTransferDetailRequest request) {
//    XinScreenHrReportTransferDetail rawFormation = hrReportTransferDetailMapper.selectById(request.getId());
//    if (rawFormation == null) {
//      return 0;
//    }
    XinScreenHrReportTransferDetail change = request.getChange();
    XinScreenHrReportEmployeeEntryExit updater = new XinScreenHrReportEmployeeEntryExit();
    if (change.getPositionIn() != null) {
      updater.setPosition(change.getPositionIn());
    }
    if (change.getProjectNameIn() != null) {
      updater.setProjectName(change.getProjectNameIn());
    }
    if (change.getProjectIdIn() != null) {
      updater.setProjectId(change.getProjectIdIn());
    }
    if (change.getProjectRegionIn() != null) {
      updater.setProjectRegion(change.getProjectRegionIn());
    }
    if (change.getRegionalCompanyIn() != null) {
      updater.setRegionalCompany(change.getRegionalCompanyIn());
    }
    if (change.getCityCompanyIn() != null) {
      updater.setCityCompany(change.getCityCompanyIn());
    }
    return hrReportEmployeeEntryExitMapper.update(updater, new LambdaQueryWrapper<XinScreenHrReportEmployeeEntryExit>()
        .eq(XinScreenHrReportEmployeeEntryExit::getName, change.getName())
        .eq(XinScreenHrReportEmployeeEntryExit::getProjectName, change.getProjectNameOut())
        .eq(XinScreenHrReportEmployeeEntryExit::getProjectRegion, change.getProjectRegionOut())
        .eq(XinScreenHrReportEmployeeEntryExit::getRegionalCompany, change.getRegionalCompanyOut())
        .eq(XinScreenHrReportEmployeeEntryExit::getCityCompany, change.getCityCompanyOut())
        .eq(XinScreenHrReportEmployeeEntryExit::getPosition, change.getPositionOut()));
  }
  
  private List<HrPersonChangeReportWeeklyResponse> computeCollection(List<HrPersonChangeReportWeeklyResponse> results) {
    List<HrPersonChangeReportWeeklyResponse> mergedList = new ArrayList<>();
    List<LevelConfig> levelConfigs = Arrays.asList(
        new LevelConfig("Level", new ArrayList<>(), null, 10000),
        new LevelConfig("ProjectName", new ArrayList<>(), null, 1000),
        new LevelConfig("ProjectRegion", new ArrayList<>(), null, 1),
        new LevelConfig("CityCompany", new ArrayList<>(), null, 10),
        new LevelConfig("RegionalCompany", new ArrayList<>(), null, 100),
        new LevelConfig("BeLong", new ArrayList<>(), null, 1)
    );
    for (HrPersonChangeReportWeeklyResponse row : results) {
      // 处理每个层级
      for (LevelConfig config : levelConfigs) {
        String currentValue = getLevelValue(row, config.levelName);
        log.info("当前执行: {}, 合计缓存: {}", currentValue, config.cachedValue);
        // 检测层级变化时生成合计
        if (!currentValue.equals(config.cachedValue) && !config.cachedList.isEmpty()) {
          
          log.info("本次合计层级: {}", config.levelName);
          HrPersonChangeReportWeeklyResponse sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
          log.info("本次合计样本: {}", sampleItem);
          HrPersonChangeReportWeeklyResponse hrPersonChangeReportWeeklyResponse = addLevelTotal(config.cachedList, sampleItem);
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
        HrPersonChangeReportWeeklyResponse sampleItem = buildSampleItem(config.levelName, config.cachedList.get(0));
        log.info("本次合计样本: {}", sampleItem);
        HrPersonChangeReportWeeklyResponse hrPersonChangeReportWeeklyResponse = addLevelTotal(config.cachedList, sampleItem);
        log.info("本次合计结果: {}", hrPersonChangeReportWeeklyResponse);
        mergedList.add(hrPersonChangeReportWeeklyResponse);
        config.cachedList.clear();
      }
    }
    
    return mergedList;
  }
  
  /**
   * 构建SQL语句
   */
  private String buildSql(XinScreenRemoteQuerySqlLr sqlConfig, HrPersonChangeReportWeeklyRequest request) {
    // 获取SQL配置
    
    String userName = UserContextUtils.getUserName();
//    List<XinScreenHrReportPermission> xinScreenHrReportPermissions = hrReportPermissionMapper.selectList(new LambdaQueryWrapper<XinScreenHrReportPermission>()
//        .eq(XinScreenHrReportPermission::getUserName, userName)
//        .in(request.getProjectNames() != null && !request.getProjectNames().isEmpty(), XinScreenHrReportPermission::getProjectName, request.getProjectNames()));
//    List<String> collect = xinScreenHrReportPermissions.stream()
//        .map(e -> "'" + e.getProjectName() + "'")
//        .distinct()
//        .collect(Collectors.toList());
    
    List<String> collect1 = request.getProjectNames().stream().map(e -> "'" + e + "'")
        .distinct()
        .collect(Collectors.toList());
    return sqlConfig.getSql()
        .replaceAll("\\$\\{start_date}", request.getStartDate())
        .replaceAll("\\$\\{end_date}", request.getEndDate())
        .replaceAll("\\$\\{project_names}", String.join(",", collect1))
        .replaceAll("\\$\\{fr_username}", userName);
  }
  
  /**
   * 处理查询结果
   */
  private List<HrPersonChangeReportWeeklyResponse> processResults(List<Map<String, Object>> maps) {
    List<HrPersonChangeReportWeeklyResponse> results = new ArrayList<>();
    
    for (Map<String, Object> map : maps) {
//      log.debug("处理原始数据: {}", map);
      HrPersonChangeReportWeeklyResponse row = new HrPersonChangeReportWeeklyResponse();
      
      // 映射基础字段
      mapBasicFields(map, row);
      
      // 映射数值字段
      NumericalData data = mapNumericalData(map);
      
      row.setStaffNumber(String.valueOf(data.staffNumber));
      row.setTransferInNumber(String.valueOf(data.transferInNumber));
      row.setTransferOutNumber(String.valueOf(data.transferOutNumber));
      row.setLeaversNumber(String.valueOf(data.leaversNumber));
      row.setNewHiresNumber(String.valueOf(data.newHiresNumber));
      row.setAvailableNumber(String.valueOf(data.nowNum));
      
      // 执行计算
      calculateMetrics(row, data);
      
      results.add(row);
    }
    
    return results;
  }
  
  /**
   * 映射基础字段
   */
  private void mapBasicFields(Map<String, Object> map, HrPersonChangeReportWeeklyResponse row) {
    row.setBelong(getString(map, "belong_"));
    row.setRegionalCompany(getString(map, "regional_company_"));
    row.setCityCompany(getString(map, "city_company_"));
    row.setProjectRegion(getString(map, "project_region_"));
    row.setProjectName(getString(map, "project_name_"));
    row.setLevel(getString(map, "level_"));
    row.setPost(getString(map, "level1"));
  }
  
  /**
   * 映射数值字段
   */
  private NumericalData mapNumericalData(Map<String, Object> map) {
    NumericalData data = new NumericalData();
    data.staffNumber = getInteger(map, "formation_num");
    data.transferOutNumber = getInteger(map, "now_out_num");
    data.transferInNumber = getInteger(map, "now_in_num");
    data.leaversNumber = getInteger(map, "now_term_num");
    data.newHiresNumber = getInteger(map, "now_hire_num");
    data.nowNum = getIntegerOrDefault(map, "now_num", data.staffNumber);
    return data;
  }
  
  /**
   * 执行指标计算
   */
  private void calculateMetrics(HrPersonChangeReportWeeklyResponse row, NumericalData data) {
    // 计算缺/超编人数
    row.setLackOfOverStaffing(String.valueOf(data.staffNumber - data.nowNum));
    
    // 计算考勤率
    row.setAttendanceRate(calculateRate(data.nowNum, data.staffNumber));
    
    // 计算新聘率（使用定编人数作为上周人数）
    row.setNewHiresRate(calculateRate(data.newHiresNumber, data.staffNumber + data.nowNum));
    
    // 计算离职率
    row.setLeaversRate(calculateRate(data.leaversNumber, data.staffNumber + data.nowNum));
    
    // 计算流失率
    row.setChurnRate(calculateRate(data.leaversNumber, data.leaversNumber + data.nowNum));
  }
  
  /**
   * 通用计算方法
   *
   * @param numerator   分子
   * @param denominator 分母
   * @return 格式化后的百分比字符串
   */
  private String calculateRate(int numerator, int denominator) {
    if (denominator == 0) {
      return "0.00";
    }
    
    try {
      return new BigDecimal(numerator)
          .divide(new BigDecimal(denominator), 4, RoundingMode.HALF_UP)
          .multiply(BigDecimal.valueOf(100))
          .setScale(2, RoundingMode.HALF_UP)
          .toString();
    } catch (Exception e) {
      log.error("比率计算异常: {}", e.getMessage());
      return "0.00";
    }
  }
  
  /**
   * 读取文件内容为字符串（Java 8兼容）
   *
   * @param filePath 文件路径
   * @return 文件内容字符串
   * @throws IOException 文件读取异常
   */
  public String readFileToString(String filePath) throws IOException {
    // 使用Java 8兼容方式读取文件
    Path path = Paths.get(filePath);
    
    // 确保文件存在且可读
    if (!Files.exists(path)) {
      throw new FileNotFoundException("文件不存在: " + filePath);
    }
    if (!Files.isReadable(path)) {
      throw new IOException("没有读取权限: " + filePath);
    }
    
    // Java 8兼容的文件读取方式
    byte[] fileBytes = Files.readAllBytes(path);
    return new String(fileBytes, StandardCharsets.UTF_8);
  }
  
  /**
   * 辅助类：存储数值数据
   */
  private static class NumericalData {
    int staffNumber;    // 定编人数
    int transferOutNumber; // 调出人数
    int transferInNumber; // 调入人数
    int leaversNumber;   // 离职人数
    int newHiresNumber; // 新聘人数
    int nowNum;         // 现有人数
  }
  
  /**
   * 辅助方法：获取字符串值
   *
   * @param map
   * @param key
   * @return
   */
  private String getString(Map<String, Object> map, String key) {
    Object value = map.get(key);
    return value != null ? value.toString() : "";
  }
  
  /**
   * 辅助方法：获取整数值（null转0）
   *
   * @param map
   * @param key
   * @return
   */
  private Integer getInteger(Map<String, Object> map, String key) {
    Object value = map.get(key);
    if (value instanceof BigDecimal) {
      BigDecimal bigDecimalValue = (BigDecimal) value;
      return bigDecimalValue.intValue();
    }
    return value != null ? NumberUtil.parseInt(String.valueOf(value)) : 0;
  }
  
  /**
   * 辅助方法：获取指定默认值的整数值
   *
   * @param map
   * @param key
   * @param defaultValue
   * @return
   */
  private Integer getIntegerOrDefault(Map<String, Object> map, String key, Integer defaultValue) {
    Integer value = getInteger(map, key);
    return value == 0 ? defaultValue : value;
  }
  
  private String getLevelValue(HrPersonChangeReportWeeklyResponse item, String levelName) {
    switch (levelName) {
      case "BeLong":
        return item.getBelong();
      case "RegionalCompany":
        return item.getBelong() + "-" + item.getRegionalCompany();
      case "CityCompany":
        return item.getBelong() + "-" + item.getRegionalCompany() + "-" + item.getCityCompany();
      case "ProjectRegion":
        return item.getBelong() + "-" + item.getRegionalCompany() + "-" + item.getCityCompany() + "-" + item.getProjectRegion();
      case "ProjectName":
        return item.getBelong() + "-" + item.getRegionalCompany() + "-" + item.getCityCompany() + "-" + item.getProjectRegion() + "-" + item.getProjectName();
      case "Level":
        return item.getBelong() + "-" + item.getRegionalCompany() + "-" + item.getCityCompany() + "-" + item.getProjectRegion() + "-" + item.getProjectName() + "-" + item.getLevel();
      default:
        throw new IllegalArgumentException("未知层级类型");
    }
  }
  
  private HrPersonChangeReportWeeklyResponse buildSampleItem(String levelName, HrPersonChangeReportWeeklyResponse item) {
    HrPersonChangeReportWeeklyResponse sampleItem = new HrPersonChangeReportWeeklyResponse();
    switch (levelName) {
      case "BeLong":
        sampleItem.setBelong(item.getBelong());
        sampleItem.setRegionalCompany(item.getBelong());
        sampleItem.setCityCompany(item.getBelong());
        sampleItem.setProjectRegion(item.getBelong());
        sampleItem.setProjectName(item.getBelong());
        sampleItem.setLevel(item.getBelong());
        break;
      case "RegionalCompany":
        sampleItem.setBelong(item.getBelong());
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getRegionalCompany());
        sampleItem.setProjectRegion(item.getRegionalCompany());
        sampleItem.setProjectName(item.getRegionalCompany());
        sampleItem.setLevel(item.getRegionalCompany());
        break;
      case "CityCompany":
        sampleItem.setBelong(item.getBelong());
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getCityCompany());
        sampleItem.setProjectRegion(item.getCityCompany());
        sampleItem.setProjectName(item.getCityCompany());
        sampleItem.setLevel(item.getCityCompany());
        break;
      case "ProjectRegion":
        sampleItem.setBelong(item.getBelong());
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getCityCompany());
        sampleItem.setProjectRegion(item.getProjectRegion());
        sampleItem.setProjectName(item.getProjectRegion());
        sampleItem.setLevel(item.getProjectRegion());
        break;
      case "ProjectName":
        sampleItem.setBelong(item.getBelong());
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getCityCompany());
        sampleItem.setProjectRegion(item.getProjectRegion());
        sampleItem.setProjectName(item.getProjectName());
        sampleItem.setLevel(item.getProjectName());
        break;
      case "Level":
        sampleItem.setBelong(item.getBelong());
        sampleItem.setRegionalCompany(item.getRegionalCompany());
        sampleItem.setCityCompany(item.getCityCompany());
        sampleItem.setProjectRegion(item.getProjectRegion());
        sampleItem.setProjectName(item.getProjectName());
        sampleItem.setLevel(item.getLevel());
        break;
      default:
        break;
    }
    return sampleItem;
  }
  
  private HrPersonChangeReportWeeklyResponse addLevelTotal(List<HrPersonChangeReportWeeklyResponse> group,
                                                           HrPersonChangeReportWeeklyResponse sampleItem) {
//    List<HrPersonChangeReportWeeklyResponse> filterBySamp = group.stream()
//        .filter(e -> e.getLevel().equals(sampleItem.getLevel()) &&
//            e.getProjectName().equals(sampleItem.getProjectName()) &&
//            e.getProjectRegion().equals(sampleItem.getProjectRegion()) &&
//            e.getRegionalCompany().equals(sampleItem.getRegionalCompany()) &&
//            e.getCityCompany().equals(sampleItem.getCityCompany()) &&
//            e.getBelong().equals(sampleItem.getBelong()))
//        .collect(Collectors.toList());
    List<HrPersonChangeReportWeeklyResponse> filterBySamp = group;
    // 生成层级合计
    String empty = "-";
    HrPersonChangeReportWeeklyResponse levelTotal = new HrPersonChangeReportWeeklyResponse();
    levelTotal.setBelong(sampleItem.getBelong());
    levelTotal.setProjectName(sampleItem.getProjectName());
    levelTotal.setRegionalCompany(sampleItem.getRegionalCompany());
    levelTotal.setCityCompany(sampleItem.getCityCompany());
    levelTotal.setProjectRegion(sampleItem.getProjectRegion());
    levelTotal.setLevel(sampleItem.getLevel());
    levelTotal.setPost(sampleItem.getPost());
    for (HrPersonChangeReportWeeklyResponse row : filterBySamp) {
      if (!empty.equals(row.getStaffNumber())) {
        levelTotal.setStaffNumber(NumberUtil.add(levelTotal.getStaffNumber(), row.getStaffNumber()).toString());
      }
      if (!empty.equals(row.getLastWeekNumber())) {
        levelTotal.setLastWeekNumber(NumberUtil.add(levelTotal.getLastWeekNumber(), row.getLastWeekNumber()).toString());
      }
      if (!empty.equals(row.getNewHiresNumber())) {
        levelTotal.setNewHiresNumber(NumberUtil.add(levelTotal.getNewHiresNumber(), row.getNewHiresNumber()).toString());
      }
      if (!empty.equals(row.getLeaversNumber())) {
        levelTotal.setLeaversNumber(NumberUtil.add(levelTotal.getLeaversNumber(), row.getLeaversNumber()).toString());
      }
      if (!empty.equals(row.getTransferInNumber())) {
        levelTotal.setTransferInNumber(NumberUtil.add(levelTotal.getTransferInNumber(), row.getTransferInNumber()).toString());
      }
      if (!empty.equals(row.getTransferOutNumber())) {
        levelTotal.setTransferOutNumber(NumberUtil.add(levelTotal.getTransferOutNumber(), row.getTransferOutNumber()).toString());
      }
      if (!empty.equals(row.getAvailableNumber())) {
        levelTotal.setAvailableNumber(NumberUtil.add(levelTotal.getAvailableNumber(), row.getAvailableNumber()).toString());
      }
      NumericalData data = new NumericalData();
      data.staffNumber = Integer.parseInt(levelTotal.getStaffNumber());
      data.transferOutNumber = Integer.parseInt(levelTotal.getTransferOutNumber());
      data.transferInNumber = Integer.parseInt(levelTotal.getTransferInNumber());
      data.leaversNumber = Integer.parseInt(levelTotal.getLeaversNumber());
      data.newHiresNumber = Integer.parseInt(levelTotal.getNewHiresNumber());
      data.nowNum = Integer.parseInt(levelTotal.getAvailableNumber());
      calculateMetrics(levelTotal, data);
//      if (!empty.equals(row.getLackOfOverStaffing())) {
//        levelTotal.setLackOfOverStaffing(NumberUtil.add(levelTotal.getLackOfOverStaffing(), row.getLackOfOverStaffing()).toString());
//      }
    }
//    group.add(levelTotal);
    return levelTotal;
    
  }
  
  @Data
  private static class LevelConfig {
    String levelName;
    List<HrPersonChangeReportWeeklyResponse> cachedList;
    String cachedValue;
    
    double factor;
    
    LevelConfig(String levelName, List<HrPersonChangeReportWeeklyResponse> cachedList, String cachedValue, double factor) {
      this.levelName = levelName;
      this.cachedList = cachedList;
      this.cachedValue = cachedValue;
      this.factor = factor;
    }
  }
}
