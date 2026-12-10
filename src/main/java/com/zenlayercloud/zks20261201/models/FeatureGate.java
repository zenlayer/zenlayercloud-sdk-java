package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * kubelet 特性门控。
 */
public class FeatureGate extends TeaModel {


    /**
     * 特性名，只允许字母和数字，不能重复。
     */
    public String name;

    /**
     * 是否开启。
     */
    public Boolean enabled;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

}