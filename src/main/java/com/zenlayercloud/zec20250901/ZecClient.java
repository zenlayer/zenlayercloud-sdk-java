/*
 * Zenlayer.com Inc.
 * Copyright (c) 2014-2022 All Rights Reserved.
 */
package com.zenlayercloud.zec20250901;

import com.aliyun.tea.TeaModel;
import com.aliyun.teautil.Common;
import com.aliyun.teautil.models.RuntimeOptions;
import com.zenlayercloud.zec20250901.models.*;
import com.zenlayercloud.common.AbstractClient;
import com.zenlayercloud.common.Config;
import com.zenlayercloud.common.Credential;
import com.zenlayercloud.common.TokenCredential;

import java.util.Map;


public class ZecClient extends AbstractClient {
    private static final String VERSION = "2025-09-01";
    private static final String ENDPOINT = "console.zenlayer.com";
    private static final String PATH = "/api/v2/zec";

    public ZecClient(Credential credential, Config config) {
        super(credential, config,
            config.getEndpoint() != null ? config.getEndpoint() : ENDPOINT,
            VERSION, PATH);
    }

    public ZecClient(TokenCredential credential, Config config) {
        super(credential, config,
            config.getEndpoint() != null ? config.getEndpoint() : ENDPOINT,
            VERSION, PATH);
    }

        /**
         * 查询可用区信息。包括名称，所属的节点等。
         */
    public DescribeZonesResponse describeZones(DescribeZonesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeZones",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeZonesResponse());
    }

        /**
         * 查询节点信息。包括名称、所属的行政区划等。
         */
    public DescribeRegionsResponse describeRegions(DescribeRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeRegionsResponse());
    }

        /**
         * 查询可用区售卖的机型规格及价格信息。
         */
    public DescribeZoneInstanceConfigInfosResponse describeZoneInstanceConfigInfos(DescribeZoneInstanceConfigInfosRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeZoneInstanceConfigInfos",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeZoneInstanceConfigInfosResponse());
    }

        /**
         * 查询各节点VM库存容量级别信息。
         */
    public DescribeVmInventoryCapacityResponse describeVmInventoryCapacity(DescribeVmInventoryCapacityRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeVmInventoryCapacity",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeVmInventoryCapacityResponse());
    }

        /**
         * 查询创建实例时可选的时区列表。
         */
    public DescribeTimeZonesResponse describeTimeZones(DescribeTimeZonesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeTimeZones",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeTimeZonesResponse());
    }

        /**
         * 查询创建虚拟机实例的价格。
         */
    public InquiryPriceCreateInstanceResponse inquiryPriceCreateInstance(InquiryPriceCreateInstanceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceCreateInstance",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceCreateInstanceResponse());
    }

        /**
         * 创建一台或多台虚拟机实例。
         */
    public CreateZecInstancesResponse createZecInstances(CreateZecInstancesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateZecInstances",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateZecInstancesResponse());
    }

        /**
         * 查询一台或多台虚拟机实例的信息。用户可以根据实例ID、实例名称等条件来查询实例的详细信息。
         */
    public DescribeInstancesResponse describeInstances(DescribeInstancesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeInstances",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeInstancesResponse());
    }

        /**
         * 批量查询一个或多个弹性计算实例的当前运行状态，支持按实例ID列表和资源组筛选，支持分页查询。
         */
    public DescribeInstancesStatusResponse describeInstancesStatus(DescribeInstancesStatusRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeInstancesStatus",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeInstancesStatusResponse());
    }

        /**
         * 修改实例属性（名称）。
         */
    public ModifyInstancesAttributeResponse modifyInstancesAttribute(ModifyInstancesAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyInstancesAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyInstancesAttributeResponse());
    }

        /**
         * 启动一台或多台虚拟机实例。
         */
    public StartInstancesResponse startInstances(StartInstancesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "StartInstances",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new StartInstancesResponse());
    }

        /**
         * 关闭一台或多台虚拟机实例。
         */
    public StopInstancesResponse stopInstances(StopInstancesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "StopInstances",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new StopInstancesResponse());
    }

        /**
         * 重启虚拟机实例。
         */
    public RebootInstancesResponse rebootInstances(RebootInstancesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RebootInstances",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RebootInstancesResponse());
    }

        /**
         * 重置一台虚拟机实例密码。
         */
    public ResetInstancePasswordResponse resetInstancePassword(ResetInstancePasswordRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ResetInstancePassword",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ResetInstancePasswordResponse());
    }

        /**
         * 重装一台虚拟机实例操作系统。
         */
    public ResetInstanceResponse resetInstance(ResetInstanceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ResetInstance",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ResetInstanceResponse());
    }

        /**
         * 对一批弹性计算实例执行操作系统重装，可重新指定镜像、登录方式（密码或密钥对）、时区及实例名称。
         */
    public ResetInstancesResponse resetInstances(ResetInstancesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ResetInstances",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ResetInstancesResponse());
    }

        /**
         * 为指定弹性计算实例开启IP转发，开启后该实例可作为路由器或网关转发来自其他资源的网络流量。
         */
    public StartIpForwardResponse startIpForward(StartIpForwardRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "StartIpForward",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new StartIpForwardResponse());
    }

        /**
         * 为指定弹性计算实例关闭IP转发功能，关闭后该实例将不再转发非本机目的地的网络流量。
         */
    public StopIpForwardResponse stopIpForward(StopIpForwardRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "StopIpForward",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new StopIpForwardResponse());
    }

        /**
         * 为指定弹性计算实例开启QEMU Guest Agent（QGA）监控数据采集，开启后可通过监控接口获取实例内部性能指标数据。
         */
    public StartAgentMonitorResponse startAgentMonitor(StartAgentMonitorRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "StartAgentMonitor",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new StartAgentMonitorResponse());
    }

        /**
         * 为指定弹性计算实例关闭QEMU Guest Agent（QGA）监控数据采集功能，关闭后将无法通过监控接口获取实例内部性能数据。
         */
    public StopAgentMonitorResponse stopAgentMonitor(StopAgentMonitorRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "StopAgentMonitor",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new StopAgentMonitorResponse());
    }

        /**
         * 将指定弹性计算实例的规格变更为目标规格。
         */
    public ModifyInstanceTypeResponse modifyInstanceType(ModifyInstanceTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyInstanceType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyInstanceTypeResponse());
    }

        /**
         * 更改实例的网卡模式。
         */
    public ChangeNicNetworkTypeResponse changeNicNetworkType(ChangeNicNetworkTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ChangeNicNetworkType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ChangeNicNetworkTypeResponse());
    }

        /**
         * 销毁一台或多台虚拟机实例。
         */
    public ReleaseInstancesResponse releaseInstances(ReleaseInstancesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ReleaseInstances",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ReleaseInstancesResponse());
    }

        /**
         * 查询指定实例的VNC登录地址。
         */
    public DescribeVncUrlResponse describeVncUrl(DescribeVncUrlRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeVncUrl",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeVncUrlResponse());
    }

        /**
         * 查询一段时间的实例的监控指标数据。包括CPU、内存等相关指标数据。
         */
    public DescribeInstanceMonitorDataResponse describeInstanceMonitorData(DescribeInstanceMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeInstanceMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeInstanceMonitorDataResponse());
    }

        /**
         * 查询变更实例规格后的价格，同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceModifyInstanceTypeResponse inquiryPriceModifyInstanceType(InquiryPriceModifyInstanceTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceModifyInstanceType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceModifyInstanceTypeResponse());
    }

        /**
         * 查询可用区售卖的GPU规格信息。
         */
    public DescribeZoneGpuInstanceConfigInfosResponse describeZoneGpuInstanceConfigInfos(DescribeZoneGpuInstanceConfigInfosRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeZoneGpuInstanceConfigInfos",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeZoneGpuInstanceConfigInfosResponse());
    }

        /**
         * 查询可用区售卖的加速卡规格及价格信息。
         */
    public DescribeZoneAcceleratorConfigInfosResponse describeZoneAcceleratorConfigInfos(DescribeZoneAcceleratorConfigInfosRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeZoneAcceleratorConfigInfos",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeZoneAcceleratorConfigInfosResponse());
    }

        /**
         * 查询实例规格最多可绑定的网卡数量，以及每块网卡最多可分配的内网 IPv4 地址数量。
         */
    public DescribeInstanceTypeNetworkLimitsResponse describeInstanceTypeNetworkLimits(DescribeInstanceTypeNetworkLimitsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeInstanceTypeNetworkLimits",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeInstanceTypeNetworkLimitsResponse());
    }

        /**
         * 查询某节点支持的镜像列表。
         */
    public DescribeImagesResponse describeImages(DescribeImagesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeImages",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeImagesResponse());
    }

        /**
         * 用实例创建自定义镜像。
         */
    public CreateImageResponse createImage(CreateImageRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateImage",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateImageResponse());
    }

        /**
         * 查询当前账号下的自定义镜像列表。
         */
    public DescribeCustomImagesResponse describeCustomImages(DescribeCustomImagesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeCustomImages",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeCustomImagesResponse());
    }

        /**
         * 修改自定义镜像属性。
         */
    public ModifyImagesAttributesResponse modifyImagesAttributes(ModifyImagesAttributesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyImagesAttributes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyImagesAttributesResponse());
    }

        /**
         * 删除一个或多个镜像。
         */
    public DeleteImagesResponse deleteImages(DeleteImagesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteImages",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteImagesResponse());
    }

        /**
         * 将自定义镜像复制到指定区域列表。
         */
    public CopyImageResponse copyImage(CopyImageRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CopyImage",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CopyImageResponse());
    }

        /**
         * 删除镜像在指定区域的副本。
         */
    public DeleteImageCopyResponse deleteImageCopy(DeleteImageCopyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteImageCopy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteImageCopyResponse());
    }

        /**
         * 查询自定义镜像在各个目标区域的复制进度。
         */
    public DescribeImageCopyProgressResponse describeImageCopyProgress(DescribeImageCopyProgressRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeImageCopyProgress",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeImageCopyProgressResponse());
    }

        /**
         * 通过镜像文件下载链接导入自定义镜像，导入完成后自动分发到指定节点。
         */
    public ImportImageResponse importImage(ImportImageRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ImportImage",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ImportImageResponse());
    }

        /**
         * 查询支持售卖云硬盘的节点列表。
         */
    public DescribeDiskRegionsResponse describeDiskRegions(DescribeDiskRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeDiskRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeDiskRegionsResponse());
    }

        /**
         * 查询指定可用区支持售卖的云硬盘类型。
         */
    public DescribeDiskCategoryResponse describeDiskCategory(DescribeDiskCategoryRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeDiskCategory",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeDiskCategoryResponse());
    }

        /**
         * 创建一块或多块云硬盘的询价。
         */
    public InquiryPriceCreateDisksResponse inquiryPriceCreateDisks(InquiryPriceCreateDisksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceCreateDisks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceCreateDisksResponse());
    }

        /**
         * 查询云盘的列表信息。
         */
    public DescribeDisksResponse describeDisks(DescribeDisksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeDisks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeDisksResponse());
    }

        /**
         * 创建一个或多个云硬盘。
         */
    public CreateDisksResponse createDisks(CreateDisksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateDisks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateDisksResponse());
    }

        /**
         * 将一块或多块云硬盘挂载到指定实例上。
         */
    public AttachDisksResponse attachDisks(AttachDisksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AttachDisks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AttachDisksResponse());
    }

        /**
         * 将云硬盘从主机实例上卸载。
         */
    public DetachDisksResponse detachDisks(DetachDisksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DetachDisks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DetachDisksResponse());
    }

        /**
         * 修改一块或多块云硬盘属性。当前接口只支持修改名称。
         */
    public ModifyDisksAttributesResponse modifyDisksAttributes(ModifyDisksAttributesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyDisksAttributes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyDisksAttributesResponse());
    }

        /**
         * 将一个云硬盘扩容到指定大小。
         */
    public ResizeDiskResponse resizeDisk(ResizeDiskRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ResizeDisk",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ResizeDiskResponse());
    }

        /**
         * 释放一块云硬盘。
         */
    public ReleaseDiskResponse releaseDisk(ReleaseDiskRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ReleaseDisk",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ReleaseDiskResponse());
    }

        /**
         * 恢复处于回收状态的云硬盘，使其重新可用。仅可恢复保留期内的已删除云硬盘，超出保留期后资源将被彻底销毁。
         */
    public RenewDiskResponse renewDisk(RenewDiskRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RenewDisk",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RenewDiskResponse());
    }

        /**
         * 修改云硬盘所属的资源组。
         */
    public ModifyDisksResourceGroupResponse modifyDisksResourceGroup(ModifyDisksResourceGroupRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyDisksResourceGroup",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyDisksResourceGroupResponse());
    }

        /**
         * 查询一段时间的云硬盘的监控指标数据。
         */
    public DescribeDiskMonitorDataResponse describeDiskMonitorData(DescribeDiskMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeDiskMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeDiskMonitorDataResponse());
    }

        /**
         * 查询云硬盘扩容后的新价格。同时通过previousPrices返回扩容前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceResizeDiskResponse inquiryPriceResizeDisk(InquiryPriceResizeDiskRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceResizeDisk",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceResizeDiskResponse());
    }

        /**
         * 查询指定可用区可售的本地盘规格。本地盘只能在创建实例时购买，按固定容量档位售卖。
         */
    public DescribeLocalDiskSpecsResponse describeLocalDiskSpecs(DescribeLocalDiskSpecsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeLocalDiskSpecs",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeLocalDiskSpecsResponse());
    }

        /**
         * 查询快照的详细信息。
         */
    public DescribeSnapshotsResponse describeSnapshots(DescribeSnapshotsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeSnapshots",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeSnapshotsResponse());
    }

        /**
         * 对指定云盘创建快照。
         */
    public CreateSnapshotResponse createSnapshot(CreateSnapshotRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateSnapshot",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateSnapshotResponse());
    }

        /**
         * 修改指定快照的属性。
         */
    public ModifySnapshotsAttributeResponse modifySnapshotsAttribute(ModifySnapshotsAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifySnapshotsAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifySnapshotsAttributeResponse());
    }

        /**
         * 将快照回滚到其所属的云硬盘。
         */
    public ApplySnapshotResponse applySnapshot(ApplySnapshotRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ApplySnapshot",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ApplySnapshotResponse());
    }

        /**
         * 删除指定快照集合。
         */
    public DeleteSnapshotsResponse deleteSnapshots(DeleteSnapshotsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteSnapshots",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteSnapshotsResponse());
    }

        /**
         * 创建一个自动快照策略。
         */
    public CreateAutoSnapshotPolicyResponse createAutoSnapshotPolicy(CreateAutoSnapshotPolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateAutoSnapshotPolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateAutoSnapshotPolicyResponse());
    }

        /**
         * 查询自动快照策略的列表数据。
         */
    public DescribeAutoSnapshotPoliciesResponse describeAutoSnapshotPolicies(DescribeAutoSnapshotPoliciesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeAutoSnapshotPolicies",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeAutoSnapshotPoliciesResponse());
    }

        /**
         * 将一块或多块云硬盘添加到指定的自动快照策略。
         */
    public ApplyAutoSnapshotPolicyResponse applyAutoSnapshotPolicy(ApplyAutoSnapshotPolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ApplyAutoSnapshotPolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ApplyAutoSnapshotPolicyResponse());
    }

        /**
         * 将一块或多块云硬盘从指定的自动快照策略中移除。
         */
    public CancelAutoSnapshotPolicyResponse cancelAutoSnapshotPolicy(CancelAutoSnapshotPolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CancelAutoSnapshotPolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CancelAutoSnapshotPolicyResponse());
    }

        /**
         * 修改自动快照策略的基本信息。
         */
    public ModifyAutoSnapshotPolicyResponse modifyAutoSnapshotPolicy(ModifyAutoSnapshotPolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyAutoSnapshotPolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyAutoSnapshotPolicyResponse());
    }

        /**
         * 删除指定的自动快照策略。
         */
    public DeleteAutoSnapshotPoliciesResponse deleteAutoSnapshotPolicies(DeleteAutoSnapshotPoliciesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteAutoSnapshotPolicies",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteAutoSnapshotPoliciesResponse());
    }

        /**
         * 查询支持创建网卡的节点列表。
         */
    public DescribeNetworkInterfaceRegionsResponse describeNetworkInterfaceRegions(DescribeNetworkInterfaceRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNetworkInterfaceRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNetworkInterfaceRegionsResponse());
    }

        /**
         * 查询一个或多个指定网卡的信息。用户可以根据网卡ID、网卡名称等信息搜索。
         */
    public DescribeNetworkInterfacesResponse describeNetworkInterfaces(DescribeNetworkInterfacesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNetworkInterfaces",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNetworkInterfacesResponse());
    }

        /**
         * 修改一张网卡的属性。
         */
    public ModifyNetworkInterfaceAttributeResponse modifyNetworkInterfaceAttribute(ModifyNetworkInterfaceAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyNetworkInterfaceAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyNetworkInterfaceAttributeResponse());
    }

        /**
         * 修改网卡的属性，目前只支持修改网卡的名称。
         */
    public ModifyNetworkInterfacesAttributeResponse modifyNetworkInterfacesAttribute(ModifyNetworkInterfacesAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyNetworkInterfacesAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyNetworkInterfacesAttributeResponse());
    }

        /**
         * 创建一张辅助网卡。
         */
    public CreateNetworkInterfaceResponse createNetworkInterface(CreateNetworkInterfaceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateNetworkInterface",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateNetworkInterfaceResponse());
    }

        /**
         * 删除一张辅助网卡。
         */
    public DeleteNetworkInterfaceResponse deleteNetworkInterface(DeleteNetworkInterfaceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteNetworkInterface",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteNetworkInterfaceResponse());
    }

        /**
         * 将一张网卡绑定到指定实例上。
         */
    public AttachNetworkInterfaceResponse attachNetworkInterface(AttachNetworkInterfaceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AttachNetworkInterface",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AttachNetworkInterfaceResponse());
    }

        /**
         * 将一张网卡从实例上解绑。
         */
    public DetachNetworkInterfaceResponse detachNetworkInterface(DetachNetworkInterfaceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DetachNetworkInterface",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DetachNetworkInterfaceResponse());
    }

        /**
         * 为指定网卡分配一个内网IPv4地址。
         */
    public AssignNetworkInterfaceIpv4Response assignNetworkInterfaceIpv4(AssignNetworkInterfaceIpv4Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssignNetworkInterfaceIpv4",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssignNetworkInterfaceIpv4Response());
    }

        /**
         * 将一张网卡额外添加内网IPv4地址。
         */
    public BatchAssignNetworkInterfaceIpv4Response batchAssignNetworkInterfaceIpv4(BatchAssignNetworkInterfaceIpv4Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "BatchAssignNetworkInterfaceIpv4",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new BatchAssignNetworkInterfaceIpv4Response());
    }

        /**
         * 将网卡上的内网IPv4地址解绑。
         */
    public UnassignNetworkInterfaceIpv4Response unassignNetworkInterfaceIpv4(UnassignNetworkInterfaceIpv4Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassignNetworkInterfaceIpv4",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassignNetworkInterfaceIpv4Response());
    }

        /**
         * 查询一段时间内的网卡监控指标数据。包含带宽、包量、丢包、错误包等指标。
         */
    public DescribeNetworkInterfaceMonitorDataResponse describeNetworkInterfaceMonitorData(DescribeNetworkInterfaceMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNetworkInterfaceMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNetworkInterfaceMonitorDataResponse());
    }

        /**
         * 变更网卡当前的主内网IPv4地址。
         */
    public ReplaceNetworkInterfacePrimaryIpv4Response replaceNetworkInterfacePrimaryIpv4(ReplaceNetworkInterfacePrimaryIpv4Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ReplaceNetworkInterfacePrimaryIpv4",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ReplaceNetworkInterfacePrimaryIpv4Response());
    }

        /**
         * 授权其他账号把一张网卡绑定到它自己的实例上。
         */
    public CreateNetworkInterfacePermissionResponse createNetworkInterfacePermission(CreateNetworkInterfacePermissionRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateNetworkInterfacePermission",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateNetworkInterfacePermissionResponse());
    }

        /**
         * 查询网卡授权给其他账号的记录。
         */
    public DescribeNetworkInterfacePermissionsResponse describeNetworkInterfacePermissions(DescribeNetworkInterfacePermissionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNetworkInterfacePermissions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNetworkInterfacePermissionsResponse());
    }

        /**
         * 删除一条网卡授权。
         */
    public DeleteNetworkInterfacePermissionResponse deleteNetworkInterfacePermission(DeleteNetworkInterfacePermissionRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteNetworkInterfacePermission",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteNetworkInterfacePermissionResponse());
    }

        /**
         * 查询账户下的公网IP池信息，支持按IP池ID、地域或名称进行筛选，支持分页查询。
         */
    public DescribePoolsResponse describePools(DescribePoolsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribePools",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribePoolsResponse());
    }

        /**
         * 查询支持售卖CIDR的节点信息。
         */
    public DescribeCidrRegionsResponse describeCidrRegions(DescribeCidrRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeCidrRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeCidrRegionsResponse());
    }

        /**
         * 查询创建IPv4 CIDR地址块的价格。
         */
    public DescribeCidrPriceResponse describeCidrPrice(DescribeCidrPriceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeCidrPrice",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeCidrPriceResponse());
    }

        /**
         * 查询一个或多个IPv4 CIDR地址块的详细信息。
         */
    public DescribeCidrsResponse describeCidrs(DescribeCidrsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeCidrs",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeCidrsResponse());
    }

        /**
         * 创建IPv4 CIDR地址段。
         */
    public CreateCidrResponse createCidr(CreateCidrRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateCidr",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateCidrResponse());
    }

        /**
         * 修改IPv4 CIDR地址段的属性。目前只能修改名称。
         */
    public ModifyCidrAttributeResponse modifyCidrAttribute(ModifyCidrAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyCidrAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyCidrAttributeResponse());
    }

        /**
         * 删除IPv4 CIDR地址段。
         */
    public DeleteCidrResponse deleteCidr(DeleteCidrRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteCidr",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteCidrResponse());
    }

        /**
         * 删除一个或多个IPv4 CIDR地址块。
         */
    public DeleteCidrsResponse deleteCidrs(DeleteCidrsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteCidrs",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteCidrsResponse());
    }

        /**
         * 恢复处于回收状态的IPv6 CIDR地址段，使其重新可用。
         */
    public RenewIpv6CidrResponse renewIpv6Cidr(RenewIpv6CidrRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RenewIpv6Cidr",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RenewIpv6CidrResponse());
    }

        /**
         * 查询账户下的IPv6 CIDR地址块信息，支持按CIDR ID、地域、名称、地址段筛选，支持标签过滤和分页查询。
         */
    public DescribeIpv6CidrsResponse describeIpv6Cidrs(DescribeIpv6CidrsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeIpv6Cidrs",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeIpv6CidrsResponse());
    }

        /**
         * 删除指定的IPv6 CIDR地址块。
         */
    public DeleteIpv6CidrResponse deleteIpv6Cidr(DeleteIpv6CidrRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteIpv6Cidr",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteIpv6CidrResponse());
    }

        /**
         * 恢复处于回收状态的IPv4 CIDR地址段，使其重新可用。
         */
    public RenewCidrResponse renewCidr(RenewCidrRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RenewCidr",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RenewCidrResponse());
    }

        /**
         * 提交自带IP段（BYOIP）创建CIDR。返回RPKI校验失败列表。
         */
    public CreateByoipResponse createByoip(CreateByoipRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateByoip",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateByoipResponse());
    }

        /**
         * 返回支持售卖BYOIP的区域及对应网段、网络类型等信息。
         */
    public DescribeByoipRegionsResponse describeByoipRegions(DescribeByoipRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeByoipRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeByoipRegionsResponse());
    }

        /**
         * 根据宣告IP段、区域、线路类型等查询BYOIP价格。
         */
    public DescribeByoipPriceResponse describeByoipPrice(DescribeByoipPriceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeByoipPrice",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeByoipPriceResponse());
    }

        /**
         * 查询指定掩码和数量的IPv6 CIDR地址块价格。
         */
    public DescribeIpv6CidrPriceResponse describeIpv6CidrPrice(DescribeIpv6CidrPriceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeIpv6CidrPrice",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeIpv6CidrPriceResponse());
    }

        /**
         * 修改IPv6 CIDR地址段的属性。 目前只能修改名称。
         */
    public ModifyIpv6CidrAttributeResponse modifyIpv6CidrAttribute(ModifyIpv6CidrAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyIpv6CidrAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyIpv6CidrAttributeResponse());
    }

        /**
         * 购买指定掩码和数量的IPv6 CIDR地址段。
         */
    public CreateIpv6CidrResponse createIpv6Cidr(CreateIpv6CidrRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateIpv6Cidr",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateIpv6CidrResponse());
    }

        /**
         * 查询指定节点当前可售的IPv6 CIDR掩码档位、库存与单价。
         */
    public DescribeIpv6CidrNetmasksResponse describeIpv6CidrNetmasks(DescribeIpv6CidrNetmasksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeIpv6CidrNetmasks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeIpv6CidrNetmasksResponse());
    }

        /**
         * 查询支持售卖IPv6 CIDR地址块的节点信息。
         */
    public DescribeIpv6CidrRegionsResponse describeIpv6CidrRegions(DescribeIpv6CidrRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeIpv6CidrRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeIpv6CidrRegionsResponse());
    }

        /**
         * 查询各区域各线路的BYOIP支持状态，包括已支持、计划支持和暂不支持。
         */
    public DescribeByoipRegionAvailabilityResponse describeByoipRegionAvailability(DescribeByoipRegionAvailabilityRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeByoipRegionAvailability",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeByoipRegionAvailabilityResponse());
    }

        /**
         * 撤销BYOIP IPv4 CIDR地址块在所在地域的宣告。
         */
    public WithdrawCidrAdvertisementResponse withdrawCidrAdvertisement(WithdrawCidrAdvertisementRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "WithdrawCidrAdvertisement",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new WithdrawCidrAdvertisementResponse());
    }

        /**
         * 恢复BYOIP IPv4 CIDR地址块在所在地域的宣告。
         */
    public ResumeCidrAdvertisementResponse resumeCidrAdvertisement(ResumeCidrAdvertisementRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ResumeCidrAdvertisement",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ResumeCidrAdvertisementResponse());
    }

        /**
         * 撤销BYOIP IPv6 CIDR地址块在所在地域的宣告。
         */
    public WithdrawIpv6CidrAdvertisementResponse withdrawIpv6CidrAdvertisement(WithdrawIpv6CidrAdvertisementRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "WithdrawIpv6CidrAdvertisement",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new WithdrawIpv6CidrAdvertisementResponse());
    }

        /**
         * 恢复BYOIP IPv6 CIDR地址块在所在地域的宣告。
         */
    public ResumeIpv6CidrAdvertisementResponse resumeIpv6CidrAdvertisement(ResumeIpv6CidrAdvertisementRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ResumeIpv6CidrAdvertisement",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ResumeIpv6CidrAdvertisementResponse());
    }

        /**
         * 查询EIP支持的IP线路类型列表，可按节点过滤。
         */
    public DescribeEipNetworkLineTypesResponse describeEipNetworkLineTypes(DescribeEipNetworkLineTypesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipNetworkLineTypes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipNetworkLineTypesResponse());
    }

        /**
         * 查询支持售卖EIP的区域信息。
         */
    public DescribeEipRegionsResponse describeEipRegions(DescribeEipRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipRegionsResponse());
    }

        /**
         * 查询EIP支持的网络计费模式。
         */
    public DescribeEipInternetChargeTypesResponse describeEipInternetChargeTypes(DescribeEipInternetChargeTypesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipInternetChargeTypes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipInternetChargeTypesResponse());
    }

        /**
         * 查询EIP支持的远程指向的节点信息。
         */
    public DescribeEipRemoteRegionsResponse describeEipRemoteRegions(DescribeEipRemoteRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipRemoteRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipRemoteRegionsResponse());
    }

        /**
         * 查询创建弹性公网IP的价格。
         */
    public DescribeEipPriceResponse describeEipPrice(DescribeEipPriceRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipPrice",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipPriceResponse());
    }

        /**
         * 指定条件查询已创建的弹性IPv4的信息。用户可以根据ID、名称等信息来搜索。
         */
    public DescribeEipsResponse describeEips(DescribeEipsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEips",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipsResponse());
    }

        /**
         * 创建弹性公网IP。
         */
    public CreateEipsResponse createEips(CreateEipsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateEips",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateEipsResponse());
    }

        /**
         * 修改弹性公网IP属性。目前该接口支持修改名称。
         */
    public ModifyEipAttributeResponse modifyEipAttribute(ModifyEipAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyEipAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyEipAttributeResponse());
    }

        /**
         * 查询可与指定弹性公网IP（EIP）进行绑定的弹性网卡（vNIC）及其内网IPv4地址列表。
         */
    public AvailableLanIpResponse availableLanIp(AvailableLanIpRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AvailableLanIp",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AvailableLanIpResponse());
    }

        /**
         * 批量将弹性公网IP（EIP）绑定到同地域的云产品实例上。
         */
    public AssociateEipAddressResponse associateEipAddress(AssociateEipAddressRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssociateEipAddress",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssociateEipAddressResponse());
    }

        /**
         * 将弹性公网IP（EIP）从绑定的云产品上解绑。
         */
    public UnassociateEipAddressResponse unassociateEipAddress(UnassociateEipAddressRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassociateEipAddress",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassociateEipAddressResponse());
    }

        /**
         * 替换一个或者多个弹性公网IP地址。
         */
    public ReplaceEipAddressResponse replaceEipAddress(ReplaceEipAddressRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ReplaceEipAddress",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ReplaceEipAddressResponse());
    }

        /**
         * 变更弹性公网IP的网络计费模式。
         */
    public ChangeEipInternetChargeTypeResponse changeEipInternetChargeType(ChangeEipInternetChargeTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ChangeEipInternetChargeType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ChangeEipInternetChargeTypeResponse());
    }

        /**
         * 调整弹性公网IP的带宽限速。
         */
    public ModifyEipBandwidthResponse modifyEipBandwidth(ModifyEipBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyEipBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyEipBandwidthResponse());
    }

        /**
         * 弹性公网IP（EIP）更换绑定模式。
         */
    public ChangeEipBindTypeResponse changeEipBindType(ChangeEipBindTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ChangeEipBindType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ChangeEipBindTypeResponse());
    }

        /**
         * 弹性公网IP（EIP）探测配置。
         */
    public ConfigEipProbeResponse configEipProbe(ConfigEipProbeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ConfigEipProbe",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ConfigEipProbeResponse());
    }

        /**
         * 将绑定在网卡上的指定弹性公网IP设置为该网卡的出口IP。
         */
    public ConfigEipEgressIpResponse configEipEgressIp(ConfigEipEgressIpRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ConfigEipEgressIp",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ConfigEipEgressIpResponse());
    }

        /**
         * 删除指定的弹性公网IP。
         */
    public DeleteEipResponse deleteEip(DeleteEipRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteEip",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteEipResponse());
    }

        /**
         * 恢复处于回收状态的弹性公网IP，使其重新可用。
         */
    public RenewEipResponse renewEip(RenewEipRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RenewEip",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RenewEipResponse());
    }

        /**
         * 查询指定弹性公网IP在指定时间段内的流量监控数据，支持按统计粒度（step）聚合，可按出口公网IP过滤。
         */
    public DescribeEipTrafficResponse describeEipTraffic(DescribeEipTrafficRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipTraffic",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipTrafficResponse());
    }

        /**
         * 查询一段时间的弹性公网IP监控指标数据。
         */
    public DescribeEipMonitorDataResponse describeEipMonitorData(DescribeEipMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipMonitorDataResponse());
    }

        /**
         * 修改指定弹性公网IP的带宽限速模式。
         */
    public ModifyEipBandwidthLimitModeResponse modifyEipBandwidthLimitMode(ModifyEipBandwidthLimitModeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyEipBandwidthLimitMode",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyEipBandwidthLimitModeResponse());
    }

        /**
         * 查询调整EIP带宽后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceModifyEipBandwidthResponse inquiryPriceModifyEipBandwidth(InquiryPriceModifyEipBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceModifyEipBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceModifyEipBandwidthResponse());
    }

        /**
         * 查询调整EIP流量包后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceModifyEipFlowPackageResponse inquiryPriceModifyEipFlowPackage(InquiryPriceModifyEipFlowPackageRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceModifyEipFlowPackage",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceModifyEipFlowPackageResponse());
    }

        /**
         * 查询变更EIP网络计费模式后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceChangeEipInternetChargeTypeResponse inquiryPriceChangeEipInternetChargeType(InquiryPriceChangeEipInternetChargeTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceChangeEipInternetChargeType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceChangeEipInternetChargeTypeResponse());
    }

        /**
         * 调整弹性公网IP流量包。
         */
    public ModifyEipTrafficPackageResponse modifyEipTrafficPackage(ModifyEipTrafficPackageRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyEipTrafficPackage",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyEipTrafficPackageResponse());
    }

        /**
         * 修改弹性公网IP（EIP）的自定义封堵阈值。
         */
    public ModifyEipBlockThresholdResponse modifyEipBlockThreshold(ModifyEipBlockThresholdRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyEipBlockThreshold",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyEipBlockThresholdResponse());
    }

        /**
         * 查询一段时间的弹性公网IP并发连接数（Concurrent Connections）监控数据；也可传实例ID，查询其名下所有EIP的聚合数据。
         */
    public DescribeEipConcurrentConnsMonitorDataResponse describeEipConcurrentConnsMonitorData(DescribeEipConcurrentConnsMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipConcurrentConnsMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipConcurrentConnsMonitorDataResponse());
    }

        /**
         * 查询一段时间的弹性公网IP每秒新建连接数（CPS，All/In/Out）监控数据；也可传实例ID，查询其名下所有EIP的聚合数据。
         */
    public DescribeEipNewConnsMonitorDataResponse describeEipNewConnsMonitorData(DescribeEipNewConnsMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeEipNewConnsMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeEipNewConnsMonitorDataResponse());
    }

        /**
         * 批量修改多个弹性公网IP（EIP）的自定义封堵阈值，所有EIP使用同一组阈值。
         */
    public ModifyEipsBlockThresholdResponse modifyEipsBlockThreshold(ModifyEipsBlockThresholdRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyEipsBlockThreshold",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyEipsBlockThresholdResponse());
    }

        /**
         * 查询路由列表。用户可以根据ID、名称等信息来搜索Route信息。路由列表包括系统生成的以及用户创建的路由。
         */
    public DescribeRoutesResponse describeRoutes(DescribeRoutesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeRoutes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeRoutesResponse());
    }

        /**
         * 创建一个自定义路由。
         */
    public CreateRouteResponse createRoute(CreateRouteRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateRoute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateRouteResponse());
    }

        /**
         * 修改路由的基本信息，目前只允许修改路由的名称。
         */
    public ModifyRouteAttributeResponse modifyRouteAttribute(ModifyRouteAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyRouteAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyRouteAttributeResponse());
    }

        /**
         * 删除一条自定义路由。
         */
    public DeleteRouteResponse deleteRoute(DeleteRouteRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteRoute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteRouteResponse());
    }

        /**
         * 查询支持售卖VPC跨区域带宽的区域信息。
         */
    public DescribeCrossRegionBandwidthRegionsResponse describeCrossRegionBandwidthRegions(DescribeCrossRegionBandwidthRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeCrossRegionBandwidthRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeCrossRegionBandwidthRegionsResponse());
    }

        /**
         * 查询创建VPC跨区域带宽的价格。
         */
    public InquiryPriceCreateCrossRegionBandwidthResponse inquiryPriceCreateCrossRegionBandwidth(InquiryPriceCreateCrossRegionBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceCreateCrossRegionBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceCreateCrossRegionBandwidthResponse());
    }

        /**
         * 创建VPC跨区域带宽。
         */
    public CreateCrossRegionBandwidthResponse createCrossRegionBandwidth(CreateCrossRegionBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateCrossRegionBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateCrossRegionBandwidthResponse());
    }

        /**
         * 查询VPC跨区域带宽列表。
         */
    public DescribeCrossRegionBandwidthResponse describeCrossRegionBandwidth(DescribeCrossRegionBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeCrossRegionBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeCrossRegionBandwidthResponse());
    }

        /**
         * 查询调整VPC跨区域带宽后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceModifyCrossRegionBandwidthResponse inquiryPriceModifyCrossRegionBandwidth(InquiryPriceModifyCrossRegionBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceModifyCrossRegionBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceModifyCrossRegionBandwidthResponse());
    }

        /**
         * 修改VPC跨区域带宽属性（名称）。
         */
    public ModifyCrossRegionBandwidthAttributeResponse modifyCrossRegionBandwidthAttribute(ModifyCrossRegionBandwidthAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyCrossRegionBandwidthAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyCrossRegionBandwidthAttributeResponse());
    }

        /**
         * 调整VPC跨区域带宽。
         */
    public ModifyCrossRegionBandwidthResponse modifyCrossRegionBandwidth(ModifyCrossRegionBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyCrossRegionBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyCrossRegionBandwidthResponse());
    }

        /**
         * 删除VPC跨区域带宽。
         */
    public DeleteCrossRegionBandwidthResponse deleteCrossRegionBandwidth(DeleteCrossRegionBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteCrossRegionBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteCrossRegionBandwidthResponse());
    }

        /**
         * 恢复VPC跨区域带宽。
         */
    public RenewCrossRegionBandwidthResponse renewCrossRegionBandwidth(RenewCrossRegionBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RenewCrossRegionBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RenewCrossRegionBandwidthResponse());
    }

        /**
         * 查询VPC跨区域带宽监控指标数据。
         */
    public DescribeCrossRegionBandwidthMonitorDataResponse describeCrossRegionBandwidthMonitorData(DescribeCrossRegionBandwidthMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeCrossRegionBandwidthMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeCrossRegionBandwidthMonitorDataResponse());
    }

        /**
         * 查询已创建的DHCP选项集列表。
         */
    public DescribeDhcpOptionsSetsResponse describeDhcpOptionsSets(DescribeDhcpOptionsSetsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeDhcpOptionsSets",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeDhcpOptionsSetsResponse());
    }

        /**
         * 创建DHCP选项集。
         */
    public CreateDhcpOptionsSetResponse createDhcpOptionsSet(CreateDhcpOptionsSetRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateDhcpOptionsSet",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateDhcpOptionsSetResponse());
    }

        /**
         * 修改DHCP选项集配置信息。
         */
    public ModifyDhcpOptionsSetAttributesResponse modifyDhcpOptionsSetAttributes(ModifyDhcpOptionsSetAttributesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyDhcpOptionsSetAttributes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyDhcpOptionsSetAttributesResponse());
    }

        /**
         * 将DHCP选项集关联到一个或多个子网。
         */
    public AttachDhcpOptionsSetToSubnetResponse attachDhcpOptionsSetToSubnet(AttachDhcpOptionsSetToSubnetRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AttachDhcpOptionsSetToSubnet",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AttachDhcpOptionsSetToSubnetResponse());
    }

        /**
         * 将DHCP选项集与一个或多个子网取消关联。
         */
    public DetachDhcpOptionsSetFromSubnetResponse detachDhcpOptionsSetFromSubnet(DetachDhcpOptionsSetFromSubnetRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DetachDhcpOptionsSetFromSubnet",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DetachDhcpOptionsSetFromSubnetResponse());
    }

        /**
         * 删除DHCP选项集。
         */
    public DeleteDhcpOptionsSetResponse deleteDhcpOptionsSet(DeleteDhcpOptionsSetRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteDhcpOptionsSet",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteDhcpOptionsSetResponse());
    }

        /**
         * 在某节点为VPC创建一个边界网关。
         */
    public CreateBorderGatewayResponse createBorderGateway(CreateBorderGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateBorderGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateBorderGatewayResponse());
    }

        /**
         * 查询边界网关列表。
         */
    public DescribeBorderGatewaysResponse describeBorderGateways(DescribeBorderGatewaysRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeBorderGateways",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeBorderGatewaysResponse());
    }

        /**
         * 修改边界网关的ASN。
         */
    public ModifyBorderGatewayAsnResponse modifyBorderGatewayAsn(ModifyBorderGatewayAsnRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyBorderGatewayAsn",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyBorderGatewayAsnResponse());
    }

        /**
         * 修改边界网关的属性，包括名称，路由级别，子网宣告控制等。
         */
    public ModifyBorderGatewaysAttributeResponse modifyBorderGatewaysAttribute(ModifyBorderGatewaysAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyBorderGatewaysAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyBorderGatewaysAttributeResponse());
    }

        /**
         * 查询可绑定边界网关的NAT网关列表。
         */
    public DescribeAvailableNatsResponse describeAvailableNats(DescribeAvailableNatsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeAvailableNats",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeAvailableNatsResponse());
    }

        /**
         * 将NAT网关绑定到指定边界网关。
         */
    public AssignBorderGatewayResponse assignBorderGateway(AssignBorderGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssignBorderGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssignBorderGatewayResponse());
    }

        /**
         * 解除指定边界网关（ZBG）与NAT网关的绑定关系，解绑后边界网关将不再为该NAT网关广播路由。
         */
    public UnassignBorderGatewayResponse unassignBorderGateway(UnassignBorderGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassignBorderGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassignBorderGatewayResponse());
    }

        /**
         * 将自定义路由绑定到指定边界网关，即把该路由发布到边界网关。
         */
    public AssignBorderGatewayRouteResponse assignBorderGatewayRoute(AssignBorderGatewayRouteRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssignBorderGatewayRoute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssignBorderGatewayRouteResponse());
    }

        /**
         * 从边界网关的路由宣告中移除指定的自定义路由。
         */
    public UnassignBorderGatewayRouteResponse unassignBorderGatewayRoute(UnassignBorderGatewayRouteRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassignBorderGatewayRoute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassignBorderGatewayRouteResponse());
    }

        /**
         * 删除一个指定的边界网关。
         */
    public DeleteBorderGatewayResponse deleteBorderGateway(DeleteBorderGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteBorderGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteBorderGatewayResponse());
    }

        /**
         * 查询当前账号下边界网关可支持互联的节点与数据中心信息。边界网关可绑定CloudRouter以实现VPC的L3互联，本接口返回支持此功能的节点列表，可按节点ID或数据中心进行过滤。
         */
    public DescribeInterconnectBorderGatewayRegionsResponse describeInterconnectBorderGatewayRegions(DescribeInterconnectBorderGatewayRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeInterconnectBorderGatewayRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeInterconnectBorderGatewayRegionsResponse());
    }

        /**
         * 修改边界网关的互联IP网段。
         */
    public ModifyBorderGatewayInterconnectCidrResponse modifyBorderGatewayInterconnectCidr(ModifyBorderGatewayInterconnectCidrRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyBorderGatewayInterconnectCidr",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyBorderGatewayInterconnectCidrResponse());
    }

        /**
         * 查询满足条件的非托管出口IP列表，返回IP基础信息及带宽限速模式。
         */
    public DescribeUnmanagedEgressIpsResponse describeUnmanagedEgressIps(DescribeUnmanagedEgressIpsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeUnmanagedEgressIps",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeUnmanagedEgressIpsResponse());
    }

        /**
         * 修改指定非托管出口IP的带宽限速模式。
         */
    public ModifyUnmanagedEgressIpBandwidthLimitModeResponse modifyUnmanagedEgressIpBandwidthLimitMode(ModifyUnmanagedEgressIpBandwidthLimitModeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyUnmanagedEgressIpBandwidthLimitMode",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyUnmanagedEgressIpBandwidthLimitModeResponse());
    }

        /**
         * 查询调整非托管出口IP带宽后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceModifyUnmanagedEgressIpBandwidthResponse inquiryPriceModifyUnmanagedEgressIpBandwidth(InquiryPriceModifyUnmanagedEgressIpBandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceModifyUnmanagedEgressIpBandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceModifyUnmanagedEgressIpBandwidthResponse());
    }

        /**
         * 查询变更非托管出口IP网络计费模式后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceChangeUnmanagedEgressIpInternetChargeTypeResponse inquiryPriceChangeUnmanagedEgressIpInternetChargeType(InquiryPriceChangeUnmanagedEgressIpInternetChargeTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceChangeUnmanagedEgressIpInternetChargeType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceChangeUnmanagedEgressIpInternetChargeTypeResponse());
    }

        /**
         * 查询一个或多个QoS策略组的详细信息。
         */
    public DescribeQosPolicyGroupsResponse describeQosPolicyGroups(DescribeQosPolicyGroupsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeQosPolicyGroups",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeQosPolicyGroupsResponse());
    }

        /**
         * 创建一个QoS策略组，将EIP、IPv6或UNMANAGED出口IP纳入同一策略组实施共享带宽限速。
         */
    public CreateQosPolicyGroupResponse createQosPolicyGroup(CreateQosPolicyGroupRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateQosPolicyGroup",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateQosPolicyGroupResponse());
    }

        /**
         * 修改QoS策略组的名称或带宽限制。
         */
    public ModifyQosPolicyGroupResponse modifyQosPolicyGroup(ModifyQosPolicyGroupRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyQosPolicyGroup",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyQosPolicyGroupResponse());
    }

        /**
         * 向QoS策略组中添加EIP、IPv6或UNMANAGED出口IP。
         */
    public AddQosPolicyGroupMembersResponse addQosPolicyGroupMembers(AddQosPolicyGroupMembersRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AddQosPolicyGroupMembers",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AddQosPolicyGroupMembersResponse());
    }

        /**
         * 从QoS策略组中移除成员。
         */
    public RemoveQosPolicyGroupMembersResponse removeQosPolicyGroupMembers(RemoveQosPolicyGroupMembersRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RemoveQosPolicyGroupMembers",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RemoveQosPolicyGroupMembersResponse());
    }

        /**
         * 删除一个QoS策略组。删除前需确保策略组内无成员。
         */
    public DeleteQosPolicyGroupResponse deleteQosPolicyGroup(DeleteQosPolicyGroupRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteQosPolicyGroup",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteQosPolicyGroupResponse());
    }

        /**
         * 查询QoS策略组的聚合流量监控数据。
         */
    public DescribeQosPolicyGroupTrafficResponse describeQosPolicyGroupTraffic(DescribeQosPolicyGroupTrafficRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeQosPolicyGroupTraffic",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeQosPolicyGroupTrafficResponse());
    }

        /**
         * 查询私有网络（VPC）列表，用户可以根据VPC ID、VPC名称等信息筛选。
         */
    public DescribeVpcsResponse describeVpcs(DescribeVpcsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeVpcs",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeVpcsResponse());
    }

        /**
         * 创建全球VPC。
         */
    public CreateVpcResponse createVpc(CreateVpcRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateVpc",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateVpcResponse());
    }

        /**
         * 修改私有网络（VPC）的相关属性。
         */
    public ModifyVpcAttributeResponse modifyVpcAttribute(ModifyVpcAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyVpcAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyVpcAttributeResponse());
    }

        /**
         * 修改一个或多个VPC的属性。该接口只支持修改VPC的名称。
         */
    public ModifyVpcsAttributeResponse modifyVpcsAttribute(ModifyVpcsAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyVpcsAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyVpcsAttributeResponse());
    }

        /**
         * 删除指定的VPC。
         */
    public DeleteVpcResponse deleteVpc(DeleteVpcRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteVpc",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteVpcResponse());
    }

        /**
         * 查询支持创建子网的节点，以及各节点是否支持IPv6。
         */
    public DescribeSubnetRegionsResponse describeSubnetRegions(DescribeSubnetRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeSubnetRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeSubnetRegionsResponse());
    }

        /**
         * 查询子网列表信息。可以根据子网ID、名称等信息筛选子网。
         */
    public DescribeSubnetsResponse describeSubnets(DescribeSubnetsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeSubnets",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeSubnetsResponse());
    }

        /**
         * 创建子网。
         */
    public CreateSubnetResponse createSubnet(CreateSubnetRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateSubnet",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateSubnetResponse());
    }

        /**
         * 修改子网属性。包括名称，CIDR等。
         */
    public ModifySubnetAttributeResponse modifySubnetAttribute(ModifySubnetAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifySubnetAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifySubnetAttributeResponse());
    }

        /**
         * 批量修改子网的属性。
         */
    public ModifySubnetsAttributeResponse modifySubnetsAttribute(ModifySubnetsAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifySubnetsAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifySubnetsAttributeResponse());
    }

        /**
         * 修改指定子网的IP地址堆栈类型（IPv4 / IPv4_IPv6 / IPv6）。变更为双栈或纯IPv6时须配置IPv6类型及对应的CIDR地址块。
         */
    public ModifySubnetStackTypeResponse modifySubnetStackType(ModifySubnetStackTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifySubnetStackType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifySubnetStackTypeResponse());
    }

        /**
         * 删除一个子网。
         */
    public DeleteSubnetResponse deleteSubnet(DeleteSubnetRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteSubnet",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteSubnetResponse());
    }

        /**
         * 在同一个VPC下批量创建多个子网。
         */
    public CreateSubnetsResponse createSubnets(CreateSubnetsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateSubnets",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateSubnetsResponse());
    }

        /**
         * 删除一个或多个子网。
         */
    public DeleteSubnetsResponse deleteSubnets(DeleteSubnetsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteSubnets",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteSubnetsResponse());
    }

        /**
         * 为指定VPC添加一个附属IPv4网段。
         */
    public AssociateVpcCidrBlockResponse associateVpcCidrBlock(AssociateVpcCidrBlockRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssociateVpcCidrBlock",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssociateVpcCidrBlockResponse());
    }

        /**
         * 移除指定VPC的一个附属IPv4网段。
         */
    public UnassociateVpcCidrBlockResponse unassociateVpcCidrBlock(UnassociateVpcCidrBlockRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassociateVpcCidrBlock",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassociateVpcCidrBlockResponse());
    }

        /**
         * 为公网IPv6子网添加一个或多个IPv6网段。
         */
    public AssociateSubnetIpv6CidrBlocksResponse associateSubnetIpv6CidrBlocks(AssociateSubnetIpv6CidrBlocksRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssociateSubnetIpv6CidrBlocks",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssociateSubnetIpv6CidrBlocksResponse());
    }

        /**
         * 释放子网的一个IPv6网段。
         */
    public UnassociateSubnetIpv6CidrBlockResponse unassociateSubnetIpv6CidrBlock(UnassociateSubnetIpv6CidrBlockRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassociateSubnetIpv6CidrBlock",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassociateSubnetIpv6CidrBlockResponse());
    }

        /**
         * 查询支持售卖NAT网关的区域信息。
         */
    public DescribeNatGatewayRegionsResponse describeNatGatewayRegions(DescribeNatGatewayRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNatGatewayRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNatGatewayRegionsResponse());
    }

        /**
         * 查询可绑定NAT网关的边界网关列表。
         */
    public DescribeAvailableBorderGatewayResponse describeAvailableBorderGateway(DescribeAvailableBorderGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeAvailableBorderGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeAvailableBorderGatewayResponse());
    }

        /**
         * 查询创建NAT网关的价格。
         */
    public InquiryPriceCreateNatGatewayResponse inquiryPriceCreateNatGateway(InquiryPriceCreateNatGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceCreateNatGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceCreateNatGatewayResponse());
    }

        /**
         * 创建NAT网关。
         */
    public CreateNatGatewayResponse createNatGateway(CreateNatGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateNatGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateNatGatewayResponse());
    }

        /**
         * 查询一个或多个NAT网关的详细信息。
         */
    public DescribeNatGatewaysResponse describeNatGateways(DescribeNatGatewaysRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNatGateways",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNatGatewaysResponse());
    }

        /**
         * 查询指定NAT网关的详情，包含其DNAT与SNAT规则。
         */
    public DescribeNatGatewayDetailResponse describeNatGatewayDetail(DescribeNatGatewayDetailRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNatGatewayDetail",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNatGatewayDetailResponse());
    }

        /**
         * 修改指定NAT网关的名称、关联子网、ICMP回应及安全组配置。
         */
    public ModifyNatGatewayAttributeResponse modifyNatGatewayAttribute(ModifyNatGatewayAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyNatGatewayAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyNatGatewayAttributeResponse());
    }

        /**
         * 续费一个指定的NAT网关。
         */
    public RenewNatGatewayResponse renewNatGateway(RenewNatGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RenewNatGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RenewNatGatewayResponse());
    }

        /**
         * 删除一个指定的NAT网关。
         */
    public DeleteNatGatewayResponse deleteNatGateway(DeleteNatGatewayRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteNatGateway",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteNatGatewayResponse());
    }

        /**
         * 创建SNAT规则。
         */
    public CreateSnatEntryResponse createSnatEntry(CreateSnatEntryRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateSnatEntry",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateSnatEntryResponse());
    }

        /**
         * 修改SNAT规则。
         */
    public ModifySnatEntryResponse modifySnatEntry(ModifySnatEntryRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifySnatEntry",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifySnatEntryResponse());
    }

        /**
         * 删除SNAT规则。
         */
    public DeleteSnatEntryResponse deleteSnatEntry(DeleteSnatEntryRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteSnatEntry",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteSnatEntryResponse());
    }

        /**
         * 创建DNAT规则。
         */
    public CreateDnatEntryResponse createDnatEntry(CreateDnatEntryRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateDnatEntry",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateDnatEntryResponse());
    }

        /**
         * 修改DNAT规则。
         */
    public ModifyDnatEntryResponse modifyDnatEntry(ModifyDnatEntryRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyDnatEntry",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyDnatEntryResponse());
    }

        /**
         * 删除DNAT规则。
         */
    public DeleteDnatEntryResponse deleteDnatEntry(DeleteDnatEntryRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteDnatEntry",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteDnatEntryResponse());
    }

        /**
         * 查询一段时间的NAT网关每秒新建连接数（CPS，All/In/Out）监控数据。
         */
    public DescribeNatGatewayNewConnsMonitorDataResponse describeNatGatewayNewConnsMonitorData(DescribeNatGatewayNewConnsMonitorDataRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNatGatewayNewConnsMonitorData",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNatGatewayNewConnsMonitorDataResponse());
    }

        /**
         * 创建一个DDoS防护策略。
         */
    public CreatePolicyResponse createPolicy(CreatePolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreatePolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreatePolicyResponse());
    }

        /**
         * 查询账户下的DDoS防护策略信息，支持按策略ID、策略名称筛选，支持标签过滤和分页查询。
         */
    public DescribePolicysResponse describePolicys(DescribePolicysRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribePolicys",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribePolicysResponse());
    }

        /**
         * 查询指定DDoS防护策略的详细配置，包括黑白名单、封禁协议、区域封禁、特征过滤及流量控制规则等。
         */
    public DescribePolicyDetailResponse describePolicyDetail(DescribePolicyDetailRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribePolicyDetail",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribePolicyDetailResponse());
    }

        /**
         * 修改指定DDoS防护策略的配置，包括策略名称、IP黑白名单、封禁协议、区域封禁、特征过滤及流量控制规则。
         */
    public ModifyPolicyResponse modifyPolicy(ModifyPolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyPolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyPolicyResponse());
    }

        /**
         * 将一个或多个IP添加到指定DDoS防护策略的防护对象中。
         */
    public AttachToPolicyResponse attachToPolicy(AttachToPolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AttachToPolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AttachToPolicyResponse());
    }

        /**
         * 将一个或多个IP从指定DDoS防护策略的防护对象中移除。
         */
    public DetachFromPolicyResponse detachFromPolicy(DetachFromPolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DetachFromPolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DetachFromPolicyResponse());
    }

        /**
         * 查询DDoS防护策略中区域封禁功能支持的可选地区列表，用于配置防护策略`blockRegions`参数前的参考。
         */
    public DescribePolicyRegionsResponse describePolicyRegions(DescribePolicyRegionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribePolicyRegions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribePolicyRegionsResponse());
    }

        /**
         * 查询DDoS防护策略中UDP反射攻击防护功能的默认封禁源端口列表，用于配置防护策略`reflectUdpPort`参数前的参考。
         */
    public DescribeReflectUdpPortOptionsResponse describeReflectUdpPortOptions(DescribeReflectUdpPortOptionsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeReflectUdpPortOptions",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeReflectUdpPortOptionsResponse());
    }

        /**
         * 删除指定的DDoS防护策略。
         */
    public DeletePolicyResponse deletePolicy(DeletePolicyRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeletePolicy",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeletePolicyResponse());
    }

        /**
         * 查询指定DDoS攻击事件的详细信息。
         */
    public DescribeDDosEventDetailResponse describeDDosEventDetail(DescribeDDosEventDetailRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeDDosEventDetail",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeDDosEventDetailResponse());
    }

        /**
         * 查询DDoS攻击事件列表。
         */
    public DescribeDDosAllEventListResponse describeDDosAllEventList(DescribeDDosAllEventListRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeDDosAllEventList",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeDDosAllEventListResponse());
    }

        /**
         * 查询账户下的安全组信息，支持按安全组ID、名称或是否为默认安全组进行筛选，支持分页查询。
         */
    public DescribeSecurityGroupsResponse describeSecurityGroups(DescribeSecurityGroupsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeSecurityGroups",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeSecurityGroupsResponse());
    }

        /**
         * 创建一个安全组。
         */
    public CreateSecurityGroupResponse createSecurityGroup(CreateSecurityGroupRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateSecurityGroup",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateSecurityGroupResponse());
    }

        /**
         * 修改安全组的属性（目前只支持修改安全组的名称）。
         */
    public ModifySecurityGroupsAttributeResponse modifySecurityGroupsAttribute(ModifySecurityGroupsAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifySecurityGroupsAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifySecurityGroupsAttributeResponse());
    }

        /**
         * 删除一个安全组。
         */
    public DeleteSecurityGroupResponse deleteSecurityGroup(DeleteSecurityGroupRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteSecurityGroup",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteSecurityGroupResponse());
    }

        /**
         * 查询指定安全组内的规则。
         */
    public DescribeSecurityGroupRuleResponse describeSecurityGroupRule(DescribeSecurityGroupRuleRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeSecurityGroupRule",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeSecurityGroupRuleResponse());
    }

        /**
         * 配置安全组规则。
         */
    public ConfigureSecurityGroupRulesResponse configureSecurityGroupRules(ConfigureSecurityGroupRulesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ConfigureSecurityGroupRules",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ConfigureSecurityGroupRulesResponse());
    }

        /**
         * 为指定VPC更换绑定的安全组。
         */
    public AssignSecurityGroupVpcResponse assignSecurityGroupVpc(AssignSecurityGroupVpcRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssignSecurityGroupVpc",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssignSecurityGroupVpcResponse());
    }

        /**
         * 解除指定VPC与安全组的绑定关系。
         */
    public UnAssignSecurityGroupVpcResponse unAssignSecurityGroupVpc(UnAssignSecurityGroupVpcRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnAssignSecurityGroupVpc",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnAssignSecurityGroupVpcResponse());
    }

        /**
         * 创建一个置放组。
         */
    public CreatePlacementGroupResponse createPlacementGroup(CreatePlacementGroupRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreatePlacementGroup",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreatePlacementGroupResponse());
    }

        /**
         * 修改置放组的名称、分区数、亲和度等属性。
         */
    public ModifyPlacementGroupAttributesResponse modifyPlacementGroupAttributes(ModifyPlacementGroupAttributesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyPlacementGroupAttributes",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyPlacementGroupAttributesResponse());
    }

        /**
         * 查询一个或多个置放组的信息。用户可以根据置放组ID、名称或可用区等条件来查询置放组的详细信息。
         */
    public DescribePlacementGroupsResponse describePlacementGroups(DescribePlacementGroupsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribePlacementGroups",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribePlacementGroupsResponse());
    }

        /**
         * 删除一个或多个置放组。删除后置放组内所有实例解除放置策略约束。
         */
    public DeletePlacementGroupsResponse deletePlacementGroups(DeletePlacementGroupsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeletePlacementGroups",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeletePlacementGroupsResponse());
    }

        /**
         * 将实例加入置放组、从一个置放组迁移到另一个、或从置放组移除。
         */
    public ModifyInstancePlacementResponse modifyInstancePlacement(ModifyInstancePlacementRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyInstancePlacement",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyInstancePlacementResponse());
    }

        /**
         * 创建一个高可用虚拟IP。
         */
    public CreateHaVipResponse createHaVip(CreateHaVipRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateHaVip",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateHaVipResponse());
    }

        /**
         * 查询一个或多个高可用虚拟IP的详细信息。
         */
    public DescribeHaVipsResponse describeHaVips(DescribeHaVipsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeHaVips",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeHaVipsResponse());
    }

        /**
         * 修改高可用虚拟IP的名称或绑定的安全组。
         */
    public ModifyHaVipAttributeResponse modifyHaVipAttribute(ModifyHaVipAttributeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyHaVipAttribute",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyHaVipAttributeResponse());
    }

        /**
         * 删除高可用虚拟IP。
         */
    public DeleteHaVipResponse deleteHaVip(DeleteHaVipRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteHaVip",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteHaVipResponse());
    }

        /**
         * 将高可用虚拟IP绑定到一台ZEC实例。
         */
    public AssociateHaVipResponse associateHaVip(AssociateHaVipRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssociateHaVip",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssociateHaVipResponse());
    }

        /**
         * 将高可用虚拟IP从实例解绑。
         */
    public UnassociateHaVipResponse unassociateHaVip(UnassociateHaVipRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassociateHaVip",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassociateHaVipResponse());
    }

        /**
         * 为指定网卡分配IPv6地址。
         */
    public AssignNetworkInterfaceIpv6Response assignNetworkInterfaceIpv6(AssignNetworkInterfaceIpv6Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "AssignNetworkInterfaceIpv6",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new AssignNetworkInterfaceIpv6Response());
    }

        /**
         * 释放指定网卡上的IPv6地址。
         */
    public UnassignNetworkInterfaceIpv6Response unassignNetworkInterfaceIpv6(UnassignNetworkInterfaceIpv6Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "UnassignNetworkInterfaceIpv6",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new UnassignNetworkInterfaceIpv6Response());
    }

        /**
         * 调整公网IPv6的带宽限速。
         */
    public ModifyIpv6BandwidthResponse modifyIpv6Bandwidth(ModifyIpv6BandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyIpv6Bandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyIpv6BandwidthResponse());
    }

        /**
         * 调整公网IPv6流量包。
         */
    public ModifyIpv6TrafficPackageResponse modifyIpv6TrafficPackage(ModifyIpv6TrafficPackageRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyIpv6TrafficPackage",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyIpv6TrafficPackageResponse());
    }

        /**
         * 批量删除公网IPv6。逐个独立处理，部分失败不影响其余项，失败项通过failedIpv6Addresses返回其错误码与错误信息。
         */
    public DeleteIpv6AddressesResponse deleteIpv6Addresses(DeleteIpv6AddressesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteIpv6Addresses",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteIpv6AddressesResponse());
    }

        /**
         * 查询分配公网IPv6的价格，支持流量包与固定带宽两种计费方式。
         */
    public InquiryPricePublicIpv6Response inquiryPricePublicIpv6(InquiryPricePublicIpv6Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPricePublicIpv6",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPricePublicIpv6Response());
    }

        /**
         * 查询调整IPv6带宽后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceModifyIpv6BandwidthResponse inquiryPriceModifyIpv6Bandwidth(InquiryPriceModifyIpv6BandwidthRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceModifyIpv6Bandwidth",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceModifyIpv6BandwidthResponse());
    }

        /**
         * 查询变更IPv6网络计费模式后的价格。同时通过previousPrices返回变更前各计费项当前生效的价格，用于对比出哪些计费项发生了调价。
         */
    public InquiryPriceChangeIpv6InternetChargeTypeResponse inquiryPriceChangeIpv6InternetChargeType(InquiryPriceChangeIpv6InternetChargeTypeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "InquiryPriceChangeIpv6InternetChargeType",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new InquiryPriceChangeIpv6InternetChargeTypeResponse());
    }

        /**
         * 修改指定公网IPv6的带宽限速模式。
         */
    public ModifyNetworkInterfacePublicIPv6BandwidthLimitModeResponse modifyNetworkInterfacePublicIPv6BandwidthLimitMode(ModifyNetworkInterfacePublicIPv6BandwidthLimitModeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "ModifyNetworkInterfacePublicIPv6BandwidthLimitMode",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new ModifyNetworkInterfacePublicIPv6BandwidthLimitModeResponse());
    }

        /**
         * 指定条件查询已分配的公网IPv6信息。用户可以根据ID、名称、绑定的资源等信息来搜索。
         */
    public DescribeIpv6AddressesResponse describeIpv6Addresses(DescribeIpv6AddressesRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeIpv6Addresses",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeIpv6AddressesResponse());
    }

        /**
         * 查询指定弹性网卡（vNIC）上已分配的公网IPv6地址及其计费、带宽配置信息。
         */
    public DescribeNetworkInterfacePublicIPv6Response describeNetworkInterfacePublicIPv6(DescribeNetworkInterfacePublicIPv6Request request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeNetworkInterfacePublicIPv6",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeNetworkInterfacePublicIPv6Response());
    }

        /**
         * 返回可作为BYOIP起源ASN使用的ASN号列表。
         */
    public DescribeUsableByoAsnsResponse describeUsableByoAsns(DescribeUsableByoAsnsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeUsableByoAsns",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeUsableByoAsnsResponse());
    }

        /**
         * 确认指定自带ASN在RIR上的export声明是否已生效。
         */
    public VerifyByoAsnResponse verifyByoAsn(VerifyByoAsnRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "VerifyByoAsn",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new VerifyByoAsnResponse());
    }

        /**
         * 为指定自带ASN重新签发校验码，旧校验码同时失效。
         */
    public RegenerateByoAsnVerifyCodeResponse regenerateByoAsnVerifyCode(RegenerateByoAsnVerifyCodeRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "RegenerateByoAsnVerifyCode",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new RegenerateByoAsnVerifyCodeResponse());
    }

        /**
         * 提交自带ASN并获取用于归属校验的校验码。
         */
    public CreateByoAsnResponse createByoAsn(CreateByoAsnRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "CreateByoAsn",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new CreateByoAsnResponse());
    }

        /**
         * 删除指定自带ASN。删除前需确保该ASN下没有已宣告的BYOIP段。
         */
    public DeleteByoAsnResponse deleteByoAsn(DeleteByoAsnRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DeleteByoAsn",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DeleteByoAsnResponse());
    }

        /**
         * 查询一个或多个自带ASN的详细信息。
         */
    public DescribeByoAsnsResponse describeByoAsns(DescribeByoAsnsRequest request) {
        Map<String, ?> rsp = super.callApi(
            request,
            "DescribeByoAsns",
            new RuntimeOptions()
        );
        return TeaModel.toModel(rsp, new DescribeByoAsnsResponse());
    }

}