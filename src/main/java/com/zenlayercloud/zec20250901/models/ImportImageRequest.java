package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class ImportImageRequest extends TeaModel {


    /**
     * 镜像文件的下载链接，需为公开可访问的第三方存储链接。
     */
    public String sourceUrl;

    /**
     * 名称。
     * 范围2到63个字符。
     * 仅支持输入字母、数字、-/_和英文句点(.)。
     * 且必须以数字或字母开头和结尾。
     */
    public String imageName;

    /**
     * 镜像导入成功后分发到的节点ID。
     * 可通过调用 **DescribeRegions** 获取。
     */
    public String regionId;

    /**
     * 镜像的操作系统，例如 Ubuntu、CentOS、Other Linux、Windows。
     * 仅用于控制台展示镜像名称，不影响导入。
     */
    public String osDistro;

    /**
     * 镜像所放的资源组ID，如不指定则放入默认资源组。
     */
    public String resourceGroupId;

    /**
     * 导入镜像时关联的标签。
     * 注意：·关联`标签键`不能重复。
     */
    public TagAssociation tags;

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getImageName() {
        return this.imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getOsDistro() {
        return this.osDistro;
    }

    public void setOsDistro(String osDistro) {
        this.osDistro = osDistro;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
    }

    public TagAssociation getTags() {
        return this.tags;
    }

    public void setTags(TagAssociation tags) {
        this.tags = tags;
    }

}