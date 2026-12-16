package com.bytedance.ttnet.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static b a = null;
    private static a b = null;
    private static volatile boolean c = true;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(String str, HttpRequestInfo httpRequestInfo);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(String str, String str2, int i, boolean z, JSONObject jSONObject);

        void a(String str, String str2, String str3, HttpRequestInfo httpRequestInfo);
    }

    public static a a() {
        return b;
    }

    public static String a(String str) {
        if (!c) {
            return null;
        }
        try {
            if (URIUtils.safeCreateUri(str).getHost().endsWith(com.bytedance.ttnet.b.b())) {
                return String.valueOf(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void a(b bVar) {
        a = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void a(String str, String str2, int i, boolean z, JSONObject jSONObject) {
        b bVar = a;
        if (bVar != null) {
            bVar.a(str, str2, i, z, jSONObject);
        }
    }

    public static void a(String str, String str2, String str3, HttpRequestInfo httpRequestInfo) {
        b bVar = a;
        if (bVar != null) {
            bVar.a(str, str2, str3, httpRequestInfo);
        }
    }

    public static void a(boolean z) {
        c = z;
    }

    public static b b() {
        return a;
    }
}
