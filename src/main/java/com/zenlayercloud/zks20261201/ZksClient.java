/*
 * Zenlayer.com Inc.
 * Copyright (c) 2014-2022 All Rights Reserved.
 */
package com.zenlayercloud.zks20261201;

import com.aliyun.tea.TeaModel;
import com.aliyun.teautil.Common;
import com.aliyun.teautil.models.RuntimeOptions;
import com.zenlayercloud.zks20261201.models.*;
import com.zenlayercloud.common.AbstractClient;
import com.zenlayercloud.common.Config;
import com.zenlayercloud.common.Credential;
import com.zenlayercloud.common.TokenCredential;

import java.util.Map;


public class ZksClient extends AbstractClient {
    private static final String VERSION = "2026-12-01";
    private static final String ENDPOINT = "console.zenlayer.com";
    private static final String PATH = "/api/v2/zks";

    public ZksClient(Credential credential, Config config) {
        super(credential, config,
            config.getEndpoint() != null ? config.getEndpoint() : ENDPOINT,
            VERSION, PATH);
    }

    public ZksClient(TokenCredential credential, Config config) {
        super(credential, config,
            config.getEndpoint() != null ? config.getEndpoint() : ENDPOINT,
            VERSION, PATH);
    }

        /**
         * 查询当前团队是否已授权Kubernetes服务。
         */
    public DescribeKubernetesServiceStatusResponse describeKubernetesServiceStatus(DescribeKubernetesServiceStatusRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeKubernetesServiceStatus",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeKubernetesServiceStatusResponse());
    }

        /**
         * 为当前账号开通托管Kubernetes服务，授权平台以您的账号在云上创建集群所需的网络、负载均衡等资源。
         */
    public EnableKubernetesServiceResponse enableKubernetesService(EnableKubernetesServiceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "EnableKubernetesService",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new EnableKubernetesServiceResponse());
    }

        /**
         * 查询支持创建集群的节点。
         */
    public DescribeClusterRegionsResponse describeClusterRegions(DescribeClusterRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterRegionsResponse());
    }

        /**
         * 查询可用于创建集群的规格及其能力与管理费。
         */
    public DescribeClusterSpecsResponse describeClusterSpecs(DescribeClusterSpecsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterSpecs",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterSpecsResponse());
    }

        /**
         * 查询节点支持的Kubernetes版本。
         */
    public DescribeKubernetesVersionsResponse describeKubernetesVersions(DescribeKubernetesVersionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeKubernetesVersions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeKubernetesVersionsResponse());
    }

        /**
         * 查询创建集群的价格，包括集群管理费，以及创建在您账号下的负载均衡、NAT网关、弹性公网IP等依赖资源的价格。
         */
    public InquiryPriceCreateClusterResponse inquiryPriceCreateCluster(InquiryPriceCreateClusterRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceCreateCluster",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceCreateClusterResponse());
    }

        /**
         * 创建托管Kubernetes集群。
         */
    public CreateClusterResponse createCluster(CreateClusterRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateCluster",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateClusterResponse());
    }

        /**
         * 查询集群列表。
         */
    public DescribeClustersResponse describeClusters(DescribeClustersRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusters",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClustersResponse());
    }

        /**
         * 查询单个集群的详细信息。
         */
    public DescribeClusterDetailResponse describeClusterDetail(DescribeClusterDetailRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterDetail",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterDetailResponse());
    }

        /**
         * 查询系统为集群创建的VPC、子网、安全组、负载均衡等关联资源。
         */
    public DescribeClusterResourcesResponse describeClusterResources(DescribeClusterResourcesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterResources",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterResourcesResponse());
    }

        /**
         * 查询开启集群API Server公网访问时新建公网IP的价格。
         */
    public InquiryPriceModifyClusterEndpointResponse inquiryPriceModifyClusterEndpoint(InquiryPriceModifyClusterEndpointRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceModifyClusterEndpoint",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceModifyClusterEndpointResponse());
    }

        /**
         * 开启或关闭集群API Server的公网访问（异步）。
         */
    public ModifyClusterEndpointResponse modifyClusterEndpoint(ModifyClusterEndpointRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyClusterEndpoint",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyClusterEndpointResponse());
    }

        /**
         * 修改集群的名称与维护窗口。
         */
    public ModifyClusterAttributeResponse modifyClusterAttribute(ModifyClusterAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyClusterAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyClusterAttributeResponse());
    }

        /**
         * 删除集群（异步），释放平台为集群创建的资源。
         */
    public DeleteClusterResponse deleteCluster(DeleteClusterRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteCluster",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteClusterResponse());
    }

        /**
         * 查询可用于创建节点池的节点镜像，与集群当前 Kubernetes 版本匹配。
         */
    public DescribeWorkerImagesResponse describeWorkerImages(DescribeWorkerImagesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeWorkerImages",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeWorkerImagesResponse());
    }

        /**
         * 创建节点池，并按初始节点数在您账号下创建 Worker 实例并加入集群。
         */
    public CreateNodePoolResponse createNodePool(CreateNodePoolRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateNodePool",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateNodePoolResponse());
    }

        /**
         * 为节点池新增节点。
         */
    public ScaleNodePoolResponse scaleNodePool(ScaleNodePoolRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ScaleNodePool",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ScaleNodePoolResponse());
    }

        /**
         * 查询集群的节点池列表。
         */
    public DescribeNodePoolsResponse describeNodePools(DescribeNodePoolsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNodePools",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNodePoolsResponse());
    }

        /**
         * 查询集群的 Worker 节点列表。
         */
    public DescribeClusterNodesResponse describeClusterNodes(DescribeClusterNodesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterNodes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterNodesResponse());
    }

        /**
         * 修改节点池的名称、安全组、子网、节点公网IP、容器运行时与版本，以及节点标签、污点、kubelet 与 containerd 配置。
         */
    public ModifyNodePoolAttributeResponse modifyNodePoolAttribute(ModifyNodePoolAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyNodePoolAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyNodePoolAttributeResponse());
    }

        /**
         * 排空并移出指定节点（可跨节点池），并释放对应的实例。
         */
    public RemoveNodePoolNodesResponse removeNodePoolNodes(RemoveNodePoolNodesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RemoveNodePoolNodes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RemoveNodePoolNodesResponse());
    }

        /**
         * 删除节点池，并移出、释放池内全部节点。
         */
    public DeleteNodePoolResponse deleteNodePool(DeleteNodePoolRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteNodePool",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteNodePoolResponse());
    }

        /**
         * 查询单节点可分配的 Pod 地址数满足要求、可用于创建节点池的实例规格，及每个规格的最大 Pod 数上限。
         */
    public DescribeNodePoolInstanceTypesResponse describeNodePoolInstanceTypes(DescribeNodePoolInstanceTypesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNodePoolInstanceTypes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNodePoolInstanceTypesResponse());
    }

        /**
         * 为当前用户获取访问集群的 kubeconfig。
         */
    public DescribeClusterUserKubeconfigResponse describeClusterUserKubeconfig(DescribeClusterUserKubeconfigRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterUserKubeconfig",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterUserKubeconfigResponse());
    }

        /**
         * 查询集群上已签发的访问凭据。
         */
    public DescribeClusterCredentialsResponse describeClusterCredentials(DescribeClusterCredentialsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterCredentials",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterCredentialsResponse());
    }

        /**
         * 撤销一张未过期的访问凭据。
         */
    public RevokeClusterCredentialResponse revokeClusterCredential(RevokeClusterCredentialRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RevokeClusterCredential",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RevokeClusterCredentialResponse());
    }

        /**
         * 删除一张已过期或已撤销的访问凭据记录。
         */
    public DeleteClusterCredentialResponse deleteClusterCredential(DeleteClusterCredentialRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteClusterCredential",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteClusterCredentialResponse());
    }

        /**
         * 查询指定集群或指定节点与Kubernetes版本可用的组件，以及组件的版本、配置Schema与支持的操作。
         */
    public DescribeAddonsResponse describeAddons(DescribeAddonsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeAddons",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeAddonsResponse());
    }

        /**
         * 查询组件指定版本或最新版本的信息，以及可升级到的更新版本。
         */
    public DescribeAddonResponse describeAddon(DescribeAddonRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeAddon",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeAddonResponse());
    }

        /**
         * 查询集群中已安装的组件及其状态。
         */
    public DescribeClusterAddonsResponse describeClusterAddons(DescribeClusterAddonsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterAddons",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterAddonsResponse());
    }

        /**
         * 在集群中安装一个或多个组件（异步）。
         */
    public InstallClusterAddonsResponse installClusterAddons(InstallClusterAddonsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InstallClusterAddons",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InstallClusterAddonsResponse());
    }

        /**
         * 修改集群中已安装组件的配置（异步）。
         */
    public ModifyClusterAddonResponse modifyClusterAddon(ModifyClusterAddonRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyClusterAddon",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyClusterAddonResponse());
    }

        /**
         * 将集群中的一个或多个组件升级到指定版本（异步）。
         */
    public UpgradeClusterAddonsResponse upgradeClusterAddons(UpgradeClusterAddonsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UpgradeClusterAddons",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UpgradeClusterAddonsResponse());
    }

        /**
         * 卸载集群中的一个或多个组件（异步）。
         */
    public UninstallClusterAddonsResponse uninstallClusterAddons(UninstallClusterAddonsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UninstallClusterAddons",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UninstallClusterAddonsResponse());
    }

        /**
         * 查询集群的任务列表，不含阶段明细。
         */
    public DescribeClusterTasksResponse describeClusterTasks(DescribeClusterTasksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterTasks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterTasksResponse());
    }

        /**
         * 查询集群任务的详情，含全部阶段的进度。
         */
    public DescribeClusterTaskDetailResponse describeClusterTaskDetail(DescribeClusterTaskDetailRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterTaskDetail",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterTaskDetailResponse());
    }

        /**
         * 查询可授予用户的角色，包含预置角色和集群里已有的自定义角色。
         */
    public DescribeClusterRolesResponse describeClusterRoles(DescribeClusterRolesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterRoles",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterRolesResponse());
    }

        /**
         * 查询集群里的命名空间。
         */
    public DescribeClusterNamespacesResponse describeClusterNamespaces(DescribeClusterNamespacesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterNamespaces",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterNamespacesResponse());
    }

        /**
         * 按用户或按集群查询授权。
         */
    public DescribeClusterUserPermissionsResponse describeClusterUserPermissions(DescribeClusterUserPermissionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterUserPermissions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterUserPermissionsResponse());
    }

        /**
         * 按用户汇总查询在集群上有授权的用户。
         */
    public DescribeClusterUsersResponse describeClusterUsers(DescribeClusterUsersRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeClusterUsers",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeClusterUsersResponse());
    }

        /**
         * 给一个或多个用户授予集群的权限（异步）。
         */
    public GrantClusterPermissionsResponse grantClusterPermissions(GrantClusterPermissionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "GrantClusterPermissions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new GrantClusterPermissionsResponse());
    }

        /**
         * 撤销用户在集群上的授权（异步）。
         */
    public RevokeClusterPermissionsResponse revokeClusterPermissions(RevokeClusterPermissionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RevokeClusterPermissions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RevokeClusterPermissionsResponse());
    }

}