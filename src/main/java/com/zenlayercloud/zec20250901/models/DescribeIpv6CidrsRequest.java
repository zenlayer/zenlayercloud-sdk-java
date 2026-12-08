package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeIpv6CidrsRequest extends TeaModel {


    /**
     * 根据IPv6 CIDR地址块ID进行过滤。
     */
    public List<String> cidrIds;

    /**
     * 根据CIDR所在的节点ID进行过滤。
     * 可通过调用 **DescribeRegions** 获取。
     */
    public String regionId;

    /**
     * 根据CIDR名称进行过滤，支持模糊查询。
     */
    public String name;

    /**
     * 根据CIDR地址进行过滤。
     */
    public String cidrBlock;

    /**
     * 根据CIDR来源进行过滤。
     * CONSOLE表示从Zenlayer购买，BYOIP表示客户自带IP。
     */
    public String source;

    /**
     * 根据ASN编号进行过滤。
     */
    public Integer asn;

    /**
     * 根据是否为Anycast IP进行过滤。
     */
    public Boolean anycast;

    /**
     * 根据资源组ID进行过滤。
     */
    public String resourceGroupId;

    /**
     * 返回的分页大小，默认为20，最大为1000。
     */
    public Integer pageSize;

    /**
     * 返回的分页数。
     */
    public Integer pageNum;

    /**
     * 根据标签键进行搜索。
     * 最长不得超过20个标签键。
     */
    public List<String> tagKeys;

    /**
     * 根据标签进行搜索。
     * 最长不得超过20个标签。
     */
    public List<Tag> tags;

    public List<String> getCidrIds() {
        return this.cidrIds;
    }

    public void setCidrIds(List<String> cidrIds) {
        this.cidrIds = cidrIds;
    }

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCidrBlock() {
        return this.cidrBlock;
    }

    public void setCidrBlock(String cidrBlock) {
        this.cidrBlock = cidrBlock;
    }

    public String getSource() {
        return this.source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Integer getAsn() {
        return this.asn;
    }

    public void setAsn(Integer asn) {
        this.asn = asn;
    }

    public Boolean getAnycast() {
        return this.anycast;
    }

    public void setAnycast(Boolean anycast) {
        this.anycast = anycast;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNum() {
        return this.pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public List<String> getTagKeys() {
        return this.tagKeys;
    }

    public void setTagKeys(List<String> tagKeys) {
        this.tagKeys = tagKeys;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

}