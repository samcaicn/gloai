package com.bytedance.geckox.interceptors;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.pipeline.BranchInterceptor;
import com.bytedance.pipeline.Chain;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FileTypeBranchInterceptor extends BranchInterceptor<UpdatePackage, UpdatePackage> {
    public static final String BRANCH_SINGLE_FILE = "branch_single_file";
    public static final String BRANCH_ZIP = "branch_zip";
    public static final String BRANCH_ZSTD = "branch_zstd";

    @Override // com.bytedance.pipeline.BranchInterceptor
    public /* synthetic */ String branchName(Chain<UpdatePackage> chain, UpdatePackage updatePackage) {
        return branchName2((Chain<UpdatePackage>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UpdatePackage) ZeusTransformUtils.preCheckCast(updatePackage, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: branchName, reason: avoid collision after fix types in other method */
    public String branchName2(Chain<UpdatePackage> chain, UpdatePackage updatePackage) {
        if (updatePackage.getIsZstd()) {
            return BRANCH_ZSTD;
        }
        int packageType = updatePackage.getPackageType();
        if (packageType == 0) {
            return BRANCH_ZIP;
        }
        if (packageType == 1) {
            return BRANCH_SINGLE_FILE;
        }
        throw new RuntimeException("unknown file type: " + packageType);
    }
}
