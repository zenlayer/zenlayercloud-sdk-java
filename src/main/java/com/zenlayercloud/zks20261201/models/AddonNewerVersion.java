package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 组件可升级到的更新版本。
 */
public class AddonNewerVersion extends TeaModel {


    /**
     * 组件版本。
     * 只列出高于查询版本的组件版本。
     */
    public String version;

    /**
     * 是否可以从查询的版本升级到该版本。
     */
    public Boolean upgradable;

    /**
     * 该版本支持的最低Kubernetes版本。
     */
    public String minimumClusterVersion;

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Boolean getUpgradable() {
        return this.upgradable;
    }

    public void setUpgradable(Boolean upgradable) {
        this.upgradable = upgradable;
    }

    public String getMinimumClusterVersion() {
        return this.minimumClusterVersion;
    }

    public void setMinimumClusterVersion(String minimumClusterVersion) {
        this.minimumClusterVersion = minimumClusterVersion;
    }

}