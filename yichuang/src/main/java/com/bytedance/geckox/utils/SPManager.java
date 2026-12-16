package com.bytedance.geckox.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SPManager {
    private static final String SP_GECKO = "sp_gecko";
    private SharedPreferences mSharedPreferences;

    private SPManager() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class SingletonHolder {
        private static SPManager instance = new SPManager();

        private SingletonHolder() {
        }
    }

    public static SPManager inst() {
        return SingletonHolder.instance;
    }

    public void putInt(Context context, String str, int i) {
        init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mSharedPreferences.edit().putInt(str, i).apply();
    }

    public void putString(Context context, String str, String str2) {
        init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mSharedPreferences.edit().putString(str, str2).apply();
    }

    public void delete(Context context, String str) {
        init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mSharedPreferences.edit().remove(str).apply();
    }

    public void putBoolean(Context context, String str, boolean z) {
        init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mSharedPreferences.edit().putBoolean(str, z).apply();
    }

    public int getInt(Context context, String str, int i) {
        init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this.mSharedPreferences.getInt(str, i);
    }

    public String getString(Context context, String str, String str2) {
        init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this.mSharedPreferences.getString(str, str2);
    }

    public boolean getBoolean(Context context, String str, boolean z) {
        init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this.mSharedPreferences.getBoolean(str, z);
    }

    private void init(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mSharedPreferences == null) {
            this.mSharedPreferences = context2.getSharedPreferences(SP_GECKO, 0);
        }
    }
}
