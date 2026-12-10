package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeAddonsRequest extends TeaModel {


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
     * 传入时查询该集群可用的组件，regionId与kubernetesVersion被忽略。
     */
    public String clusterId;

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