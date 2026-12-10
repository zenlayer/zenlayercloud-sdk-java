package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 支持创建集群的节点。
 */
public class ClusterRegion extends TeaModel {


    /**
     * 节点ID。
     */
    public String regionId;

    /**
     * 节点名称。
     */
    public String regionName;

    /**
     * 节点所在城市。
     */
    public String location;

    /**
     * 节点所在城市的编码。
     */
    public String cityCode;

    /**
     * 节点所在国家或地区的编码，遵循ISO 3166-1 alpha-2。
     */
    public String countryCode;

    /**
     * 节点所在地的时区。
     */
    public String timezone;

    /**
     * 节点所属大区的标识。
     */
    public String areaName;

    /**
     * 节点所属大区的展示名。
     */
    public String areaTitle;

    /**
     * 节点所属的行政区划。
     */
    public String administrativeRegion;

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getRegionName() {
        return this.regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getAreaName() {
        return this.areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaTitle() {
        return this.areaTitle;
    }

    public void setAreaTitle(String areaTitle) {
        this.areaTitle = areaTitle;
    }

    public String getAdministrativeRegion() {
        return this.administrativeRegion;
    }

    public void setAdministrativeRegion(String administrativeRegion) {
        this.administrativeRegion = administrativeRegion;
    }

}