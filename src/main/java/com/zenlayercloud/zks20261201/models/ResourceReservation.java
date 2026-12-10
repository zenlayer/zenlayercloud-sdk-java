package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * kubelet 资源预留。
 */
public class ResourceReservation extends TeaModel {


    /**
     * CPU，如 100m、1。
     */
    public String cpu;

    /**
     * 内存，如 256Mi、1Gi。
     */
    public String memory;

    /**
     * 临时存储，如 1Gi。
     */
    public String ephemeralStorage;

    /**
     * PID 数量。
     */
    public String pid;

    public String getCpu() {
        return this.cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getMemory() {
        return this.memory;
    }

    public void setMemory(String memory) {
        this.memory = memory;
    }

    public String getEphemeralStorage() {
        return this.ephemeralStorage;
    }

    public void setEphemeralStorage(String ephemeralStorage) {
        this.ephemeralStorage = ephemeralStorage;
    }

    public String getPid() {
        return this.pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

}