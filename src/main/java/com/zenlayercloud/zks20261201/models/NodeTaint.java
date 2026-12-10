package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 节点污点。
 */
public class NodeTaint extends TeaModel {


    /**
     * 污点键，格式为 [前缀/]名称：名称不超过 63 个字符，只允许字母、数字和 - _ .，且以字母或数字开头和结尾；前缀是不超过 253 个字符的 DNS 子域名。
     * 同一个键与效果的组合不能重复。
     */
    public String key;

    /**
     * 污点值，不超过 63 个字符，只允许字母、数字和 - _ .，且以字母或数字开头和结尾，可为空。
     */
    public String value;

    /**
     * 污点效果：NoSchedule、PreferNoSchedule、NoExecute。
     */
    public String effect;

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

    public String getEffect() {
        return this.effect;
    }

    public void setEffect(String effect) {
        this.effect = effect;
    }

}