package com.bytedance.geckox.interceptors;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.policy.meta.MetaDataManager;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TerminalInterceptor extends Interceptor<Pair<UpdatePackage, Long>, Pair<UpdatePackage, Long>> {
    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Pair<UpdatePackage, Long>> chain, Pair<UpdatePackage, Long> pair) throws Throwable {
        return intercept2((Chain<Pair<UpdatePackage, Long>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Pair<UpdatePackage, Long>) ZeusTransformUtils.preCheckCast(pair, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Pair<UpdatePackage, Long>> chain, Pair<UpdatePackage, Long> pair) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "update success:", pair);
        try {
            return chain2.proceed(pair);
        } finally {
            UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(pair.first, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String accessKey = updatePackage.getAccessKey();
            String channel = updatePackage.getChannel();
            String str = (String) ZeusTransformUtils.preCheckCast(GeckoGlobalManager.inst().getAccessKeyDirs().get(accessKey), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str != null && !TextUtils.isEmpty(str)) {
                ChannelCleanHelper.cleanSync(new File(new File(str, accessKey), channel).getAbsolutePath(), (Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
            }
            if (MetaDataManager.INSTANCE.isBlocklistChannel(accessKey, channel)) {
                UploadStatistic.uploadEvent(4, 50, accessKey, channel, 0L);
            }
        }
    }
}
