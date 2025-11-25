package com.dstz.bi.response;

import lombok.Data;

import java.util.List;

/**
 * HR权限树响应类
 * 层级结构：物业公司 -> 区域公司 -> 城市公司 -> 所属大区 -> 项目名称
 *
 * @author rorschachy
 * @version 1.0
 * @date 2025/8/19 15:30
 */
@Data
public class HrPermissionTreeResponse {

    /**
     * 节点名称（根据层级不同，可能是物业公司、区域公司、城市公司、所属大区或项目名称）
     */
    private String name;

    /**
     * 节点类型（BELONG, REGIONAL_COMPANY, CITY_COMPANY, PROJECT_REGION, PROJECT_NAME）
     */
    private String type;

    /**
     * 物业公司名称
     */
    private String belong;

    /**
     * 区域公司名称
     */
    private String regionalCompany;

    /**
     * 城市公司名称
     */
    private String cityCompany;

    /**
     * 所属大区名称
     */
    private String projectRegion;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目ID
     */
    private String projectId;

    /**
     * 子节点
     */
    private List<HrPermissionTreeResponse> children;
}