package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * Kubernetes 版本信息。
 */
public class KubernetesVersion extends TeaModel {


    /**
     * 平台版本，如1.36.4-zenlayer.1。
     */
    public String version;

    /**
     * 是否可新建集群。
     */
    public Boolean creatable;

    /**
     * 发布时间。
     */
    public String releaseTime;

    /**
     * 停止维护时间。
     * 未公布时为null。
     */
    public String expirationTime;

    /**
     * 可升级到的版本。
     * 仅queryUpgradableVersion为true时返回。
     */
    public List<String> upgradableVersions;

    /**
     * 该版本的Worker节点支持的容器运行时。
     * 未登记时为空数组。
     */
    public List<KubernetesVersionRuntime> runtimes;

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Boolean getCreatable() {
        return this.creatable;
    }

    public void setCreatable(Boolean creatable) {
        this.creatable = creatable;
    }

    public String getReleaseTime() {
        return this.releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }

    public String getExpirationTime() {
        return this.expirationTime;
    }

    public void setExpirationTime(String expirationTime) {
        this.expirationTime = expirationTime;
    }

    public List<String> getUpgradableVersions() {
        return this.upgradableVersions;
    }

    public void setUpgradableVersions(List<String> upgradableVersions) {
        this.upgradableVersions = upgradableVersions;
    }

    public List<KubernetesVersionRuntime> getRuntimes() {
        return this.runtimes;
    }

    public void setRuntimes(List<KubernetesVersionRuntime> runtimes) {
        this.runtimes = runtimes;
    }

}