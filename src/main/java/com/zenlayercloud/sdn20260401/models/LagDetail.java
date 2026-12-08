package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 描述 LAG 的详细信息。
 */
public class LagDetail extends TeaModel {


    /**
     * LAG ID。
     */
    public String lagId;

    /**
     * LAG 名称。
     */
    public String lagName;

    /**
     * 数据中心 ID。
     */
    public String dcId;

    /**
     * 数据中心名称。
     */
    public String dcName;

    /**
     * 城市名称。
     */
    public String cityName;

    /**
     * 所在大区名称。
     */
    public String areaName;

    /**
     * 成员端口规格。
     * LAG 内所有成员端口规格一致。
     */
    public String portType;

    /**
     * 数据中心端口类别。
     * LAG 内所有成员端口类别一致。
     */
    public String portCategory;

    /**
     * LAG 总带宽。
     * 单位 Mbps。
     * 带宽数据尚未同步时为空。
     */
    public Integer totalBandwidth;

    /**
     * LAG 上业务已分配的带宽。
     * 单位 Mbps。
     * 带宽数据尚未同步时为空。
     */
    public Integer usedBandwidth;

    /**
     * LAG 业务状态。
     */
    public String lagStatus;

    /**
     * LAG 连接状态。
     */
    public String connectionStatus;

    /**
     * 成员端口数量。
     */
    public Integer memberCount;

    /**
     * 物理状态为 Up 的成员端口数量。
     */
    public Integer memberUpCount;

    /**
     * LAG 上的业务数量。
     * 包括二层网络专线和三层网络。
     */
    public Integer businessCount;

    /**
     * 是否允许删除 LAG。
     * 仅当 LAG 不是共享的、其上没有业务且只有 1 个成员端口时为 true。
     */
    public Boolean isDeletable;

    /**
     * 是否为其他账号共享的 LAG。
     * 共享的 LAG 不能管理成员端口，也不能删除。
     */
    public Boolean isShared;

    /**
     * 成员端口列表。
     * 共享的 LAG 返回空列表。
     */
    public List<LagMember> members;

    /**
     * 创建时间。
     */
    public String createdTime;

    public String getLagId() {
        return this.lagId;
    }

    public void setLagId(String lagId) {
        this.lagId = lagId;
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

    public String getDcName() {
        return this.dcName;
    }

    public void setDcName(String dcName) {
        this.dcName = dcName;
    }

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getAreaName() {
        return this.areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getPortType() {
        return this.portType;
    }

    public void setPortType(String portType) {
        this.portType = portType;
    }

    public String getPortCategory() {
        return this.portCategory;
    }

    public void setPortCategory(String portCategory) {
        this.portCategory = portCategory;
    }

    public Integer getTotalBandwidth() {
        return this.totalBandwidth;
    }

    public void setTotalBandwidth(Integer totalBandwidth) {
        this.totalBandwidth = totalBandwidth;
    }

    public Integer getUsedBandwidth() {
        return this.usedBandwidth;
    }

    public void setUsedBandwidth(Integer usedBandwidth) {
        this.usedBandwidth = usedBandwidth;
    }

    public String getLagStatus() {
        return this.lagStatus;
    }

    public void setLagStatus(String lagStatus) {
        this.lagStatus = lagStatus;
    }

    public String getConnectionStatus() {
        return this.connectionStatus;
    }

    public void setConnectionStatus(String connectionStatus) {
        this.connectionStatus = connectionStatus;
    }

    public Integer getMemberCount() {
        return this.memberCount;
    }

    public void setMemberCount(Integer memberCount) {
        this.memberCount = memberCount;
    }

    public Integer getMemberUpCount() {
        return this.memberUpCount;
    }

    public void setMemberUpCount(Integer memberUpCount) {
        this.memberUpCount = memberUpCount;
    }

    public Integer getBusinessCount() {
        return this.businessCount;
    }

    public void setBusinessCount(Integer businessCount) {
        this.businessCount = businessCount;
    }

    public Boolean getIsDeletable() {
        return this.isDeletable;
    }

    public void setIsDeletable(Boolean isDeletable) {
        this.isDeletable = isDeletable;
    }

    public Boolean getIsShared() {
        return this.isShared;
    }

    public void setIsShared(Boolean isShared) {
        this.isShared = isShared;
    }

    public List<LagMember> getMembers() {
        return this.members;
    }

    public void setMembers(List<LagMember> members) {
        this.members = members;
    }

    public String getCreatedTime() {
        return this.createdTime;
    }

    public void setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
    }

}