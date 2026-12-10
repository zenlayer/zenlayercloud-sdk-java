package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 节点镜像信息。
 */
public class WorkerImageInfo extends TeaModel {


    /**
     * 镜像ID，创建节点池时作为 imageId 传入。
     */
    public String imageId;

    /**
     * 镜像展示名称。
     */
    public String imageName;

    /**
     * 操作系统。
     */
    public String osName;

    /**
     * 操作系统发行版，如Ubuntu。
     */
    public String osDistro;

    /**
     * 操作系统版本。
     */
    public String osVersion;

    /**
     * 镜像对应的上游 Kubernetes 版本。
     */
    public String kubernetesVersion;

    /**
     * 最小系统盘，单位GiB。
     * 创建节点池时系统盘不得小于它；0表示无要求。
     */
    public Integer minSystemDiskSize;

    /**
     * 镜像说明。
     */
    public String description;

    /**
     * 镜像登记时间。
     */
    public String createTime;

    public String getImageId() {
        return this.imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public String getImageName() {
        return this.imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getOsName() {
        return this.osName;
    }

    public void setOsName(String osName) {
        this.osName = osName;
    }

    public String getOsDistro() {
        return this.osDistro;
    }

    public void setOsDistro(String osDistro) {
        this.osDistro = osDistro;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public void setOsVersion(String osVersion) {
        this.osVersion = osVersion;
    }

    public String getKubernetesVersion() {
        return this.kubernetesVersion;
    }

    public void setKubernetesVersion(String kubernetesVersion) {
        this.kubernetesVersion = kubernetesVersion;
    }

    public Integer getMinSystemDiskSize() {
        return this.minSystemDiskSize;
    }

    public void setMinSystemDiskSize(Integer minSystemDiskSize) {
        this.minSystemDiskSize = minSystemDiskSize;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

}