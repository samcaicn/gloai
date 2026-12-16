package com.bytedance.framwork.core.e.a.c;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.e.a.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Logger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static com.bytedance.a.a.c.a a = new a();

    /* compiled from: Logger.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements com.bytedance.a.a.c.a {
        public void a(String str, String str2) {
            if (k.d()) {
                Log.d(str, str2);
            }
        }

        public void b(String str, String str2) {
            if (k.d()) {
                Log.w(str, str2);
            }
        }

        public void c(String str, String str2) {
            if (k.d()) {
                Log.e(str, str2);
            }
        }

        public void a(String str, String str2, Throwable th) {
            if (k.d()) {
                Log.e(str, str2, th);
            }
        }
    }

    public static void a(com.bytedance.a.a.c.a aVar) {
        a = (com.bytedance.a.a.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.a.a.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void a(String str, String str2) {
        com.bytedance.a.a.c.a aVar = a;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }

    public static void b(String str, String str2) {
        com.bytedance.a.a.c.a aVar = a;
        if (aVar != null) {
            aVar.b(str, str2);
        }
    }

    public static void c(String str, String str2) {
        com.bytedance.a.a.c.a aVar = a;
        if (aVar != null) {
            aVar.c(str, str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        com.bytedance.a.a.c.a aVar = a;
        if (aVar != null) {
            aVar.a(str, str2, th);
        }
    }
}
