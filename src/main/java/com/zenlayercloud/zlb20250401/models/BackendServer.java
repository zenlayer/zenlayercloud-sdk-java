package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;


/**
 * 后端服务器信息。
 */
public class BackendServer extends TeaModel {


    /**
     * 实例ID。
     * 如果是zec实例作为后端服务器，可通过调用 **zec:DescribeInstances** 从返回的instanceId字段获取。
     * 可不传；不传时按`privateIpAddress`定位（注册时自动查找该IP所属的实例）。
     */
    public String instanceId;

    /**
     * 实例上绑定网卡的私网IP地址。
     * 负载均衡实例的`ipStackType`为`IPv6`时，此处填该实例网卡上的IPv6地址（公网或内网均可），可不指定`instanceId`，此时自动查找该IP所属的实例，查不到时报错。
     * 同一实例的多个IP可分别作为后端服务器；同一IP在一个监听器下只能注册一次。
     */
    public String privateIpAddress;

    /**
     * 后端服务修改后的转发权重。
     * 创建绑定服务器时默认值为100；修改时如果不指定，则不会修改。
     * 删除时不需要指定该参数。
     */
    public Integer weight;

    /**
     * 请求转发和健康检查的目标端口。
     * 如果为空，将跟随监听器端口配置。
     * 删除时不需要指定该参数。
     * 如果监听器转发模式为`DR`、监听器端口为全端口（0）或监听多个端口，不支持指定目标端口，必须跟随监听器端口。
     */
    public Integer port;

    public String getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public String getPrivateIpAddress() {
        return this.privateIpAddress;
    }

    public void setPrivateIpAddress(String privateIpAddress) {
        this.privateIpAddress = privateIpAddress;
    }

    public Integer getWeight() {
        return this.weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public Integer getPort() {
        return this.port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

}