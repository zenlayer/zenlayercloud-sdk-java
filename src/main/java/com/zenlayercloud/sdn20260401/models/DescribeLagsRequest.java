package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeLagsRequest extends TeaModel {


    /**
     * 每页数量。
     */
    public Integer pageSize;

    /**
     * 页码。
     */
    public Integer pageNum;

    /**
     * LAG ID 列表。
     */
    public List<String> lagIds;

    /**
     * LAG 名称。
     * 支持模糊匹配、忽略大小写。
     */
    public String lagName;

    /**
     * 数据中心 ID。
     * 可通过 **DescribeDataCenters** 接口获取。
     */
    public String dcId;

    /**
     * 资源组 ID。
     * 不传则返回该用户可见的所有资源组内的 LAG。
     */
    public String resourceGroupId;

    public Integer getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNum() {
        return this.pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public List<String> getLagIds() {
        return this.lagIds;
    }

    public void setLagIds(List<String> lagIds) {
        this.lagIds = lagIds;
    }

    public String getLagName() {
        return this.lagName;
    }

    public void setLagName(String lagName) {
        this.lagName = lagName;
    }

    public String getDcId() {
        return this.dcId;
    }

    public void setDcId(String dcId) {
        this.dcId = dcId;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
    }

}