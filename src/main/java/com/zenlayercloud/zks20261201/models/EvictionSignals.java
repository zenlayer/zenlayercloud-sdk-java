package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * kubelet 驱逐信号。
 */
public class EvictionSignals extends TeaModel {


    /**
     * memory.available。
     * 阈值为资源量（如 300Mi）或百分比（如 10%）；宽限期为时长（如 1m30s）。
     */
    public String memoryAvailable;

    /**
     * nodefs.available。
     */
    public String nodefsAvailable;

    /**
     * nodefs.inodesFree。
     */
    public String nodefsInodesFree;

    /**
     * imagefs.available。
     */
    public String imagefsAvailable;

    /**
     * imagefs.inodesFree。
     */
    public String imagefsInodesFree;

    /**
     * pid.available。
     */
    public String pidAvailable;

    public String getMemoryAvailable() {
        return this.memoryAvailable;
    }

    public void setMemoryAvailable(String memoryAvailable) {
        this.memoryAvailable = memoryAvailable;
    }

    public String getNodefsAvailable() {
        return this.nodefsAvailable;
    }

    public void setNodefsAvailable(String nodefsAvailable) {
        this.nodefsAvailable = nodefsAvailable;
    }

    public String getNodefsInodesFree() {
        return this.nodefsInodesFree;
    }

    public void setNodefsInodesFree(String nodefsInodesFree) {
        this.nodefsInodesFree = nodefsInodesFree;
    }

    public String getImagefsAvailable() {
        return this.imagefsAvailable;
    }

    public void setImagefsAvailable(String imagefsAvailable) {
        this.imagefsAvailable = imagefsAvailable;
    }

    public String getImagefsInodesFree() {
        return this.imagefsInodesFree;
    }

    public void setImagefsInodesFree(String imagefsInodesFree) {
        this.imagefsInodesFree = imagefsInodesFree;
    }

    public String getPidAvailable() {
        return this.pidAvailable;
    }

    public void setPidAvailable(String pidAvailable) {
        this.pidAvailable = pidAvailable;
    }

}