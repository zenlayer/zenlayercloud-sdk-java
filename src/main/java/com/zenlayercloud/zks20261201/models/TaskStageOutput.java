package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群任务阶段的产出项。
 */
public class TaskStageOutput extends TeaModel {


    /**
     * 产出项名称，如vpcId、subnetId、securityGroupId。
     */
    public String key;

    /**
     * 产出项的值。
     */
    public String value;

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

}