package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeAddonsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 可用的组件，每个组件为与Kubernetes版本兼容的最新版本。
     */
    public List<AddonInfo> addons;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<AddonInfo> getAddons() {
        return this.addons;
    }

    public void setAddons(List<AddonInfo> addons) {
        this.addons = addons;
    }

}