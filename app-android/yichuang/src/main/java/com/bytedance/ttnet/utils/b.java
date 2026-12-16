package com.bytedance.ttnet.utils;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.ttnet.TTNetInit;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[ExcHandler: Exception -> 0x003e] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r2, int r3) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            android.content.Context r2 = (android.content.Context) r2
            java.lang.String r0 = ""
            switch(r3) {
                case 1: goto L37;
                case 2: goto L30;
                case 3: goto L29;
                case 4: goto L22;
                case 5: goto L1b;
                case 6: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3e
        L10:
            com.bytedance.ttnet.ITTNetDepend r3 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = "tnc_abtest"
        L16:
            java.lang.String r2 = r3.getProviderString(r2, r1, r0)     // Catch: java.lang.Exception -> L3e
            goto L3f
        L1b:
            com.bytedance.ttnet.ITTNetDepend r3 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = "tnc_etag"
            goto L16
        L22:
            com.bytedance.ttnet.ITTNetDepend r3 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = "tnc_config"
            goto L16
        L29:
            com.bytedance.ttnet.ITTNetDepend r3 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = "https_dns"
            goto L16
        L30:
            com.bytedance.ttnet.ITTNetDepend r3 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = "dns"
            goto L16
        L37:
            com.bytedance.ttnet.ITTNetDepend r3 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = "ssids"
            goto L16
        L3e:
            r2 = r0
        L3f:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r3)
            if (r3 == 0) goto L4b
            java.lang.String r0 = java.lang.String.valueOf(r2)
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.utils.b.a(android.content.Context, int):java.lang.String");
    }

    public static void a(Context context, int i, String str) {
        String str2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            switch (i) {
                case 1:
                    str2 = "ssids";
                    linkedHashMap.put(str2, str);
                    break;
                case 2:
                    str2 = "dns";
                    linkedHashMap.put(str2, str);
                    break;
                case 3:
                    str2 = "https_dns";
                    linkedHashMap.put(str2, str);
                    break;
                case 4:
                    str2 = "tnc_config";
                    linkedHashMap.put(str2, str);
                    break;
                case 5:
                    str2 = "tnc_etag";
                    linkedHashMap.put(str2, str);
                    break;
                case 6:
                    str2 = "tnc_abtest";
                    linkedHashMap.put(str2, str);
                    break;
            }
            if (Logger.debug()) {
                Logger.d("PushService", "saveData = " + str);
            }
            TTNetInit.getTTNetDepend().saveMapToProvider(context2, linkedHashMap);
        } catch (Exception unused) {
        }
    }
}
