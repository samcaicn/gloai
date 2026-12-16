package com.bytedance.bdinstall.l;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GaidGetter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private static volatile Pair<String, Boolean> a;
    private static a b;

    /* compiled from: GaidGetter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
    }

    public static void a(Context context, ai aiVar) {
        j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar).edit().remove("google_aid").remove("gaid_limited").apply();
    }
}
