package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeKubernetesVersionsRequest extends TeaModel {


    /**
     * 节点ID。
     * 可通过调用 **DescribeClusterRegions** 获取。
     */
    public String regionId;

    /**
     * 查询范围。
     */
    public String queryMode;

    /**
     * 只查询该版本。
     */
    public String kubernetesVersion;

    /**
     * 是否返回可升级到的版本。
     * 与kubernetesVersion同时传入时，返回该版本可升级到的版本。
     */
    public Boolean queryUpgradableVersion;

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getQueryMode() {
        return this.queryMode;
    }

    public void setQueryMode(String queryMode) {
        this.queryMode = queryMode;
    }

    public String getKubernetesVersion() {
        return this.kubernetesVersion;
    }

    public void setKubernetesVersion(String kubernetesVersion) {
        this.kubernetesVersion = kubernetesVersion;
    }

    public Boolean getQueryUpgradableVersion() {
        return this.queryUpgradableVersion;
    }

    public void setQueryUpgradableVersion(Boolean queryUpgradableVersion) {
        this.queryUpgradableVersion = queryUpgradableVersion;
    }

}