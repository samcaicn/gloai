package com.bytedance.lighten.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Lighten.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p {
    public static String a;
    private static final n b = b();
    private static volatile q c;
    private static volatile boolean d;

    private static n b() {
        n a2 = com.bytedance.lighten.a.b.b.a();
        if (a2 != null) {
            return a2;
        }
        n a3 = com.bytedance.lighten.a.b.c.a();
        if (a3 != null) {
            return a3;
        }
        n a4 = com.bytedance.lighten.a.b.d.a();
        return a4 != null ? a4 : com.bytedance.lighten.a.b.a.a();
    }

    public static void a(q qVar) {
        if (d) {
            return;
        }
        d = true;
        c = qVar;
        a = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName();
        b.init(qVar);
    }

    public static q a() {
        if (c == null) {
            throw new IllegalStateException("Lighten:lighten is not initialized, call Lighten.init");
        }
        return c;
    }

    public static s a(int i) {
        return b.load(i);
    }

    public static s a(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e("Lighten:", "load, empty url");
            return s.a;
        }
        return b.load(str);
    }

    public static s a(com.bytedance.lighten.a.a_.a aVar) {
        return b.load(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(r rVar) {
        if (!d) {
            Log.e("Lighten:", "display, lighten is not initialized, call Lighten.init");
        } else {
            b.display(rVar);
        }
    }
}
