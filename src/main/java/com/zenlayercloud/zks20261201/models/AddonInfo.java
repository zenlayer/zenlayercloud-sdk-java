package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 可安装的组件。
 */
public class AddonInfo extends TeaModel {


    /**
     * 组件名称。
     */
    public String addonName;

    /**
     * 组件展示名称。
     */
    public String displayName;

    /**
     * 组件类别。
     */
    public String category;

    /**
     * 组件描述。
     */
    public String description;

    /**
     * 是否创建集群时默认安装。
     */
    public Boolean installByDefault;

    /**
     * 是否集群必装组件。
     * 为true时创建集群时自动安装且不能取消；installByDefault为true而required为false的组件可在创建集群时取消安装。
     */
    public Boolean required;

    /**
     * 是否托管组件。
     * 托管组件运行在平台托管的控制面上，集群中看不到它的Pod；创建集群时先于其他组件安装。
     */
    public Boolean managed;

    /**
     * 依赖的组件名称。
     * 安装本组件前须已安装这些组件，或在同一次请求中一并安装。
     */
    public List<String> dependencies;

    /**
     * 组件版本。
     * 为与查询条件中的Kubernetes版本兼容的最新版本，安装时不指定版本即使用该版本。
     */
    public String version;

    /**
     * 组件内上游程序的版本。
     */
    public String appVersion;

    /**
     * 组件配置的JSON Schema（draft-07）。
     * 安装或修改时传入的config须符合该Schema；为null表示该组件不支持配置。
     */
    public String configSchema;

    /**
     * 组件支持的操作。
     * 取值：Install（安装）、Upgrade（升级）、Modify（修改配置）、Uninstall（卸载）。
     */
    public List<String> supportedActions;

    /**
     * 组件支持的CPU架构。
     */
    public List<String> architecture;

    public String getAddonName() {
        return this.addonName;
    }

    public void setAddonName(String addonName) {
        this.addonName = addonName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getInstallByDefault() {
        return this.installByDefault;
    }

    public void setInstallByDefault(Boolean installByDefault) {
        this.installByDefault = installByDefault;
    }

    public Boolean getRequired() {
        return this.required;
    }

    public void setRequired(Boolean required) {
        this.required = required;
    }

    public Boolean getManaged() {
        return this.managed;
    }

    public void setManaged(Boolean managed) {
        this.managed = managed;
    }

    public List<String> getDependencies() {
        return this.dependencies;
    }

    public void setDependencies(List<String> dependencies) {
        this.dependencies = dependencies;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public String getConfigSchema() {
        return this.configSchema;
    }

    public void setConfigSchema(String configSchema) {
        this.configSchema = configSchema;
    }

    public List<String> getSupportedActions() {
        return this.supportedActions;
    }

    public void setSupportedActions(List<String> supportedActions) {
        this.supportedActions = supportedActions;
    }

    public List<String> getArchitecture() {
        return this.architecture;
    }

    public void setArchitecture(List<String> architecture) {
        this.architecture = architecture;
    }

}