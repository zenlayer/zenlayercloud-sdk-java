package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterAddonsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 集群中已安装的组件，按组件名称排序。
     */
    public List<ClusterAddonInfo> addons;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<ClusterAddonInfo> getAddons() {
        return this.addons;
    }

    public void setAddons(List<ClusterAddonInfo> addons) {
        this.addons = addons;
    }

}