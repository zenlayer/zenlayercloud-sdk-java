package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * Kubernetes 版本支持的容器运行时。
 */
public class KubernetesVersionRuntime extends TeaModel {


    /**
     * 运行时名称。
     * 目前只有containerd。
     */
    public String name;

    /**
     * 运行时版本。
     */
    public String version;

    /**
     * 是否为新建节点时使用的默认版本；节点池创建时不指定版本就用它。
     */
    public Boolean defaultVersion;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Boolean getDefaultVersion() {
        return this.defaultVersion;
    }

    public void setDefaultVersion(Boolean defaultVersion) {
        this.defaultVersion = defaultVersion;
    }

}