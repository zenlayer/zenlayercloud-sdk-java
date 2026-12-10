package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 透传到 Worker 实例的标签。
 */
public class NodePoolTag extends TeaModel {


    /**
     * 标签键，1~64个字符，同一节点池内不能重复；zks: 前缀由系统保留。
     */
    public String key;

    /**
     * 标签值，1~64个字符。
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