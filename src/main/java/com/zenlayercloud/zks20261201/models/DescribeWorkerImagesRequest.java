package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeWorkerImagesRequest extends TeaModel {


    /**
     * 集群ID。
     * 返回与该集群当前版本对应的 Kubernetes 版本匹配的镜像。
     */
    public String clusterId;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

}