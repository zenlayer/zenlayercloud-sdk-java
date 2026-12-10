package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class ModifyClusterAddonRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 组件名称。
     * 可通过调用 **DescribeClusterAddons** 获取。
     */
    public String addonName;

    /**
     * 修改后的完整组件配置，JSON字符串，须符合该版本的configSchema。
     * 未出现的字段按默认值处理，不保留原值；传{}表示全部使用默认值。
     * configSchema中的必填字段（如网络插件的Pod子网与安全组）必须传入，可从 **DescribeClusterAddons** 返回的config中取当前值。
     */
    public String config;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getAddonName() {
        return this.addonName;
    }

    public void setAddonName(String addonName) {
        this.addonName = addonName;
    }

    public String getConfig() {
        return this.config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

}