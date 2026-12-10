package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeWorkerImagesResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 可用于创建节点池的镜像，修订号大（较新）的在前。
     */
    public List<WorkerImageInfo> images;

    /**
     * 集群当前版本支持的容器运行时及版本，创建节点池时用来选 containerd 版本；未登记时为空数组。
     */
    public List<KubernetesVersionRuntime> runtimes;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<WorkerImageInfo> getImages() {
        return this.images;
    }

    public void setImages(List<WorkerImageInfo> images) {
        this.images = images;
    }

    public List<KubernetesVersionRuntime> getRuntimes() {
        return this.runtimes;
    }

    public void setRuntimes(List<KubernetesVersionRuntime> runtimes) {
        this.runtimes = runtimes;
    }

}