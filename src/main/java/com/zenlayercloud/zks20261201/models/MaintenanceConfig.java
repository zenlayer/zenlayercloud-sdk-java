package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 集群维护设置。
 */
public class MaintenanceConfig extends TeaModel {


    /**
     * 维护窗口所在的星期（UTC），可选多天，重复的星期按一天计。
     * 所选天数乘以durationHours为每周累计时长，至少12小时。
     */
    public List<String> weeklyDays;

    /**
     * 维护窗口开始时间，HH:mm格式，UTC。
     */
    public String startTime;

    /**
     * 每次维护窗口的时长，单位：小时，取值范围4~24。
     */
    public Integer durationHours;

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