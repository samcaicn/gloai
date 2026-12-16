package com.bytedance.android.openbroadcast.plugin;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.dy.a.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BroadcastPluginApplication extends b {
    private Context mContext;

    public static Pair<Long, String> getPluginVersion() {
        return new Pair<>(31002L, "3.1.0.2");
    }

    public void onCreate() {
        super.onCreate();
        NetWorkUtilsHook.init(this.mContext);
        SystemHookUtils.pluginContext = this.mContext;
    }

    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        this.mContext = context;
    }
}
