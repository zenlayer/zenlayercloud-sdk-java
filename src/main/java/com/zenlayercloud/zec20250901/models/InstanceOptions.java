package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;


/**
 * 实例选项配置。
 */
public class InstanceOptions extends TeaModel {


    /**
     * 是否启用嵌套虚拟化。
     * 该功能已下线。
     */
    @Deprecated
    public Boolean nestedVirtualization;

    @Deprecated
    public Boolean getNestedVirtualization() {
        return this.nestedVirtualization;
    }

    @Deprecated
    public void setNestedVirtualization(Boolean nestedVirtualization) {
        this.nestedVirtualization = nestedVirtualization;
    }

}