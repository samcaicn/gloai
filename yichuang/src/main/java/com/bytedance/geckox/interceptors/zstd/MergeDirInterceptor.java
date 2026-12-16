package com.bytedance.geckox.interceptors.zstd;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.BytePatch;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.buffer.Buffer;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MergeDirInterceptor extends Interceptor<Pair<Buffer, UpdatePackage>, Pair<Buffer, UpdatePackage>> {
    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        return intercept2((Chain<Pair<Buffer, UpdatePackage>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Pair<Buffer, UpdatePackage>) ZeusTransformUtils.preCheckCast(pair, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Pair<Buffer, UpdatePackage>> chain, Pair<Buffer, UpdatePackage> pair) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "start merge dir, channel:", ((UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel());
        Buffer buffer = (Buffer) ZeusTransformUtils.preCheckCast(pair.first, Buffer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File swap = buffer.swap();
        buffer.persistence();
        buffer.release();
        File parentFile = swap.getParentFile().getParentFile();
        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.second, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File file = new File(parentFile, updatePackage.getLocalVersion() + File.separator + "res");
        File file2 = new File(swap.getParentFile(), "res");
        FileUtils.deleteDir(file2);
        try {
            try {
                new BytePatch().patch(file, file2, swap);
                swap.delete();
                return chain2.proceed(pair);
            } catch (Exception e) {
                GeckoLogger.w(GeckoClient.TAG, "merge dir failed: " + updatePackage.toString());
                throw e;
            }
        } catch (Throwable th) {
            swap.delete();
            throw th;
        }
    }
}
