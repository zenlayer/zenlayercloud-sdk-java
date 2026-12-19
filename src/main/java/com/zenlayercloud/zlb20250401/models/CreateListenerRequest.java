package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class CreateListenerRequest extends TeaModel {


    /**
     * 负载均衡实例ID。
     * 可通过调用 **DescribeLoadBalancers** 获取。
     */
    public String loadBalancerId;

    /**
     * 要创建的监听器名称。
     * 仅支持字母、数字、连字符(-)和句点(.)，且开头和结尾必须是字母或数字。
     */
    public String listenerName;

    /**
     * 健康检查相关参数。
     * 不传该参数、或将`healthCheck.enabled`设为`false`时，关闭健康检查。
     */
    public HealthCheck healthCheck;

    /**
     * 监听器协议。
     */
    public String protocol;

    /**
     * 监听器的调度算法。
     */
    public String scheduler;

    /**
     * 监听器端口。
     * 多个端口使用半角逗号（,）分隔。
     * 当端口是范围时用`-`连接，例如：10000-10005。
     * 端口的取值范围为0～65535，0代表全范围端口。
     * 请注意端口不能和该监听器的其他端口有重叠。
     * 范围端口与全端口在配额计算中均按1个端口计。
     * 连续的单端口会被自动合并为区间端口后再保存和返回，例如`1,2,3,4,5`会被保存为`1-5`。
     */
    public String port;

    /**
     * 工作模式。
     * 若该负载均衡器已有监听器，默认沿用其工作模式；否则根据负载均衡实例所在的区域设定默认值（默认值可能为DNAT、FNAT）。
     * 同一负载均衡器下所有监听器工作模式必须一致，DR模式下监听器不支持设置为全端口（0）。
     * 负载均衡实例的`ipStackType`为`IPv6`时只支持`DR`，不指定时默认为`DR`。
     */
    public String kind;

    /**
     * 会话保持时间，单位秒。
     * 与`algoOpts`（调度算法高级选项）互斥：该监听器设置了`algoOpts`时不可传非0值。
     */
    public Integer persistent;

    /**
     * 空闲超时时间，单位秒。
     */
    public Integer idleTimeout;

    /**
     * 连接排空时长，单位秒。
     * 移除后端服务器时，已建立的连接会在该时长内继续转发。
     * 传0表示关闭连接排空；不传时默认为120。
     * 与`algoOpts`（调度算法高级选项）互斥：设置了`algoOpts`时只能为0，不传时默认为0。
     */
    public Integer drainTimeout;

    /**
     * 调度算法高级选项。
     * 仅当工作模式（`kind`）为`DR`且调度算法（`scheduler`）为`mh`时可设置，其它组合传入将报错。
     * 创建时传`None`等价于不设置该字段。
     * 开启后与会话保持（`persistent`）互斥，不可同时设置非0值。
     * 负载均衡已绑定内网IP时不支持开启。
     */
    public String algoOpts;

    /**
     * 是否开启ProxyProtocol，开启后将通过ProxyProtocol协议携带客户端地址到后端服务器。
     * `2`表示开启，`0`表示关闭，不传等价于关闭。
     * 仅当负载均衡实例的`ipStackType`为`IPv4`、监听协议为`TCP`且工作模式（`kind`）为`FNAT`或`DNAT`时可开启，其它组合传`2`将报错。
     */
    public Integer proxyProtocol;

    /**
     * 用于保证请求幂等性的字符串。
     * 由客户端生成，同一个账号下的不同请求不能重复。
     * 5分钟内使用同一个`clientToken`重复调用时，不会重复创建，直接返回首次调用的结果（即使其余参数不同）。
     */
    public String clientToken;

    public String getLoadBalancerId() {
        return this.loadBalancerId;
    }

    public void setLoadBalancerId(String loadBalancerId) {
        this.loadBalancerId = loadBalancerId;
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

    public String getProtocol() {
        return this.protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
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

    public String getClientToken() {
        return this.clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

}