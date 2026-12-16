package com.bytedance.geckox.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VersionedResLoader {
    private String mAccessKey;
    private final Map<String, ChannelVerLoader> mChannelVerLoaderMap;
    private AtomicBoolean mReleased;
    private String mResRootDir;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VersionedResLoader(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.io.File r0 = new java.io.File
            java.io.File r1 = r4.getFilesDir()
            java.lang.String r2 = "gecko_offline_res_x"
            r0.<init>(r1, r2)
            r3.<init>(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.loader.VersionedResLoader.<init>(android.content.Context, java.lang.String):void");
    }

    public VersionedResLoader(Context context, String str, File file) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mChannelVerLoaderMap = new HashMap();
        this.mReleased = new AtomicBoolean(false);
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        this.mAccessKey = str;
        if (file == null) {
            this.mResRootDir = new File(context2.getFilesDir(), GeckoClient.GECKO_ROOT_DIR + File.separator + str).getAbsolutePath();
            return;
        }
        this.mResRootDir = new File(file, str).getAbsolutePath();
    }

    public String getResRootDir() {
        return this.mResRootDir;
    }

    public InputStream getInputStream(String str) throws Throwable {
        if (this.mReleased.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        return getChannelLoader(str.trim()).load(str);
    }

    public boolean exist(String str) throws Throwable {
        if (this.mReleased.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        return getChannelLoader(str.trim()).exist(str);
    }

    private ChannelVerLoader getChannelLoader(String str) {
        ChannelVerLoader channelVerLoader;
        int indexOf = str.indexOf("/");
        if (indexOf == -1) {
            new RuntimeException("channel is needed：" + str);
        }
        String substring = str.substring(0, indexOf);
        synchronized (this.mChannelVerLoaderMap) {
            channelVerLoader = (ChannelVerLoader) ZeusTransformUtils.preCheckCast(this.mChannelVerLoaderMap.get(substring), ChannelVerLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (channelVerLoader == null) {
                channelVerLoader = new ChannelVerLoader(this.mAccessKey, this.mResRootDir, substring);
                this.mChannelVerLoaderMap.put(substring, channelVerLoader);
            }
        }
        return channelVerLoader;
    }

    public Map<String, Long> getChannelVersion() {
        HashMap hashMap = new HashMap();
        synchronized (this.mChannelVerLoaderMap) {
            Collection<ChannelVerLoader> values = this.mChannelVerLoaderMap.values();
            if (values == null) {
                return hashMap;
            }
            Iterator<ChannelVerLoader> it = values.iterator();
            while (it.hasNext()) {
                ChannelVerLoader channelVerLoader = (ChannelVerLoader) ZeusTransformUtils.preCheckCast(it.next(), ChannelVerLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                hashMap.put(channelVerLoader.getChannel(), channelVerLoader.getVersion());
            }
            return hashMap;
        }
    }

    public void release() throws Throwable {
        if (this.mReleased.getAndSet(true)) {
            return;
        }
        GeckoLogger.d("Loader", "release version res loader");
        clean();
    }

    private void clean() throws Throwable {
        synchronized (this.mChannelVerLoaderMap) {
            Iterator<ChannelVerLoader> it = this.mChannelVerLoaderMap.values().iterator();
            while (it.hasNext()) {
                ((ChannelVerLoader) ZeusTransformUtils.preCheckCast(it.next(), ChannelVerLoader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).release();
            }
            this.mChannelVerLoaderMap.clear();
        }
    }
}
