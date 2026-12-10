package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 集群关联的资源。
 */
public class ClusterResource extends TeaModel {


    /**
     * 资源类型。
     */
    public String resourceType;

    /**
     * 同类资源的用途；无需区分时为null。
     */
    public String resourceRole;

    /**
     * 资源ID。
     * 资源还在创建中、尚未获取到ID时为null。
     */
    public String instanceId;

    /**
     * 资源的创建者。
     */
    public String creatorType;

    /**
     * 资源状态。
     */
    public String resourceStatus;

    /**
     * 删除集群时是否默认释放该资源。
     * 系统创建的资源为true，用户已有的资源为false（开启公网访问时选择的已有公网IP只解绑、不释放；复用的已有NAT网关只撤销为本集群配置的SNAT规则与子网关联）；正在被其他集群使用的资源（见sharedClusters）为false。
     */
    public Boolean deleteByDefault;

    /**
     * 删除集群时能否选择保留该资源（**DeleteCluster** 的retainResources）。
     * 系统创建的资源为true，用户已有的资源为false。
     */
    public Boolean changeable;

    /**
     * 同时在使用该资源的其他集群。
     * 同一VPC中后创建的集群使用了本集群新建的NAT网关时，该NAT网关、其出口公网IP及其所在的集群安全组在此列出这些集群；不为空时删除本集群不会释放该资源，资源保留在您的账号下并继续计费。
     * 其他资源为空列表。
     */
    public List<SharedCluster> sharedClusters;

    /**
     * 资源登记时间。
     */
    public String createTime;

    public String getResourceType() {
        return this.resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getResourceRole() {
        return this.resourceRole;
    }

    public void setResourceRole(String resourceRole) {
        this.resourceRole = resourceRole;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public String getCreatorType() {
        return this.creatorType;
    }

    public void setCreatorType(String creatorType) {
        this.creatorType = creatorType;
    }

    public String getResourceStatus() {
        return this.resourceStatus;
    }

    public void setResourceStatus(String resourceStatus) {
        this.resourceStatus = resourceStatus;
    }

    public Boolean getDeleteByDefault() {
        return this.deleteByDefault;
    }

    public void setDeleteByDefault(Boolean deleteByDefault) {
        this.deleteByDefault = deleteByDefault;
    }

    public Boolean getChangeable() {
        return this.changeable;
    }

    public void setChangeable(Boolean changeable) {
        this.changeable = changeable;
    }

    public List<SharedCluster> getSharedClusters() {
        return this.sharedClusters;
    }

    public void setSharedClusters(List<SharedCluster> sharedClusters) {
        this.sharedClusters = sharedClusters;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

}