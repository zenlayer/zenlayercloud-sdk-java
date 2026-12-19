package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DeleteListenersRequest extends TeaModel {


    /**
     * 负载均衡实例ID。
     * 可通过调用 **DescribeLoadBalancers** 获取。
     */
    public String loadBalancerId;

    /**
     * 要删除的监听器ID列表，必须属于`loadBalancerId`指定的负载均衡实例。
     * 可通过调用 **DescribeListeners** 获取。
     */
    public List<String> listenerIds;

    public String getLoadBalancerId() {
        return this.loadBalancerId;
    }

    public void setLoadBalancerId(String loadBalancerId) {
        this.loadBalancerId = loadBalancerId;
    }

    public List<String> getListenerIds() {
        return this.listenerIds;
    }

    public void setListenerIds(List<String> listenerIds) {
        this.listenerIds = listenerIds;
    }

}