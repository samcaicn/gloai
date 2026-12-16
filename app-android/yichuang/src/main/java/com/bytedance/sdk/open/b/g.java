package com.bytedance.sdk.open.b;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.b.e;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private static g d;

    @SerializedName("open_app_config_list")
    public ArrayList<e> a = new ArrayList<>();

    @SerializedName("auth_open_app_with_fragment_open")
    public int b = 0;

    @SerializedName("auto_remove_fragment_when_empty")
    public int c = 1;

    public static e a(String str) {
        Iterator<e> it = a().a.iterator();
        while (it.hasNext()) {
            e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.equals(eVar.c, str)) {
                return eVar;
            }
        }
        return null;
    }

    public static g a() {
        if (d == null) {
            synchronized (g.class) {
                if (d == null) {
                    g gVar = (g) ZeusTransformUtils.preCheckCast(com.bytedance.sdk.open.aweme.c.c.b.a().a("open_douyin_config", g.class), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (gVar == null) {
                        gVar = new g();
                    }
                    if (gVar.a == null) {
                        gVar.a = new ArrayList<>();
                    }
                    if (gVar.a.size() == 0) {
                        gVar.a.add(b());
                        gVar.a.add(c());
                        gVar.a.add(d());
                    }
                    d = gVar;
                }
            }
        }
        return d;
    }

    public static void a(e eVar) {
        for (int i = 1; i <= 5; i++) {
            e.a a = eVar.a(i);
            if (a == null) {
                a = new e.a();
                a.b = i;
                eVar.g.add(a);
            }
            if (a.e == null) {
                a.e = f.a(i);
            }
        }
    }

    private static e b() {
        e eVar = new e();
        eVar.b = "抖音";
        eVar.a = 1;
        eVar.c = "douyin";
        eVar.d = 1;
        eVar.e = "com.ss.android.ugc.aweme";
        a(eVar);
        return eVar;
    }

    private static e c() {
        e eVar = new e();
        eVar.b = "抖极";
        eVar.a = 1;
        eVar.c = "douyinLite";
        eVar.d = 2;
        eVar.e = "com.ss.android.ugc.aweme.lite";
        a(eVar);
        eVar.a(1).f = 10;
        return eVar;
    }

    private static e d() {
        e eVar = new e();
        eVar.b = "抖火";
        eVar.a = 1;
        eVar.c = "dyhts";
        eVar.d = 3;
        eVar.e = AppConstants.LIVE_STREAM_PKG;
        a(eVar);
        eVar.a(1).a = 0;
        return eVar;
    }
}
