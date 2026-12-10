package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 命名空间。
 */
public class ClusterNamespaceInfo extends TeaModel {


    /**
     * 命名空间名称。
     */
    public String name;

    /**
     * 命名空间状态。
     * 正在删除（Terminating）的命名空间不返回，所以目前恒为 Active。
     */
    public String phase;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhase() {
        return this.phase;
    }

    public void setPhase(String phase) {
        this.phase = phase;
    }

}