package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 节点池 kubelet 自定义参数，只对之后新建的节点生效。
 */
public class NodePoolKubeletConfig extends TeaModel {


    /**
     * CPU 管理策略：none、static。
     */
    public String cpuManagerPolicy;

    /**
     * 拓扑管理策略：none、restricted、best-effort、single-numa-node。
     */
    public String topologyManagerPolicy;

    /**
     * 单节点最大 Pod 数。
     * 不填时按节点规格取上限：该规格单节点可分配的 Pod 地址数，加上每个节点都有、使用节点网络的系统 Pod 数；填写时不能超过该上限，修改只对之后新建的节点生效。
     */
    public Integer maxPods;

    /**
     * 对设置了 CPU limits 的容器是否强制 CPU CFS 配额。
     */
    public Boolean cpuCFSQuota;

    /**
     * 单 Pod 最大 PID 数，正整数，-1 表示不限制。
     */
    public Integer podPidsLimit;

    /**
     * 访问 API Server 的每秒查询数，1-50。
     */
    public Integer kubeAPIQPS;

    /**
     * 访问 API Server 的突发上限，1-100，不得小于 kubeAPIQPS。
     */
    public Integer kubeAPIBurst;

    /**
     * 每秒产生的事件数，1-50。
     */
    public Integer eventRecordQPS;

    /**
     * 事件突发上限，1-100，不得小于 eventRecordQPS。
     */
    public Integer eventBurst;

    /**
     * 镜像仓库每秒拉取数，1-50。
     */
    public Integer registryPullQPS;

    /**
     * 镜像拉取突发上限，1-100，不得小于 registryPullQPS。
     */
    public Integer registryBurst;

    /**
     * 是否串行拉取镜像。
     */
    public Boolean serializeImagePulls;

    /**
     * 容器日志轮转的大小阈值，如 10Mi、100Mi。
     */
    public String containerLogMaxSize;

    /**
     * 容器日志文件最大个数，2-10。
     */
    public Integer containerLogMaxFiles;

    /**
     * 并发的容器日志轮转 worker 数，1-20。
     */
    public Integer containerLogMaxWorkers;

    /**
     * 检查容器日志是否需要轮转的间隔，3s-60s。
     */
    public String containerLogMonitorInterval;

    /**
     * 磁盘使用率超过该百分比时持续做镜像 GC，60-95，须大于 imageGCLowThresholdPercent。
     */
    public Integer imageGCHighThresholdPercent;

    /**
     * 磁盘使用率低于该百分比时不做镜像 GC，30-90。
     */
    public Integer imageGCLowThresholdPercent;

    /**
     * kubelet 只读端口，0 表示关闭，否则 1-65535。
     * 该端口无认证，不建议开启。
     */
    public Integer readOnlyPort;

    /**
     * ConfigMap、Secret 变更的探测方式：Get、Cache、Watch。
     */
    public String configMapAndSecretChangeDetectionStrategy;

    /**
     * 允许使用的不安全 sysctl，前缀只允许 kernel.shm、kernel.msg、kernel.sem、fs.mqueue.、net.，可带结尾的 *。
     */
    public List<String> allowedUnsafeSysctls;

    /**
     * 特性门控，特性名不能重复。
     */
    public List<FeatureGate> featureGates;

    /**
     * 为 Kubernetes 系统守护进程预留的资源。
     * 不配置时按节点规格取平台默认预留，只填部分字段时其余字段仍取默认。
     */
    public ResourceReservation kubeReserved;

    /**
     * 为操作系统预留的资源。
     * 不配置时按节点规格取平台默认预留，只填部分字段时其余字段仍取默认。
     */
    public ResourceReservation systemReserved;

    /**
     * 硬驱逐阈值，达到后立即驱逐 Pod。
     */
    public EvictionSignals evictionHard;

    /**
     * 软驱逐阈值，持续超过 evictionSoftGracePeriod 后驱逐 Pod；配置它时须同时配置对应信号的宽限期。
     */
    public EvictionSignals evictionSoft;

    /**
     * 软驱逐的宽限期（时长，如 1m30s），信号须与 evictionSoft 一致。
     */
    public EvictionSignals evictionSoftGracePeriod;

    public String getCpuManagerPolicy() {
        return this.cpuManagerPolicy;
    }

    public void setCpuManagerPolicy(String cpuManagerPolicy) {
        this.cpuManagerPolicy = cpuManagerPolicy;
    }

    public String getTopologyManagerPolicy() {
        return this.topologyManagerPolicy;
    }

    public void setTopologyManagerPolicy(String topologyManagerPolicy) {
        this.topologyManagerPolicy = topologyManagerPolicy;
    }

    public Integer getMaxPods() {
        return this.maxPods;
    }

    public void setMaxPods(Integer maxPods) {
        this.maxPods = maxPods;
    }

    public Boolean getCpuCFSQuota() {
        return this.cpuCFSQuota;
    }

    public void setCpuCFSQuota(Boolean cpuCFSQuota) {
        this.cpuCFSQuota = cpuCFSQuota;
    }

    public Integer getPodPidsLimit() {
        return this.podPidsLimit;
    }

    public void setPodPidsLimit(Integer podPidsLimit) {
        this.podPidsLimit = podPidsLimit;
    }

    public Integer getKubeAPIQPS() {
        return this.kubeAPIQPS;
    }

    public void setKubeAPIQPS(Integer kubeAPIQPS) {
        this.kubeAPIQPS = kubeAPIQPS;
    }

    public Integer getKubeAPIBurst() {
        return this.kubeAPIBurst;
    }

    public void setKubeAPIBurst(Integer kubeAPIBurst) {
        this.kubeAPIBurst = kubeAPIBurst;
    }

    public Integer getEventRecordQPS() {
        return this.eventRecordQPS;
    }

    public void setEventRecordQPS(Integer eventRecordQPS) {
        this.eventRecordQPS = eventRecordQPS;
    }

    public Integer getEventBurst() {
        return this.eventBurst;
    }

    public void setEventBurst(Integer eventBurst) {
        this.eventBurst = eventBurst;
    }

    public Integer getRegistryPullQPS() {
        return this.registryPullQPS;
    }

    public void setRegistryPullQPS(Integer registryPullQPS) {
        this.registryPullQPS = registryPullQPS;
    }

    public Integer getRegistryBurst() {
        return this.registryBurst;
    }

    public void setRegistryBurst(Integer registryBurst) {
        this.registryBurst = registryBurst;
    }

    public Boolean getSerializeImagePulls() {
        return this.serializeImagePulls;
    }

    public void setSerializeImagePulls(Boolean serializeImagePulls) {
        this.serializeImagePulls = serializeImagePulls;
    }

    public String getContainerLogMaxSize() {
        return this.containerLogMaxSize;
    }

    public void setContainerLogMaxSize(String containerLogMaxSize) {
        this.containerLogMaxSize = containerLogMaxSize;
    }

    public Integer getContainerLogMaxFiles() {
        return this.containerLogMaxFiles;
    }

    public void setContainerLogMaxFiles(Integer containerLogMaxFiles) {
        this.containerLogMaxFiles = containerLogMaxFiles;
    }

    public Integer getContainerLogMaxWorkers() {
        return this.containerLogMaxWorkers;
    }

    public void setContainerLogMaxWorkers(Integer containerLogMaxWorkers) {
        this.containerLogMaxWorkers = containerLogMaxWorkers;
    }

    public String getContainerLogMonitorInterval() {
        return this.containerLogMonitorInterval;
    }

    public void setContainerLogMonitorInterval(String containerLogMonitorInterval) {
        this.containerLogMonitorInterval = containerLogMonitorInterval;
    }

    public Integer getImageGCHighThresholdPercent() {
        return this.imageGCHighThresholdPercent;
    }

    public void setImageGCHighThresholdPercent(Integer imageGCHighThresholdPercent) {
        this.imageGCHighThresholdPercent = imageGCHighThresholdPercent;
    }

    public Integer getImageGCLowThresholdPercent() {
        return this.imageGCLowThresholdPercent;
    }

    public void setImageGCLowThresholdPercent(Integer imageGCLowThresholdPercent) {
        this.imageGCLowThresholdPercent = imageGCLowThresholdPercent;
    }

    public Integer getReadOnlyPort() {
        return this.readOnlyPort;
    }

    public void setReadOnlyPort(Integer readOnlyPort) {
        this.readOnlyPort = readOnlyPort;
    }

    public String getConfigMapAndSecretChangeDetectionStrategy() {
        return this.configMapAndSecretChangeDetectionStrategy;
    }

    public void setConfigMapAndSecretChangeDetectionStrategy(String configMapAndSecretChangeDetectionStrategy) {
        this.configMapAndSecretChangeDetectionStrategy = configMapAndSecretChangeDetectionStrategy;
    }

    public List<String> getAllowedUnsafeSysctls() {
        return this.allowedUnsafeSysctls;
    }

    public void setAllowedUnsafeSysctls(List<String> allowedUnsafeSysctls) {
        this.allowedUnsafeSysctls = allowedUnsafeSysctls;
    }

    public List<FeatureGate> getFeatureGates() {
        return this.featureGates;
    }

    public void setFeatureGates(List<FeatureGate> featureGates) {
        this.featureGates = featureGates;
    }

    public ResourceReservation getKubeReserved() {
        return this.kubeReserved;
    }

    public void setKubeReserved(ResourceReservation kubeReserved) {
        this.kubeReserved = kubeReserved;
    }

    public ResourceReservation getSystemReserved() {
        return this.systemReserved;
    }

    public void setSystemReserved(ResourceReservation systemReserved) {
        this.systemReserved = systemReserved;
    }

    public EvictionSignals getEvictionHard() {
        return this.evictionHard;
    }

    public void setEvictionHard(EvictionSignals evictionHard) {
        this.evictionHard = evictionHard;
    }

    public EvictionSignals getEvictionSoft() {
        return this.evictionSoft;
    }

    public void setEvictionSoft(EvictionSignals evictionSoft) {
        this.evictionSoft = evictionSoft;
    }

    public EvictionSignals getEvictionSoftGracePeriod() {
        return this.evictionSoftGracePeriod;
    }

    public void setEvictionSoftGracePeriod(EvictionSignals evictionSoftGracePeriod) {
        this.evictionSoftGracePeriod = evictionSoftGracePeriod;
    }

}