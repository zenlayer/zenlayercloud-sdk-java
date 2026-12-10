package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterNamespacesResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 集群里的命名空间，按名称排序。
     */
    public List<ClusterNamespaceInfo> namespaces;

    /**
     * 命名空间过多时只返回了前面一部分。
     */
    public Boolean truncated;

    /**
     * 当前用户是否有权限读取该集群的命名空间。
     * false 时 namespaces 为空。
     */
    public Boolean namespacesAvailable;

    /**
     * 当前用户能否对该集群做集群级授权（即授权给“所有命名空间”）。
     * false 时不应提供“所有命名空间”选项。
     */
    public Boolean allNamespacesGrantable;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<ClusterNamespaceInfo> getNamespaces() {
        return this.namespaces;
    }

    public void setNamespaces(List<ClusterNamespaceInfo> namespaces) {
        this.namespaces = namespaces;
    }

    public Boolean getTruncated() {
        return this.truncated;
    }

    public void setTruncated(Boolean truncated) {
        this.truncated = truncated;
    }

    public Boolean getNamespacesAvailable() {
        return this.namespacesAvailable;
    }

    public void setNamespacesAvailable(Boolean namespacesAvailable) {
        this.namespacesAvailable = namespacesAvailable;
    }

    public Boolean getAllNamespacesGrantable() {
        return this.allNamespacesGrantable;
    }

    public void setAllNamespacesGrantable(Boolean allNamespacesGrantable) {
        this.allNamespacesGrantable = allNamespacesGrantable;
    }

}