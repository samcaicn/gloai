package com.bytedance.geckox.interceptors;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.RetryBranchInterceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FullPatchRetryInterceptor extends RetryBranchInterceptor<UpdatePackage, UpdatePackage> {
    public static final String BRANCH_FULL = "full";
    public static final String BRANCH_PATCH = "patch";

    @Override // com.bytedance.pipeline.RetryBranchInterceptor
    public /* synthetic */ String defaultBranchName(Chain<UpdatePackage> chain, UpdatePackage updatePackage) {
        return defaultBranchName2((Chain<UpdatePackage>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UpdatePackage) ZeusTransformUtils.preCheckCast(updatePackage, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.pipeline.RetryBranchInterceptor
    public /* synthetic */ String nextBranchName(Chain<UpdatePackage> chain, UpdatePackage updatePackage, Throwable th, String str) {
        return nextBranchName2((Chain<UpdatePackage>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (UpdatePackage) ZeusTransformUtils.preCheckCast(updatePackage, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), th, str);
    }

    /* renamed from: defaultBranchName, reason: avoid collision after fix types in other method */
    public String defaultBranchName2(Chain<UpdatePackage> chain, UpdatePackage updatePackage) {
        File oldFile;
        UpdatePackage.Package patch = updatePackage.getPatch();
        if (patch == null) {
            GeckoLogger.d(GeckoClient.TAG, "no patch, start full update, channel:", updatePackage.toString());
            return BRANCH_FULL;
        }
        List<String> urlList = patch.getUrlList();
        if (urlList == null || urlList.isEmpty()) {
            GeckoLogger.d(GeckoClient.TAG, "patch url error, start full update, channel:", updatePackage.toString());
            return BRANCH_FULL;
        }
        if (!updatePackage.getIsZstd() && ((oldFile = MergePatchInterceptor.getOldFile(updatePackage)) == null || !oldFile.exists())) {
            GeckoLogger.d(GeckoClient.TAG, "old file is null, start full update, channel:", updatePackage.toString());
            updatePackage.setNotUsePatchReason(3);
            return BRANCH_FULL;
        }
        updatePackage.setUpdateWithPatch(true);
        GeckoLogger.d(GeckoClient.TAG, "start patch update, channel:", updatePackage.toString());
        return BRANCH_PATCH;
    }

    /* renamed from: nextBranchName, reason: avoid collision after fix types in other method */
    public String nextBranchName2(Chain<UpdatePackage> chain, UpdatePackage updatePackage, Throwable th, String str) {
        if (BRANCH_PATCH.equals(str)) {
            updatePackage.setUpdateWithPatch(false);
            GeckoLogger.d(GeckoClient.TAG, "start full update", updatePackage.toString());
            return BRANCH_FULL;
        }
        throw new RuntimeException("full update failed, caused by:" + th.getMessage(), th);
    }
}
