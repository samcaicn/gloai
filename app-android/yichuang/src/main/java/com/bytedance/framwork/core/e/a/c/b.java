package com.bytedance.framwork.core.e.a.c;

import android.content.Context;
import android.util.Log;
import com.bytedance.a.a.h;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.framwork.core.e.a.k;
import com.bytedance.framwork.core.sdkmonitor.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CustomExceptionHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static AtomicInteger a = new AtomicInteger(0);
    private static boolean b = true;
    private static String c = "https://mon.snssdk.com/monitor/collect/c/exception";

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(final String str, final String str2, final Throwable th) {
        if (!b || a.get() >= 3) {
            return;
        }
        a.incrementAndGet();
        com.bytedance.framwork.core.e.b.a.a().a(new Runnable() { // from class: com.bytedance.framwork.core.e.a.c.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.c(str, str2, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, String str2, Throwable th) {
        a aVar = new a("tag=" + str + " message=" + str2, th);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", "exception");
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("stack", a(aVar));
            jSONObject.put("exception_type", 1);
            jSONObject.put("message", str + "_" + str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("apm_sdk", "apm6_error");
            jSONObject.put("filters", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            jSONObject3.put("data", jSONArray);
            JSONObject a2 = com.bytedance.framwork.core.e.c.c.a(k.a());
            a2.put(Api.KEY_AID, "44444");
            jSONObject3.put(Api.KEY_HEADER, a2);
            if (k.d()) {
                Log.e("APM-SDK", "tag:" + str + " message:" + str2, aVar);
            }
            a(c, jSONObject3.toString().getBytes());
        } catch (Throwable unused) {
            if (k.d()) {
                Log.e("APM-SDK", "tag:" + str + " message:" + str2, aVar);
            }
        }
    }

    private static void a(String str, byte[] bArr) {
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            if (k.d()) {
                com.bytedance.a.a.c.b.a("APM-SDK", "network unreachable");
                return;
            }
            return;
        }
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            byte[] a2 = g.a(bArr, hashMap);
            HashMap hashMap2 = new HashMap(k.b());
            hashMap2.put(Api.KEY_AID, "44444");
            String a3 = h.a(str, hashMap2);
            if (k.d()) {
                com.bytedance.a.a.c.b.a("APM-SDK", "http request:url:" + a3);
            }
            k.a(a3, hashMap, a2);
        } catch (Throwable th) {
            if (k.d()) {
                th.printStackTrace();
            }
        }
    }

    private static String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        Throwable cause = th.getCause();
        if (cause != null) {
            cause.printStackTrace(printWriter);
            Throwable cause2 = cause.getCause();
            if (cause2 != null) {
                cause2.printStackTrace(printWriter);
            }
        }
        String stringWriter2 = stringWriter.toString();
        printWriter.close();
        return stringWriter2;
    }
}
