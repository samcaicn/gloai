package com.bytedance.sdk.component.b.d;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;

/* compiled from: MultiProcessFileUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    public static void a(Context context, int i, String str, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 1) {
                linkedHashMap.put(a(i2), str);
            }
            b.b("MultiProcessFileUtils", "saveData = " + str);
            if (com.bytedance.sdk.component.b.c.g.a().a(i2).d() != null) {
                com.bytedance.sdk.component.b.c.g.a().a(i2).d().a(context2, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r3, int r4, int r5) {
        /*
            java.lang.String r0 = ""
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r1, r2)
            android.content.Context r3 = (android.content.Context) r3
            r1 = 1
            if (r4 == r1) goto L10
            goto L33
        L10:
            com.bytedance.sdk.component.b.c.g r4 = com.bytedance.sdk.component.b.c.g.a()     // Catch: java.lang.Exception -> L33
            com.bytedance.sdk.component.b.c.e r4 = r4.a(r5)     // Catch: java.lang.Exception -> L33
            com.bytedance.sdk.component.b.c.b r4 = r4.d()     // Catch: java.lang.Exception -> L33
            if (r4 == 0) goto L33
            com.bytedance.sdk.component.b.c.g r4 = com.bytedance.sdk.component.b.c.g.a()     // Catch: java.lang.Exception -> L33
            com.bytedance.sdk.component.b.c.e r4 = r4.a(r5)     // Catch: java.lang.Exception -> L33
            com.bytedance.sdk.component.b.c.b r4 = r4.d()     // Catch: java.lang.Exception -> L33
            java.lang.String r5 = a(r5)     // Catch: java.lang.Exception -> L33
            java.lang.String r3 = r4.a(r3, r5, r0)     // Catch: java.lang.Exception -> L33
            goto L34
        L33:
            r3 = r0
        L34:
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            boolean r4 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r3, r4)
            if (r4 == 0) goto L40
            java.lang.String r0 = java.lang.String.valueOf(r3)
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.b.d.c.a(android.content.Context, int, int):java.lang.String");
    }

    private static String a(int i) {
        return "tnc_config" + i;
    }
}
