package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 组件配置。
 */
public class AddonConfig extends TeaModel {


    /**
     * 组件名称。
     */
    public String addonName;

    /**
     * 组件版本，取值同 **DescribeAddon** 返回的version。
     * 不传时使用该节点的推荐版本。
     */
    public String version;

    /**
     * 组件配置，JSON字符串。
     * 取值由组件定义，平台不做解析。
     */
    public String config;

    /**
     * 是否禁用默认安装的组件。
     * 为true时不安装该组件；集群必装组件（如coredns、metrics-server）不能禁用。
     */
    public Boolean disabled;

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

    public String getConfig() {
        return this.config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

    public Boolean getDisabled() {
        return this.disabled;
    }

    public void setDisabled(Boolean disabled) {
        this.disabled = disabled;
    }

}