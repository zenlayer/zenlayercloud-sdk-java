package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class ModifyClusterAttributeRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 集群名称。
     * 1~63个字符，可包含数字、中文、英文字母和短划线（-），不能以短划线开头。
     * 不传时不修改。
     */
    public String clusterName;

    /**
     * 维护窗口所在的星期（UTC），可选多天，重复的星期按一天计。
     * 所选天数乘以durationHours为每周累计时长，至少12小时。
     * 与startTime、durationHours须同时传入，整体替换当前维护窗口；只传空列表（不传startTime、durationHours）表示清空维护窗口，改为由平台安排维护时间；三者都不传时不修改。
     */
    public List<String> weeklyDays;

    /**
     * 维护窗口开始时间，HH:mm格式，UTC。
     * 清空维护窗口时不传。
     */
    public String startTime;

    /**
     * 每次维护窗口的时长，单位：小时，取值范围4~24。
     * 清空维护窗口时不传。
     */
    public Integer durationHours;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

    public List<String> getWeeklyDays() {
        return this.weeklyDays;
    }

    public void setWeeklyDays(List<String> weeklyDays) {
        this.weeklyDays = weeklyDays;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public Integer getDurationHours() {
        return this.durationHours;
    }

    public void setDurationHours(Integer durationHours) {
        this.durationHours = durationHours;
    }

}