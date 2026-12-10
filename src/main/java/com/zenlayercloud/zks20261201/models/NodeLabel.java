package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 节点标签。
 */
public class NodeLabel extends TeaModel {


    /**
     * 标签键，格式为 [前缀/]名称，同一节点池内不能重复；kubernetes.io、k8s.io、zks.zenlayer.com 域（含子域）下的标签由系统保留，不可设置。
     */
    public String key;

    /**
     * 标签值，不超过 63 个字符，只允许字母、数字和 - _ .，且以字母或数字开头和结尾，可为空。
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