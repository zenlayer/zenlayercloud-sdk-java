package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 要升级的组件。
 */
public class UpgradeAddonConfig extends TeaModel {


    /**
     * 组件名称。
     * 可通过调用 **DescribeClusterAddons** 获取。
     */
    public String addonName;

    /**
     * 目标组件版本。
     * 可通过调用 **DescribeAddon** 获取可升级到的版本；也可以指定比当前版本旧的版本，不能与当前版本相同。
     */
    public String nextVersion;

    /**
     * 组件配置，JSON字符串，须符合目标版本的configSchema。
     * 不传时沿用当前配置。
     */
    public String config;

    public String getAddonName() {
        return this.addonName;
    }

    public void setAddonName(String addonName) {
        this.addonName = addonName;
    }

    public String getNextVersion() {
        return this.nextVersion;
    }

    public void setNextVersion(String nextVersion) {
        this.nextVersion = nextVersion;
    }

    public String getConfig() {
        return this.config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

}