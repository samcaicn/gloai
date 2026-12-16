package com.bytedance.geckox.clean.cache;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class CachePolicy {
    protected List<String> mAccessKeys;
    protected CacheConfig mConfig;
    protected File mRootDir;
    public static final CachePolicy NONE = new EmptyCachePolicy();
    public static final CachePolicy LRU = new LRUCachePolicy();
    public static final CachePolicy FIFO = new FIFOCachePolicy();

    public abstract void append();

    public abstract void visit(String str);

    public void attach(CacheConfig cacheConfig, File file, List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mConfig = cacheConfig;
        this.mRootDir = file;
        this.mAccessKeys = list2;
    }
}
