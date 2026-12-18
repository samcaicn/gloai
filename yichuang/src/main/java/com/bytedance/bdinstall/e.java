package com.bytedance.bdinstall;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ApiParamsForFlavor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, Map<String, String> map, boolean z, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aiVar != null && !aiVar.M()) {
            String h = com.bytedance.bdinstall.l_.q.h(context2, aiVar);
            if (!TextUtils.isEmpty(h)) {
                map2.put("mac_address", h);
            }
            String a = com.bytedance.bdinstall.l_.q.a(context2, aiVar);
            if (!au.b(a)) {
                map2.put("uuid", a);
            }
        }
        String b = com.bytedance.bdinstall.f_.a.a().b();
        if (!TextUtils.isEmpty(b)) {
            map2.put("aliyun_uuid", b);
        }
        if (z) {
            try {
                String c = com.bytedance.bdinstall.h.j.a(context2).c();
                if (TextUtils.isEmpty(c)) {
                    return;
                }
                map2.put("oaid", c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, ai aiVar, StringBuilder sb) {
        String[] c;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!aiVar.M()) {
            d.a(sb, "build_serial", com.bytedance.bdinstall.l_.q.g(context2, aiVar));
            if (aiVar.z() && (c = com.bytedance.bdinstall.l_.q.c(context2, aiVar)) != null && c.length > 0) {
                String str = c[0];
                for (int i = 1; i < c.length; i++) {
                    str = str + "," + c[i];
                }
                d.a(sb, "sim_serial_number", str);
            }
        }
        com.bytedance.bdinstall.h.j.a(context2).c();
    }

    public static void a(boolean z, Context context, ai aiVar) {
        w bDInstall;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aiVar == null || (bDInstall = BDInstall.getInstance(aiVar.b())) == null) {
            return;
        }
        boolean b = bDInstall.q().b();
        if (z && b) {
            com.bytedance.bdinstall.h.j.a(context2).a();
        }
    }
}
