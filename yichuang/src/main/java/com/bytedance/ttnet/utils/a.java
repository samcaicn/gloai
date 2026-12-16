package com.bytedance.ttnet.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile boolean a = false;
    private static List<b> b = new ArrayList();
    private static ReentrantReadWriteLock c;
    private static Lock d;
    private static Lock e;

    /* renamed from: com.bytedance.ttnet.utils.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0109a {
        public int a;
        public String b;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        private Pattern a;

        public boolean a(String str) {
            try {
                this.a = Pattern.compile(str);
                return true;
            } catch (PatternSyntaxException e) {
                e.printStackTrace();
                return false;
            }
        }

        public boolean a(URI uri) {
            if (uri == null || TextUtils.isEmpty(uri.getHost()) || this.a == null) {
                return false;
            }
            String host = uri.getHost();
            if (!TextUtils.isEmpty(uri.getPath())) {
                host = host + uri.getPath();
            }
            return this.a.matcher(host).matches();
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        c = reentrantReadWriteLock;
        d = reentrantReadWriteLock.readLock();
        e = c.writeLock();
    }

    public static C0109a a(JSONObject jSONObject) {
        int optInt = jSONObject.optInt("ttnet_response_verify_enabled", -1);
        JSONArray optJSONArray = jSONObject.optJSONArray("ttnet_response_verify");
        String jSONArray = optJSONArray != null ? optJSONArray.toString() : "";
        a(optInt, optJSONArray);
        C0109a c0109a = new C0109a();
        c0109a.a = optInt;
        c0109a.b = jSONArray;
        return c0109a;
    }

    private static String a() {
        return UUID.randomUUID().toString();
    }

    private static void a(int i, JSONArray jSONArray) {
        if (i <= 0) {
            a(false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String optString = jSONArray.optString(i2);
                if (!TextUtils.isEmpty(optString)) {
                    b bVar = new b();
                    if (bVar.a(optString)) {
                        arrayList.add(bVar);
                    }
                }
            }
            a(arrayList);
        }
        a(true);
    }

    public static void a(SharedPreferences sharedPreferences) {
        JSONArray jSONArray;
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i = sharedPreferences2.getInt("ttnet_response_verify_enabled", -1);
        String string = sharedPreferences2.getString("ttnet_response_verify", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            a(i, jSONArray);
        }
        jSONArray = null;
        a(i, jSONArray);
    }

    public static void a(Request request, Response response, HttpRequestInfo httpRequestInfo) throws IOException {
        if (a) {
            if (httpRequestInfo == null) {
                Logger.w("CDN_CACHE_VERIFY", "Req info is null");
            } else {
                b(request, response, httpRequestInfo);
            }
        }
    }

    public static void a(String str, List<Header> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a) {
            b(str, list2);
        }
    }

    public static void a(List<b> list) {
        List<b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            e.lock();
            b = list2;
        } finally {
            e.unlock();
        }
    }

    public static void a(boolean z) {
        a = z;
    }

    private static boolean a(URI uri) {
        try {
            d.lock();
            Iterator<b> it = b.iterator();
            while (it.hasNext()) {
                if (((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(uri)) {
                    d.unlock();
                    return true;
                }
            }
            d.unlock();
            return false;
        } catch (Throwable th) {
            d.unlock();
            throw th;
        }
    }

    private static String b(URI uri) {
        if (a(uri)) {
            return a();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(com.bytedance.retrofit2.client.Request r4, com.bytedance.retrofit2.client.Response r5, com.bytedance.ttnet.http.HttpRequestInfo r6) throws java.io.IOException {
        /*
            java.lang.String r0 = "X-TT-VERIFY-ID"
            com.bytedance.retrofit2.client.Header r1 = r4.getFirstHeader(r0)
            r2 = 0
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.getValue()
            goto Lf
        Le:
            r1 = r2
        Lf:
            com.bytedance.retrofit2.client.Header r0 = r5.getFirstHeader(r0)
            if (r0 == 0) goto L19
            java.lang.String r2 = r0.getValue()
        L19:
            if (r1 == 0) goto L7c
            r0 = 3
            java.lang.String r3 = "CDN_CACHE_VERIFY"
            if (r2 != 0) goto L29
            r5 = 1
            r6.cdnVerifyValue = r5
            java.lang.String r5 = "Cdn cache verify accessible"
        L25:
            com.bytedance.common.utility.Logger.w(r3, r5)
            goto L62
        L29:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L35
            r5 = 2
            r6.cdnVerifyValue = r5
            java.lang.String r5 = "Cdn cache verify success"
            goto L25
        L35:
            r6.cdnVerifyValue = r0
            java.lang.String r1 = "Cdn cache verify fail"
            com.bytedance.common.utility.Logger.w(r3, r1)
            com.bytedance.retrofit2.mime.TypedInput r5 = r5.getBody()     // Catch: java.lang.Throwable -> L48
            java.io.InputStream r5 = r5.in()     // Catch: java.lang.Throwable -> L48
            r5.close()     // Catch: java.lang.Throwable -> L48
            goto L62
        L48:
            r5 = move-exception
            r5.printStackTrace()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Cdn cache verify stream close fail:"
            r1.append(r2)
            java.lang.String r5 = r5.toString()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            goto L25
        L62:
            com.bytedance.ttnet.utils.c$a r5 = com.bytedance.ttnet.utils.c.a()
            if (r5 == 0) goto L6f
            java.lang.String r4 = r4.getUrl()
            r5.a(r4, r6)
        L6f:
            int r4 = r6.cdnVerifyValue
            if (r4 == r0) goto L74
            goto L7c
        L74:
            com.bytedance.frameworks.baselib.network.http.exception.CdnCacheVerifyException r4 = new com.bytedance.frameworks.baselib.network.http.exception.CdnCacheVerifyException
            java.lang.String r5 = "Fail to verify cdn cache"
            r4.<init>(r5)
            throw r4
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.utils.a.b(com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.client.Response, com.bytedance.ttnet.http.HttpRequestInfo):void");
    }

    private static void b(String str, List<Header> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            String b2 = b(URIUtils.safeCreateUri(str));
            if (TextUtils.isEmpty(b2)) {
                return;
            }
            list2.add(new Header("X-TT-VERIFY-ID", b2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
