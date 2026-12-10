package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群中已安装的组件。
 */
public class ClusterAddonInfo extends TeaModel {


    /**
     * 组件名称。
     */
    public String addonName;

    /**
     * 组件展示名。
     * 暂时无法获取时为null。
     */
    public String displayName;

    /**
     * 组件类别。
     * 暂时无法获取时为null。
     */
    public String category;

    /**
     * 组件类型。
     * 控制面组件（kube-apiserver、kube-controller-manager、kube-scheduler）随集群创建，只能查看，不能安装、修改配置、卸载或升级。
     */
    public String componentType;

    /**
     * 组件版本。
     */
    public String version;

    /**
     * 是否托管组件。
     * 托管组件运行在平台托管的控制面上，集群中看不到它的Pod。
     */
    public Boolean managed;

    /**
     * 操作状态，表示平台正在对组件做什么。
     */
    public String operationState;

    /**
     * 健康状态。
     * operationState为ACTIVE时返回，其他状态下为null；暂时无法获取时为UNKNOWN。
     */
    public String healthPhase;

    /**
     * 最近一次安装时指定的组件配置，JSON字符串。
     * 未指定时为null，表示全部使用默认值；最近一次安装失败时，可能与集群中实际生效的配置不同。
     */
    public String config;

    public String getAddonName() {
        return this.addonName;
    }

    public void setAddonName(String addonName) {
        this.addonName = addonName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getComponentType() {
        return this.componentType;
    }

    public void setComponentType(String componentType) {
        this.componentType = componentType;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Boolean getManaged() {
        return this.managed;
    }

    public void setManaged(Boolean managed) {
        this.managed = managed;
    }

    public String getOperationState() {
        return this.operationState;
    }

    public void setOperationState(String operationState) {
        this.operationState = operationState;
    }

    public String getHealthPhase() {
        return this.healthPhase;
    }

    public void setHealthPhase(String healthPhase) {
        this.healthPhase = healthPhase;
    }

    public String getConfig() {
        return this.config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

}