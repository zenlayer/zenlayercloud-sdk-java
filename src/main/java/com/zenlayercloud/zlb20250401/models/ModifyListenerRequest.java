package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class ModifyListenerRequest extends TeaModel {


    /**
     * 负载均衡器ID。
     * 可通过调用 **DescribeLoadBalancers** 获取。
     */
    public String loadBalancerId;

    /**
     * 负载均衡器的监听器ID。
     * 可通过调用 **DescribeListeners** 获取。
     */
    public String listenerId;

    /**
     * 负载均衡器的监听器名称。
     * 不传则不会进行修改。
     */
    public String listenerName;

    /**
     * 负载均衡器的监听器健康检查。
     * 不传则不会修改，如果开启或关闭，请设置`HealthCheck.enabled`字段。
     */
    public HealthCheck healthCheck;

    /**
     * 监听器的调度算法。
     * 不传则不会进行修改。
     */
    public String scheduler;

    /**
     * 监听器端口。
     * 多个端口使用半角逗号（,）分隔。
     * 当端口是范围时用`-`连接，例如：10000-10005。
     * 端口的取值范围为0～65535，0代表全范围端口。
     * 不指定将不会进行修改。
     * 范围端口与全端口在配额计算中均按1个端口计。
     * 连续的单端口会被自动合并为区间端口后再保存和返回，例如`1,2,3,4,5`会被保存为`1-5`。
     */
    public String port;

    /**
     * 工作模式。
     * 修改为`DR`模式后，后端服务器上已指定的端口将失效，一律跟随监听器端口。
     * 修改后必须与该负载均衡器下其他监听器的工作模式保持一致。
     * DR模式下监听器不支持设置为全端口（0）；监听器当前端口已是全端口（0）时，也不允许修改为`DR`。
     * 负载均衡实例的`ipStackType`为`IPv6`时只支持`DR`。
     */
    public String kind;

    /**
     * 会话保持时间，单位秒。
     * 与`algoOpts`（调度算法高级选项）互斥：若该监听器已开启`algoOpts`，不可修改为非0值，需一并传`algoOpts=None`将其清空。
     */
    public Integer persistent;

    /**
     * 空闲超时时间，单位秒。
     */
    public Integer idleTimeout;

    /**
     * 连接排空时长，单位秒。
     * 移除后端服务器时，已建立的连接会在该时长内继续转发。
     * 不传表示不修改；传0表示关闭连接排空。
     * 与`algoOpts`（调度算法高级选项）互斥：修改后该监听器开启了`algoOpts`时只能为0，不传则自动置为0；本次关闭`algoOpts`且不传时，自动恢复为默认值120。
     */
    public Integer drainTimeout;

    /**
     * 调度算法高级选项。
     * 仅当工作模式（`kind`）为`DR`且调度算法（`scheduler`）为`mh`时可设置。
     * 不传表示不修改该字段；传`None`表示显式清空已开启的选项。
     * 校验按修改后生效的最终状态判定：若该监听器已开启此选项，把`kind`或`scheduler`改为其它组合时也需一并传`None`。
     * 开启后与会话保持（`persistent`）互斥：若该监听器已开启此选项，把`persistent`改为非0值同样会报错，需一并传`None`将其清空。
     * 负载均衡已绑定内网IP时不支持开启。
     */
    public String algoOpts;

    /**
     * 是否开启ProxyProtocol。
     * `2`表示开启，`0`表示关闭，不传表示不修改。
     * 仅当负载均衡实例的`ipStackType`为`IPv4`、监听协议为`TCP`且工作模式（`kind`）为`FNAT`或`DNAT`时可开启；校验按修改后生效的最终状态判定：若该监听器已开启，把`kind`改为`DR`时需一并传`0`关闭。
     */
    public Integer proxyProtocol;

    public String getLoadBalancerId() {
        return this.loadBalancerId;
    }

    public void setLoadBalancerId(String loadBalancerId) {
        this.loadBalancerId = loadBalancerId;
    }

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

    public String getPort() {
        return this.port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getKind() {
        return this.kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public Integer getPersistent() {
        return this.persistent;
    }

    public void setPersistent(Integer persistent) {
        this.persistent = persistent;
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

}