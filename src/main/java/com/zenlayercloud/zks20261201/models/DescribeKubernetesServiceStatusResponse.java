package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class DescribeKubernetesServiceStatusResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 当前团队是否已授权Kubernetes服务；未授权返回false，查询失败返回错误。
     */
    public Boolean enabled;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

}