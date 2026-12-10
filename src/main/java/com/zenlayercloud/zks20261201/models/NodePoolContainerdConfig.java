package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 节点池 containerd 配置，只对之后新建的节点生效。
 */
public class NodePoolContainerdConfig extends TeaModel {


    /**
     * 镜像加速：按镜像仓库配置一个或多个 mirror，按顺序尝试，最后回落到仓库本身。
     */
    public List<RegistryMirror> registryMirrors;

    /**
     * 跳过 TLS 证书校验的镜像仓库，格式为 host 或 host:port。
     * 有安全风险，只建议用于自签名证书的测试仓库。
     */
    public List<String> insecureRegistries;

    /**
     * 镜像并发下载数，1-20。
     * 不传时使用 containerd 的默认值 3。
     */
    public Integer maxConcurrentDownloads;

    public List<RegistryMirror> getRegistryMirrors() {
        return this.registryMirrors;
    }

    public void setRegistryMirrors(List<RegistryMirror> registryMirrors) {
        this.registryMirrors = registryMirrors;
    }

    public List<String> getInsecureRegistries() {
        return this.insecureRegistries;
    }

    public void setInsecureRegistries(List<String> insecureRegistries) {
        this.insecureRegistries = insecureRegistries;
    }

    public Integer getMaxConcurrentDownloads() {
        return this.maxConcurrentDownloads;
    }

    public void setMaxConcurrentDownloads(Integer maxConcurrentDownloads) {
        this.maxConcurrentDownloads = maxConcurrentDownloads;
    }

}