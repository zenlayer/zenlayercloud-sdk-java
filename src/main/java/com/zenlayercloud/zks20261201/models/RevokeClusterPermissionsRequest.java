package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class RevokeClusterPermissionsRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 要撤销的授权ID，可通过调用 **DescribeClusterUserPermissions** 获取。
     * 授权必须属于该集群。
     */
    public List<String> bindingIds;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public List<String> getBindingIds() {
        return this.bindingIds;
    }

    public void setBindingIds(List<String> bindingIds) {
        this.bindingIds = bindingIds;
    }

}