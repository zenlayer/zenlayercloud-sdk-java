package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 描述了一种可售的本地盘规格。
 */
public class LocalDiskSpec extends TeaModel {


    /**
     * 本地盘种类。
     * 创建实例或询价时作为`localDisks.diskCategory`传入。
     */
    public String diskCategory;

    /**
     * 本地盘大小。
     * 单位：GiB。
     * 本地盘只能按固定容量档位购买，创建实例或询价时作为`localDisks.diskSize`传入。
     */
    public Integer diskSize;

    /**
     * 可配置该规格本地盘的实例类型族列表，如`z2a`。
     * 只有实例规格（如`z2a.cpu.1`）的第一段（实例类型族）在列表中的实例才能配置该规格。
     */
    public List<String> instanceTypes;

    public String getDiskCategory() {
        return this.diskCategory;
    }

    public void setDiskCategory(String diskCategory) {
        this.diskCategory = diskCategory;
    }

    public Integer getDiskSize() {
        return this.diskSize;
    }

    public void setDiskSize(Integer diskSize) {
        this.diskSize = diskSize;
    }

    public List<String> getInstanceTypes() {
        return this.instanceTypes;
    }

    public void setInstanceTypes(List<String> instanceTypes) {
        this.instanceTypes = instanceTypes;
    }

}