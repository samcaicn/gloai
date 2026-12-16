package com.bytedance.framwork.core.b.d;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: MonitorLogSender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static final ConcurrentHashMap<String, c> a = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, b> b = new ConcurrentHashMap<>();

    public static void a(String str, c cVar) {
        a.put(str, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static c a(String str) {
        return (c) ZeusTransformUtils.preCheckCast(a.get(str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void a(String str, b bVar) {
        b.put(str, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static b b(String str) {
        return (b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str2);
    }
}
