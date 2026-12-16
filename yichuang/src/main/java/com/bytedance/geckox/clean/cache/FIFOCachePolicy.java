package com.bytedance.geckox.clean.cache;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.utils.FileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class FIFOCachePolicy extends CachePolicy {
    @Override // com.bytedance.geckox.clean.cache.CachePolicy
    public void visit(String str) {
    }

    @Override // com.bytedance.geckox.clean.cache.CachePolicy
    public void attach(CacheConfig cacheConfig, File file, List<String> list) {
        super.attach(cacheConfig, file, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.geckox.clean.cache.CachePolicy
    public void append() {
        Iterator<String> it = this.mAccessKeys.iterator();
        while (it.hasNext()) {
            List<File> orderByTime = FileUtils.orderByTime(new File(this.mRootDir, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            if (orderByTime != null && orderByTime.size() > this.mConfig.getLimitCount()) {
                Iterator<File> it2 = orderByTime.subList(0, orderByTime.size() - this.mConfig.getLimitCount()).iterator();
                while (it2.hasNext()) {
                    File file = (File) ZeusTransformUtils.preCheckCast(it2.next(), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    boolean cleanAllVersion = ChannelCleanHelper.cleanAllVersion(file.getAbsolutePath());
                    if (this.mConfig.getCleanListener() != null) {
                        this.mConfig.getCleanListener().onCleaned(file.getName(), cleanAllVersion);
                    }
                }
            }
        }
    }
}
