package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 集群维护策略。未设置维护窗口时由平台安排维护时间，计划时间见nextPlannedMaintenanceTime。
 */
public class MaintenancePolicyInfo extends TeaModel {


    /**
     * 维护窗口所在的星期（UTC）。
     * 未设置维护窗口（由平台安排维护时间）时不返回。
     */
    public List<String> weeklyDays;

    /**
     * 维护窗口开始时间，HH:mm格式，UTC。
     * 未设置维护窗口（由平台安排维护时间）时不返回。
     */
    public String startTime;

    /**
     * 每次维护窗口的时长，单位：小时。
     * 未设置维护窗口（由平台安排维护时间）时不返回。
     */
    public Integer durationHours;

    /**
     * 下一次维护窗口的开始时间。
     * 未设置维护窗口（由平台安排维护时间）时不返回。
     */
    public String nextWindowStartTime;

    /**
     * 最近一次计划维护的开始时间；没有已排期的维护时不返回。
     */
    public String nextPlannedMaintenanceTime;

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

    public String getNextWindowStartTime() {
        return this.nextWindowStartTime;
    }

    public void setNextWindowStartTime(String nextWindowStartTime) {
        this.nextWindowStartTime = nextWindowStartTime;
    }

    public String getNextPlannedMaintenanceTime() {
        return this.nextPlannedMaintenanceTime;
    }

    public void setNextPlannedMaintenanceTime(String nextPlannedMaintenanceTime) {
        this.nextPlannedMaintenanceTime = nextPlannedMaintenanceTime;
    }

}