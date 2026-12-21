package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 要安装的组件。
 */
public class InstallAddonConfig extends TeaModel {


    /**
     * 组件名称。
     * 可通过调用 **DescribeAddons** 获取。
     */
    public String addonName;

    /**
     * 组件版本，取值同 **DescribeAddon** 返回的version。
     * 不传时使用 **DescribeAddons** 返回的版本（与集群Kubernetes版本兼容的最新版本）。
     */
    public String version;

    /**
     * 组件配置，JSON字符串。
     * 须符合该版本的configSchema。
     * 不传时全部使用默认值。
     */
    public String config;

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

}