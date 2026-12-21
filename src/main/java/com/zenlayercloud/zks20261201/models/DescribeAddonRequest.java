package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeAddonRequest extends TeaModel {


    /**
     * 组件名称。
     * 可通过调用 **DescribeAddons** 获取。
     */
    public String addonName;

    /**
     * 组件版本，取值同 **DescribeAddons** 返回的version。
     * 不传时查询可用的最新版本。
     * 查询已安装组件可升级到的版本时，传入已安装的版本。
     */
    public String version;

    /**
     * 节点ID。
     * 可通过调用 **DescribeClusterRegions** 获取。
     * 未传clusterId时必填，须与kubernetesVersion同时传入；传入clusterId时忽略。
     */
    public String regionId;

    /**
     * Kubernetes版本。
     * 可通过调用 **DescribeKubernetesVersions** 获取。
     * 未传clusterId时必填，须与regionId同时传入；传入clusterId时忽略。
     */
    public String kubernetesVersion;

    /**
     * 集群ID。
     * 传入时按该集群查询，regionId与kubernetesVersion被忽略。
     */
    public String clusterId;

    public String getAddonName() {
        return this.addonName;
    }

    public void setAddonName(String addonName) {
        this.addonName = addonName;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getKubernetesVersion() {
        return this.kubernetesVersion;
    }

    public void setKubernetesVersion(String kubernetesVersion) {
        this.kubernetesVersion = kubernetesVersion;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

}