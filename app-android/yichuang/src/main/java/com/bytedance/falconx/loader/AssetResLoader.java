package com.bytedance.falconx.loader;

import android.content.Context;
import android.content.res.AssetManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.WebOffline;
import com.bytedance.geckox.logger.GeckoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AssetResLoader implements ILoader {
    private AssetManager mAssetManager;
    private AtomicBoolean mReleased;
    private final File mRootDir;

    public AssetResLoader(Context context, File file) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mReleased = new AtomicBoolean(false);
        this.mRootDir = file;
        this.mAssetManager = context2.getAssets();
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public InputStream getInputStream(String str) throws Exception {
        if (this.mReleased.get()) {
            throw new RuntimeException("released!");
        }
        GeckoLogger.d(WebOffline.TAG, "AssetResLoader ready to load, file:", str);
        return this.mAssetManager.open(new File(this.mRootDir, str).getPath());
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public boolean exist(String str) throws Exception {
        if (this.mReleased.get()) {
            throw new RuntimeException("released!");
        }
        File file = new File(this.mRootDir, str);
        return Arrays.asList(this.mAssetManager.list(file.getParent())).contains(file.getName());
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public String getResRootDir() {
        return "asset:///" + this.mRootDir;
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public Map<String, Long> getChannelVersion() {
        return Collections.emptyMap();
    }

    @Override // com.bytedance.falconx.loader.ILoader
    public void release() {
        if (this.mReleased.getAndSet(true)) {
        }
    }
}
