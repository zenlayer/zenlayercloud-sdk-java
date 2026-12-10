package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 某个镜像仓库的镜像加速配置。
 */
public class RegistryMirror extends TeaModel {


    /**
     * 镜像仓库，格式为 host 或 host:port。
     */
    public String host;

    /**
     * 镜像加速地址列表。
     */
    public List<Mirror> mirrors;

    public String getHost() {
        return this.host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public List<Mirror> getMirrors() {
        return this.mirrors;
    }

    public void setMirrors(List<Mirror> mirrors) {
        this.mirrors = mirrors;
    }

}