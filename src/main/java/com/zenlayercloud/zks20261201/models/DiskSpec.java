package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 磁盘规格。
 */
public class DiskSpec extends TeaModel {


    /**
     * 磁盘大小，单位GiB，不小于1。
     * 系统盘不传时由 ZEC 取镜像要求的最小值，建池时即按该默认值落到节点池（空池也返回），之后查询返回实际值；系统盘传了时不得小于所选镜像的最小系统盘（见 **DescribeWorkerImages** 的 minSystemDiskSize）；数据盘必填。
     */
    public Integer diskSize;

    /**
     * 磁盘类型，取值同 ZEC：Basic NVMe SSD、Standard NVMe SSD。
     * 不传时用 ZEC 默认的标准型，建池时即落到节点池。
     */
    public String diskCategory;

    /**
     * 是否开启突发性能，默认 ZEC 取 false。
     * 经济型盘（Basic NVMe SSD）开启突发要求 team 已开通云盘性能突发，否则受理时返回 INVALID_CLOUD_RESOURCE_PARAMETER；标准型不受限。
     */
    public Boolean burstingEnabled;

    /**
     * 同规格数据盘的块数，不小于1，默认1。
     * 仅数据盘使用（系统盘传了会被拒绝）；大于1只允许用于不格式化的裸盘（format=false）。
     */
    public Integer diskAmount;

    /**
     * 是否作为运行时盘，仅数据盘使用（系统盘传了会被拒绝），默认 false，同一节点池至多一块。
     * 运行时盘存放 /var/lib/containerd、/var/lib/kubelet、/var/log/pods；不能指定 mountPoint，format 不能为 false。
     */
    public Boolean runtimeDisk;

    /**
     * 业务盘挂载点，仅数据盘使用（系统盘传了会被拒绝），绝对路径，不能是系统目录或运行时目录，同一节点池内不重复。
     * 非运行时盘且 format 不为 false 时必填；format=false 或运行时盘时不能传。
     */
    public String mountPoint;

    /**
     * 是否格式化（ext4）并挂载，仅数据盘使用（系统盘传了会被拒绝），默认 true。
     * false 表示保留为裸盘（如 local PV、Ceph），不能传 mountPoint。
     */
    public Boolean format;

    public Integer getDiskSize() {
        return this.diskSize;
    }

    public void setDiskSize(Integer diskSize) {
        this.diskSize = diskSize;
    }

    public String getDiskCategory() {
        return this.diskCategory;
    }

    public void setDiskCategory(String diskCategory) {
        this.diskCategory = diskCategory;
    }

    public Boolean getBurstingEnabled() {
        return this.burstingEnabled;
    }

    public void setBurstingEnabled(Boolean burstingEnabled) {
        this.burstingEnabled = burstingEnabled;
    }

    public Integer getDiskAmount() {
        return this.diskAmount;
    }

    public void setDiskAmount(Integer diskAmount) {
        this.diskAmount = diskAmount;
    }

    public Boolean getRuntimeDisk() {
        return this.runtimeDisk;
    }

    public void setRuntimeDisk(Boolean runtimeDisk) {
        this.runtimeDisk = runtimeDisk;
    }

    public String getMountPoint() {
        return this.mountPoint;
    }

    public void setMountPoint(String mountPoint) {
        this.mountPoint = mountPoint;
    }

    public Boolean getFormat() {
        return this.format;
    }

    public void setFormat(Boolean format) {
        this.format = format;
    }

}