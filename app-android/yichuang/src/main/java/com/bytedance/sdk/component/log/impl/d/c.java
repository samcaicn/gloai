package com.bytedance.sdk.component.log.impl.d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.StringEncryptUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventNetApiImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements b<com.bytedance.sdk.component.log.impl.c.a> {
    private Context a;
    private final boolean b = d();
    private final String c = a();
    private long d;
    private int e;

    private static String a(int i) {
        return i != 120 ? i != 160 ? i != 240 ? i != 320 ? i != 480 ? i != 640 ? "mdpi" : "xxxhdpi" : "xxhdpi" : "xhdpi" : "hdpi" : "mdpi" : "ldpi";
    }

    public c(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private String a() {
        com.bytedance.sdk.component.log.impl.h logNetDepend;
        com.bytedance.sdk.component.log.impl.f l = com.bytedance.sdk.component.log.impl.i.d().l();
        if (l != null && (logNetDepend = l.getLogNetDepend()) != null) {
            if (logNetDepend.isTv(this.a)) {
                return "tv";
            }
            if (logNetDepend.isTablet(this.a)) {
                return "android_pad";
            }
        }
        return "android";
    }

    @Override // com.bytedance.sdk.component.log.impl.d.b
    public com.bytedance.sdk.component.log.impl.core.thread.a a(List<com.bytedance.sdk.component.log.impl.c.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.bytedance.sdk.component.log.impl.i.d().l() != null && com.bytedance.sdk.component.log.impl.i.d().l().canUseSDK() && com.bytedance.sdk.component.log.impl.i.d().l().getLogNetDepend() != null && list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (aVar.b() == 3) {
                        arrayList2.add(aVar);
                    } else {
                        arrayList.add(aVar);
                    }
                }
                if (!arrayList.isEmpty()) {
                    JSONObject c = c(arrayList);
                    return a(c(c), b(c), "application/json; charset=utf-8");
                }
                if (!arrayList2.isEmpty()) {
                    return a(b(arrayList2), b(), "application/octet-stream;tt-data=a");
                }
            }
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.log.impl.b.c.b("NetApiImpl", "uploadEvent error" + th.getMessage());
            return new com.bytedance.sdk.component.log.impl.core.thread.a(false, 509, "service_busy", false, PlayerMonitorEvent.LEVEL_ERROR);
        }
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        hashMap.put(UrlUtils.CONTENT_TYPE, "application/octet-stream;tt-data=a");
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.zip.GZIPOutputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.zip.GZIPOutputStream] */
    private byte[] b(List<com.bytedance.sdk.component.log.impl.c.a> list) {
        Exception e;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GZIPOutputStream gZIPOutputStream = null;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Api.KEY_HEADER, c());
            JSONArray jSONArray = new JSONArray();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g());
            }
            jSONObject.put(Api.KEY_V3, jSONArray);
            jSONObject.put(Api.KEY_MAGIC, Api.MSG_MAGIC);
            jSONObject.put(Api.KEY_GEN_TIME, System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        ?? r1 = 8192;
        r1 = 8192;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
        } catch (Throwable th) {
            th = th;
            gZIPOutputStream = r1;
        }
        try {
            try {
                r1 = new GZIPOutputStream(byteArrayOutputStream);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            try {
                r1.write(jSONObject.toString().getBytes());
                r1.close();
                r1 = r1;
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                if (r1 != 0) {
                    r1.close();
                    r1 = r1;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return a.a(byteArray, byteArray.length);
            }
        } catch (Exception e4) {
            r1 = 0;
            e = e4;
        } catch (Throwable th2) {
            th = th2;
            if (gZIPOutputStream != null) {
                try {
                    gZIPOutputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
        byte[] byteArray2 = byteArrayOutputStream.toByteArray();
        return a.a(byteArray2, byteArray2.length);
    }

    private JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.bytedance.sdk.component.log.impl.h logNetDepend = com.bytedance.sdk.component.log.impl.i.d().l().getLogNetDepend();
            jSONObject.put(Api.KEY_DEVICE_ID, logNetDepend.getDid(this.a));
            jSONObject.put(Api.KEY_SDK_VERSION, logNetDepend.getAdSDKVersionName());
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("resolution", logNetDepend.getScreenHeight(this.a) + "x" + logNetDepend.getScreenWidth(this.a));
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("timezone", e());
            jSONObject.put("access", logNetDepend.getNetworkTypeString(this.a));
            jSONObject.put(Api.KEY_OPEN_UDID, logNetDepend.getAndroidId(this.a));
            jSONObject.put(Api.KEY_AID, logNetDepend.getAid());
            jSONObject.put("display_name", logNetDepend.getInnerAppName());
            jSONObject.put(Api.KEY_APP_VERSION, logNetDepend.getAppVersion());
            jSONObject.put("package", logNetDepend.getPackageName());
            jSONObject.put("region", Locale.getDefault().getCountry());
            jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
            jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
            jSONObject.put("rom", logNetDepend.getRom());
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            ArrayList<String> signInfo = logNetDepend.getSignInfo(this.a, StringEncryptUtils.MD5);
            if (signInfo != null && !signInfo.isEmpty()) {
                jSONObject.put(Api.KEY_SIG_HASH, Build.MANUFACTURER);
            }
            jSONObject.put("display_density", a(logNetDepend.getDensityDpi(this.a)));
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("density_dpi", logNetDepend.getDensityDpi(this.a));
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("build_serial", logNetDepend.getBuildSerial(this.a));
            jSONObject.put(Api.KEY_VERSION_CODE, logNetDepend.getVersionCode());
            jSONObject.put("udid", logNetDepend.getImei(this.a));
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("oaid", logNetDepend.getOAID());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private Map<String, String> b(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put(UrlUtils.CONTENT_TYPE, "application/json; charset=utf-8");
        if (e(jSONObject)) {
            hashMap.put("Content-Encoding", "union_sdk_encode");
        }
        return hashMap;
    }

    private static byte[] c(JSONObject jSONObject) {
        try {
            return jSONObject == null ? new byte[0] : jSONObject.toString().getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    private com.bytedance.sdk.component.log.impl.core.thread.a a(byte[] bArr, Map<String, String> map, String str) {
        int i;
        boolean z;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str2 = PlayerMonitorEvent.LEVEL_ERROR;
        try {
            com.bytedance.sdk.component.log.impl.f l = com.bytedance.sdk.component.log.impl.i.d().l();
            com.bytedance.sdk.component.log.impl.h logNetDepend = l.getLogNetDepend();
            h providerPostExecutor = logNetDepend.providerPostExecutor();
            providerPostExecutor.setUrl(logNetDepend.getAppLogUrl());
            if (map2 != null) {
                Iterator<Map.Entry<String, String>> it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    providerPostExecutor.addHeader((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            providerPostExecutor.setRequestBody(str, bArr);
            providerPostExecutor.addHeader("User-Agent", l.getWebViewUA());
            g execute = providerPostExecutor.execute();
            boolean d = (execute == null || !execute.isSuccess() || TextUtils.isEmpty(execute.getBody())) ? false : d(new JSONObject(execute.getBody()));
            String str3 = "error unknown";
            if (execute != null) {
                i = execute.getCode();
                if (execute.getHeaders() != null) {
                    str2 = (String) ZeusTransformUtils.preCheckCast(execute.getHeaders().get("x-tt-logid"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
            } else {
                i = 0;
            }
            if (d || i != 200) {
                if (execute != null && execute.getMessage() != null) {
                    str3 = execute.getMessage();
                }
                z = false;
            } else {
                str3 = "server say not success";
                z = true;
            }
            b(bArr, map2, str);
            return new com.bytedance.sdk.component.log.impl.core.thread.a(d, i, str3, z, str2);
        } catch (Throwable th) {
            com.bytedance.sdk.component.log.impl.b.c.b("NetApiImpl", "uploadEvent error" + th.getMessage());
            return new com.bytedance.sdk.component.log.impl.core.thread.a(false, 509, "service_busy", false, str2);
        }
    }

    private void b(byte[] bArr, Map<String, String> map, String str) {
        com.bytedance.sdk.component.log.impl.f l;
        com.bytedance.sdk.component.log.impl.h logNetDepend;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bArr == null || bArr.length == 0 || (l = com.bytedance.sdk.component.log.impl.i.d().l()) == null || (logNetDepend = l.getLogNetDepend()) == null || !logNetDepend.isReportEt()) {
            return;
        }
        h providerPostExecutor = logNetDepend.providerPostExecutor();
        providerPostExecutor.setUrl(logNetDepend.getETAppLogUrl());
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                providerPostExecutor.addHeader((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        providerPostExecutor.setRequestBody(str, bArr);
        providerPostExecutor.addHeader("User-Agent", l.getWebViewUA());
        providerPostExecutor.enqueue(new e() { // from class: com.bytedance.sdk.component.log.impl.d.c.1
            @Override // com.bytedance.sdk.component.log.impl.d.e
            public void a(f fVar, g gVar) {
                g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (gVar2 != null && gVar2.isSuccess()) {
                    com.bytedance.sdk.component.log.impl.b.c.a("NetApiImpl", "onResponse: " + gVar2.getBody());
                    return;
                }
                com.bytedance.sdk.component.log.impl.b.c.a("NetApiImpl", "onResponse: NetResponse is null");
            }

            @Override // com.bytedance.sdk.component.log.impl.d.e
            public void a(f fVar, IOException iOException) {
                com.bytedance.sdk.component.log.impl.b.c.a("NetApiImpl", "onFailure: " + iOException.getMessage());
            }
        });
    }

    private boolean d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.d.b
    public com.bytedance.sdk.component.log.impl.core.thread.a a(JSONObject jSONObject) {
        com.bytedance.sdk.component.log.impl.h logNetDepend;
        g execute;
        com.bytedance.sdk.component.log.impl.f l = com.bytedance.sdk.component.log.impl.i.d().l();
        if (l == null || !l.canUseSDK() || jSONObject == null || jSONObject.length() <= 0 || (logNetDepend = l.getLogNetDepend()) == null) {
            return null;
        }
        JSONObject encryptBodyWithCBC = logNetDepend.encryptBodyWithCBC(jSONObject);
        h providerPostExecutor = logNetDepend.providerPostExecutor();
        providerPostExecutor.setUrl(logNetDepend.getStatsLogUrl());
        providerPostExecutor.setJson(encryptBodyWithCBC.toString());
        providerPostExecutor.addHeader("User-Agent", l.getWebViewUA());
        boolean z = false;
        int i = 0;
        String str = "error unknown";
        boolean z2 = false;
        try {
            execute = providerPostExecutor.execute();
        } catch (Throwable unused) {
        }
        if (execute == null) {
            return new com.bytedance.sdk.component.log.impl.core.thread.a(false, 0, "error unknown", false, "ignore");
        }
        if (execute.isSuccess() && !TextUtils.isEmpty(execute.getBody())) {
            JSONObject jSONObject2 = new JSONObject(execute.getBody());
            int optInt = jSONObject2.optInt("code", -1);
            str = jSONObject2.optString("data", "");
            z = optInt == 20000;
            if (optInt == 60005) {
                z2 = true;
            }
        }
        i = execute.getCode();
        if (!execute.isSuccess()) {
            str = execute.getMessage();
        }
        return new com.bytedance.sdk.component.log.impl.core.thread.a(z, i, str, z2, "ignore");
    }

    private JSONObject c(List<com.bytedance.sdk.component.log.impl.c.a> list) {
        com.bytedance.sdk.component.log.impl.h logNetDepend;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            a((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            jSONObject.put(Api.KEY_HEADER, f());
            JSONArray jSONArray = new JSONArray();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g());
            }
            jSONObject.put(Api.KEY_V1, jSONArray);
            jSONObject.put(Api.KEY_GEN_TIME, System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.component.log.impl.f l = com.bytedance.sdk.component.log.impl.i.d().l();
        if (l == null || (logNetDepend = l.getLogNetDepend()) == null) {
            return jSONObject;
        }
        JSONObject encryptBodyWithCBC = logNetDepend.encryptBodyWithCBC(jSONObject);
        return !e(encryptBodyWithCBC) ? jSONObject : encryptBodyWithCBC;
    }

    private void a(com.bytedance.sdk.component.log.impl.c.a aVar) {
        com.bytedance.sdk.component.log.impl.f l;
        com.bytedance.sdk.component.log.impl.h logNetDepend;
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null || (l = com.bytedance.sdk.component.log.impl.i.d().l()) == null || (logNetDepend = l.getLogNetDepend()) == null) {
            return;
        }
        String optString = aVar2.g().optString("log_extra", "");
        long extraUserId = logNetDepend.getExtraUserId(optString);
        int extraUt = logNetDepend.getExtraUt(optString);
        if (extraUserId == 0) {
            extraUserId = this.d;
        }
        this.d = extraUserId;
        if (extraUt == 0) {
            extraUt = this.e;
        }
        this.e = extraUt;
    }

    private static boolean d() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static int e() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    @JProtect
    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.bytedance.sdk.component.log.impl.f l = com.bytedance.sdk.component.log.impl.i.d().l();
            com.bytedance.sdk.component.log.impl.h logNetDepend = l.getLogNetDepend();
            jSONObject.put(BaseHttpRequestInfo.KEY_USER_AGENT, l.getWebViewUA());
            jSONObject.put("udid", logNetDepend.getImei(this.a));
            jSONObject.put("mc", logNetDepend.getMacAddress());
            jSONObject.put(Api.KEY_OPEN_UDID, logNetDepend.getAndroidId(this.a));
            jSONObject.put("oaid", logNetDepend.getOAID());
            jSONObject.put("ad_sdk_version", logNetDepend.getAdSDKVersionName());
            jSONObject.put("plugin_version", logNetDepend.getPluginVersionName());
            jSONObject.put("is_plugin", logNetDepend.isPlugin());
            jSONObject.put("sim_op", logNetDepend.getSimOp(this.a));
            jSONObject.put("root", this.b ? 1 : 0);
            jSONObject.put("timezone", e());
            jSONObject.put("access", logNetDepend.getNetworkTypeString(this.a));
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.c);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("resolution", logNetDepend.getScreenHeight(this.a) + "x" + logNetDepend.getScreenWidth(this.a));
            jSONObject.put("display_density", a(logNetDepend.getDensityDpi(this.a)));
            jSONObject.put("density_dpi", logNetDepend.getDensityDpi(this.a));
            jSONObject.put(Api.KEY_DEVICE_ID, logNetDepend.getDid(this.a));
            jSONObject.put(Api.KEY_AID, logNetDepend.getAid());
            jSONObject.put("rom", logNetDepend.getRom());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("build_serial", logNetDepend.getBuildSerial(this.a));
            jSONObject.put("ut", this.e);
            jSONObject.put(Api.KEY_UID, this.d);
            jSONObject.put("locale_language", logNetDepend.getLocalLanguage());
            jSONObject.put("screen_bright", Math.ceil(logNetDepend.getScreenBright() * 10.0f) / 10.0d);
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.sdk.component.log.impl.i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            jSONObject.put("is_screen_off", logNetDepend.isScreenOn() ? 0 : 1);
            if (context != null) {
                jSONObject.put("download_channel", logNetDepend.getAppChannel(context));
            }
            if (logNetDepend.getScreenShotTime() > 0) {
                jSONObject.put("screenshot_time", String.valueOf(logNetDepend.getScreenShotTime()));
            }
            jSONObject.put("mnc", logNetDepend.getMNC());
            jSONObject.put("mcc", logNetDepend.getMCC());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private boolean e(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }
}
