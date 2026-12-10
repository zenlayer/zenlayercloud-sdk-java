package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeKubernetesVersionsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 符合条件的Kubernetes版本。
     */
    public List<KubernetesVersion> versions;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<KubernetesVersion> getVersions() {
        return this.versions;
    }

    public void setVersions(List<KubernetesVersion> versions) {
        this.versions = versions;
    }

}