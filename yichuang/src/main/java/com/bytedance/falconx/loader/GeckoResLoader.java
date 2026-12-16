package com.bytedance.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.WebOffline;
import com.bytedance.geckox.loader.VersionedResLoader;
import com.bytedance.geckox.logger.GeckoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoResLoader implements ILoader {
    private VersionedResLoader mLoader;
    private AtomicBoolean mReleased;

    public GeckoResLoader(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mReleased = new AtomicBoolean(false);
        if (context2 == null) {
            throw new RuntimeException("context == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        this.mLoader = new VersionedResLoader(context2, str);
    }

    public GeckoResLoader(Context context, String str, File file) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mReleased = new AtomicBoolean(false);
        if (context2 == null) {
            throw new RuntimeException("context == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        if (file == null) {
            throw new RuntimeException("resRootDir == null");
        }
        this.mLoader = new VersionedResLoader(context2, str, file);
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public InputStream getInputStream(String str) throws Throwable {
        if (this.mReleased.get()) {
            throw new RuntimeException("released!");
        }
        GeckoLogger.d(WebOffline.TAG, "GeckoResLoader ready to load, file:", str);
        return this.mLoader.getInputStream(str);
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public boolean exist(String str) throws Throwable {
        if (this.mReleased.get()) {
            throw new RuntimeException("released!");
        }
        return this.mLoader.exist(str);
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public String getResRootDir() {
        return this.mLoader.getResRootDir();
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public Map<String, Long> getChannelVersion() {
        return this.mLoader.getChannelVersion();
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public void release() throws Throwable {
        if (this.mReleased.getAndSet(true)) {
            return;
        }
        this.mLoader.release();
    }
}
