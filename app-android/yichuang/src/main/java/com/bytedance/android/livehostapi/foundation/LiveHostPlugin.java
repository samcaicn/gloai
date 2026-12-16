package com.bytedance.android.livehostapi.foundation;

import android.content.Context;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.IExoPlayer;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostPlugin implements IHostPlugin {
    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public void check(Context context, PluginType pluginType, String str, IHostPlugin.Callback callback) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public void check(Context context, PluginType pluginType, String str, IHostPlugin.Callback callback, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public boolean checkPluginInstalled(String str) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public IExoPlayer createExoPlayerWrapper(Context context, IExoPlayer.PlayerListener playerListener) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public boolean exoPlayerPluginReady() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public String getHostModeFilePath() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public String getHostPackageName() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public int getPluginAttributeMinVersion(String str) {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public boolean isFull() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public void preload(String str) {
    }

    public LiveHostPlugin() {
        e.a((Class<LiveHostPlugin>) IHostPlugin.class, this);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public boolean loadLibrary(int i, Context context, String str, String str2, ClassLoader classLoader) {
        System.loadLibrary(str2);
        return true;
    }
}
