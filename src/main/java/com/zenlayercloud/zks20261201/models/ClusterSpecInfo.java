package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 可用于创建集群的规格。
 */
public class ClusterSpecInfo extends TeaModel {


    /**
     * 规格代码，即 **CreateCluster** 的clusterSpec参数。
     */
    public String clusterSpec;

    /**
     * 规格的展示名，按请求语言返回。
     */
    public String specName;

    /**
     * 规格的说明，按请求语言返回。
     */
    public String description;

    /**
     * 标称的Pod调度速率，即每秒可调度的Pod数，单位：个/秒。
     * 为指定测试条件下的标称值，实际速率受集群规模与调度约束影响。
     * 未提供时为null。
     */
    public Integer podRate;

    /**
     * API Server的并发请求数上限，为集群内全部API Server的合计值，单位：个。
     */
    public Integer apiServerMaxInflightRequests;

    /**
     * etcd的存储大小，即集群可存放的Kubernetes对象数据容量，单位：GiB。
     */
    public Integer etcdStorageGiB;

    /**
     * 该规格在指定节点的集群管理费（后付费，按您的折扣价），与 **InquiryPriceCreateCluster** 返回的clusterPrice一致。
     * 该节点未售卖此规格时为null。
     */
    public PriceItem price;

    public String getClusterSpec() {
        return this.clusterSpec;
    }

    public void setClusterSpec(String clusterSpec) {
        this.clusterSpec = clusterSpec;
    }

    public String getSpecName() {
        return this.specName;
    }

    public void setSpecName(String specName) {
        this.specName = specName;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getPodRate() {
        return this.podRate;
    }

    public void setPodRate(Integer podRate) {
        this.podRate = podRate;
    }

    public Integer getApiServerMaxInflightRequests() {
        return this.apiServerMaxInflightRequests;
    }

    public void setApiServerMaxInflightRequests(Integer apiServerMaxInflightRequests) {
        this.apiServerMaxInflightRequests = apiServerMaxInflightRequests;
    }

    public Integer getEtcdStorageGiB() {
        return this.etcdStorageGiB;
    }

    public void setEtcdStorageGiB(Integer etcdStorageGiB) {
        this.etcdStorageGiB = etcdStorageGiB;
    }

    public PriceItem getPrice() {
        return this.price;
    }

    public void setPrice(PriceItem price) {
        this.price = price;
    }

}