package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DeleteClusterRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 删除集群时要保留的资源ID列表。
     * 须为 **DescribeClusterResources** 返回中changeable为true、且未释放的资源。
     * 保留的资源不再归集群管理，留在账号中继续计费。
     */
    public List<String> retainResources;

    /**
     * 是否保留集群中 LoadBalancer 类型 Service 创建的负载均衡及随其创建的公网 IP。
     * 默认 false：随集群删除。
     * 保留的负载均衡不再归集群管理，留在账号中继续计费。
     */
    public Boolean retainLoadBalancers;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public List<String> getRetainResources() {
        return this.retainResources;
    }

    public void setRetainResources(List<String> retainResources) {
        this.retainResources = retainResources;
    }

    public Boolean getRetainLoadBalancers() {
        return this.retainLoadBalancers;
    }

    public void setRetainLoadBalancers(Boolean retainLoadBalancers) {
        this.retainLoadBalancers = retainLoadBalancers;
    }

}