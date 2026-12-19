package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;


/**
 * 描述监听器的基本信息。
 */
public class Listener extends TeaModel {


    /**
     * 负载均衡监听器ID。
     */
    public String listenerId;

    /**
     * 监听器的名称。
     */
    public String listenerName;

    /**
     * 所属负载均衡实例的IP堆栈类型。
     * 监听器本身没有堆栈类型，该值取自其所属的负载均衡实例。
     */
    public String ipStackType;

    /**
     * 监听器协议。
     */
    public String protocol;

    /**
     * 监听器端口。
     * 多个端口使用半角逗号（,）分隔。
     * 当端口是范围时用`-`连接，例如：10000-10005。
     * 端口的取值范围为0～65535，0代表全范围端口。
     * 如果传多个单独的端口连续，将会被自动聚合为范围端口。
     */
    public String port;

    /**
     * 监听器的健康检查信息。
     */
    public HealthCheck healthCheck;

    /**
     * 监听器的调度算法。
     */
    public String scheduler;

    /**
     * 工作模式。
     */
    public String kind;

    /**
     * 创建时间。
     * 按照ISO8601标准表示，使用UTC时间，格式为：YYYY-MM-ddTHH:mm:ssZ。
     */
    public String createTime;

    /**
     * 会话保持时间，单位秒。
     * 与`algoOpts`（调度算法高级选项）互斥，该监听器开启`algoOpts`时该字段恒为空/0。
     */
    public Integer persistent;

    /**
     * 调度算法高级选项。
     * 仅当工作模式（`kind`）为`DR`且调度算法（`scheduler`）为`mh`时才可能有值；未开启时该字段为空，查询接口不会返回`None`。
     * 开启后与会话保持（`persistent`）互斥。
     */
    public String algoOpts;

    /**
     * 是否开启ProxyProtocol。
     * `2`表示开启，`0`表示关闭。
     * 仅IPv4负载均衡实例的`TCP`协议、`FNAT`/`DNAT`工作模式监听器才可能开启，历史监听器均为关闭。
     */
    public Integer proxyProtocol;

    /**
     * 空闲超时时间，单位秒。
     */
    public Integer idleTimeout;

    /**
     * 连接排空时长，单位秒。
     * `0`表示关闭连接排空。
     * 该监听器开启`algoOpts`时恒为0。
     */
    public Integer drainTimeout;

    public String getListenerId() {
        return this.listenerId;
    }

    public void setListenerId(String listenerId) {
        this.listenerId = listenerId;
    }

    public String getListenerName() {
        return this.listenerName;
    }

    public void setListenerName(String listenerName) {
        this.listenerName = listenerName;
    }

    public String getIpStackType() {
        return this.ipStackType;
    }

    public void setIpStackType(String ipStackType) {
        this.ipStackType = ipStackType;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public String getPort() {
        return this.port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public HealthCheck getHealthCheck() {
        return this.healthCheck;
    }

    public void setHealthCheck(HealthCheck healthCheck) {
        this.healthCheck = healthCheck;
    }

    public String getScheduler() {
        return this.scheduler;
    }

    public void setScheduler(String scheduler) {
        this.scheduler = scheduler;
    }

    public String getKind() {
        return this.kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public Integer getPersistent() {
        return this.persistent;
    }

    public void setPersistent(Integer persistent) {
        this.persistent = persistent;
    }

    public String getAlgoOpts() {
        return this.algoOpts;
    }

    public void setAlgoOpts(String algoOpts) {
        this.algoOpts = algoOpts;
    }

    public Integer getProxyProtocol() {
        return this.proxyProtocol;
    }

    public void setProxyProtocol(Integer proxyProtocol) {
        this.proxyProtocol = proxyProtocol;
    }

    public Integer getIdleTimeout() {
        return this.idleTimeout;
    }

    public void setIdleTimeout(Integer idleTimeout) {
        this.idleTimeout = idleTimeout;
    }

    public Integer getDrainTimeout() {
        return this.drainTimeout;
    }

    public void setDrainTimeout(Integer drainTimeout) {
        this.drainTimeout = drainTimeout;
    }

}