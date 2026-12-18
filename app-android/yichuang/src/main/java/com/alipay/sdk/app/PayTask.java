package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import glide.c_.b.a.g;
import glide.c_.b.a.h;
import glide.c_.b.a.i;
import glide.c_.b.a.j;
import glide.c_.b.c.a;
import glide.c_.b.c.c;
import glide.c_.b.h.b;
import glide.c_.b.j.d;
import glide.c_.b.j.e;
import glide.c_.b.j.l;
import glide.c_.b.j.n;
import gov.nist.core.Separators;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class PayTask {

    /* renamed from: g, reason: collision with root package name */
    public static final Object f9275g = e.class;

    /* renamed from: h, reason: collision with root package name */
    public static long f9276h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static long f9277i = -1;

    /* renamed from: a, reason: collision with root package name */
    public Activity f9278a;

    /* renamed from: b, reason: collision with root package name */
    public glide.c_.b.k.a f9279b;

    /* renamed from: c, reason: collision with root package name */
    public String f9280c = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: d, reason: collision with root package name */
    public String f9281d = "mclient.alipay.com/service/rest.htm";

    /* renamed from: e, reason: collision with root package name */
    public String f9282e = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: f, reason: collision with root package name */
    public Map<String, a> f9283f = new HashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public String f9284a;

        /* renamed from: b, reason: collision with root package name */
        public String f9285b;

        /* renamed from: c, reason: collision with root package name */
        public String f9286c;

        /* renamed from: d, reason: collision with root package name */
        public String f9287d;

        public a(PayTask payTask) {
            this.f9284a = "";
            this.f9285b = "";
            this.f9286c = "";
            this.f9287d = "";
        }

        public /* synthetic */ a(PayTask payTask, g gVar) {
            this(payTask);
        }

        public String a() {
            return this.f9284a;
        }

        public void b(String str) {
            this.f9284a = str;
        }

        public String c() {
            return this.f9286c;
        }

        public void d(String str) {
            this.f9286c = str;
        }

        public String e() {
            return this.f9285b;
        }

        public void f(String str) {
            this.f9285b = str;
        }

        public String g() {
            return this.f9287d;
        }

        public void h(String str) {
            this.f9287d = str;
        }
    }

    public PayTask(Activity activity) {
        this.f9278a = activity;
        b.a().b(this.f9278a, c.f());
        glide.c_.b.a.k.a.a(activity);
        this.f9279b = new glide.c_.b.k.a(activity, "去支付宝付款");
    }

    public static String f(String str, List<a.C0858a> list, String str2, Activity activity) {
        n.a b2 = n.b(activity, list);
        if (b2 == null || b2.a() || b2.b() || !TextUtils.equals(b2.f77211a.packageName, "hk.alipay.wallet")) {
            return str2;
        }
        d.c("msp", "PayTask:payResult: NOT_LOGIN");
        String valueOf = String.valueOf(str.hashCode());
        Object obj = new Object();
        HashMap<String, Object> hashMap = PayResultActivity.f9272a;
        hashMap.put(valueOf, obj);
        Intent intent = new Intent(activity, (Class<?>) PayResultActivity.class);
        intent.putExtra("orderSuffix", str);
        intent.putExtra("externalPkgName", activity.getPackageName());
        intent.putExtra("phonecashier.pay.hash", valueOf);
        activity.startActivity(intent);
        synchronized (hashMap.get(valueOf)) {
            try {
                d.c("msp", "PayTask:payResult: wait");
                hashMap.get(valueOf).wait();
            } catch (InterruptedException e2) {
                d.c("msp", "PayTask:payResult: InterruptedException:" + ((Object) e2));
                return j.f();
            }
        }
        String str3 = PayResultActivity.a.f9274b;
        d.c("msp", "PayTask:payResult: result:" + str3);
        return str3;
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        synchronized (PayTask.class) {
            try {
                b.a().b(context, c.f());
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - f9276h < glide.c_.b.c.a.l().j()) {
                    return false;
                }
                f9276h = elapsedRealtime;
                glide.c_.b.c.a.l().b(context.getApplicationContext());
                return true;
            } catch (Exception e2) {
                d.b(e2);
                return false;
            }
        }
    }

    public static final String h(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public static boolean l() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f9277i < 3000) {
            return true;
        }
        f9277i = elapsedRealtime;
        return false;
    }

    public final e.a a() {
        return new h(this);
    }

    public final String b(glide.c_.b.g.a aVar) {
        String[] f2 = aVar.f();
        Intent intent = new Intent(this.f9278a, (Class<?>) H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", f2[0]);
        if (f2.length == 2) {
            bundle.putString("cookie", f2[1]);
        }
        intent.putExtras(bundle);
        this.f9278a.startActivity(intent);
        Object obj = f9275g;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException e2) {
                d.b(e2);
                return j.f();
            }
        }
        String a2 = j.a();
        return TextUtils.isEmpty(a2) ? j.f() : a2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        r0 = r6.f();
        r10 = glide.c_.b.a.j.b(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], glide.c_.b.j.n.B(r0[2]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String c(glide.c_.b.g.a r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.c(glide.c_.b.g.a, java.lang.String):java.lang.String");
    }

    public final String d(String str) {
        String a2 = new glide.c_.b.h.a(this.f9278a).a(str);
        if (a2.contains("paymethod=\"expressGateway\"")) {
            return k(a2);
        }
        List<a.C0858a> k2 = glide.c_.b.c.a.l().k();
        if (!glide.c_.b.c.a.l().f77145f || k2 == null) {
            k2 = i.f77120d;
        }
        if (!n.r(this.f9278a, k2)) {
            glide.c_.b.a.k.a.c("biz", "LogCalledH5", "");
            return k(a2);
        }
        e eVar = new e(this.f9278a, a());
        String d2 = eVar.d(a2);
        eVar.g();
        if (TextUtils.equals(d2, "failed") || TextUtils.equals(d2, "scheme_failed")) {
            glide.c_.b.a.k.a.c("biz", "LogBindCalledH5", "");
            return k(a2);
        }
        if (TextUtils.isEmpty(d2)) {
            return j.f();
        }
        if (!d2.contains("{\"isLogin\":\"false\"}")) {
            return d2;
        }
        glide.c_.b.a.k.a.c("biz", "LogHkLoginByIntent", "");
        return f(a2, k2, d2, this.f9278a);
    }

    public void dismissLoading() {
        glide.c_.b.k.a aVar = this.f9279b;
        if (aVar != null) {
            aVar.g();
            this.f9279b = null;
        }
    }

    public final String e(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00dc, code lost:
    
        if (r9.startsWith("http://" + r16.f9281d) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0179, code lost:
    
        if (r9.startsWith("http://" + r16.f9282e) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
    
        if (r9.startsWith("http://" + r16.f9280c) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.lang.String fetchOrderInfoFromH5PayUrl(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 1207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.fetchOrderInfoFromH5PayUrl(java.lang.String):java.lang.String");
    }

    public synchronized String fetchTradeToken() {
        return glide.c_.b.j.i.a(this.f9278a.getApplicationContext());
    }

    public final String g(String str, Map<String, String> map) {
        boolean equals = "9000".equals(map.get("resultStatus"));
        String str2 = map.get("result");
        a remove = this.f9283f.remove(str);
        String[] strArr = new String[2];
        strArr[0] = remove != null ? remove.c() : "";
        strArr[1] = remove != null ? remove.g() : "";
        h(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String h2 = h(n.h("&callBackUrl=\"", Separators.DOUBLE_QUOTE, str2), n.h("&call_back_url=\"", Separators.DOUBLE_QUOTE, str2), n.h("&return_url=\"", Separators.DOUBLE_QUOTE, str2), URLDecoder.decode(n.h("&return_url=", Separators.AND, str2), "utf-8"), URLDecoder.decode(n.h("&callBackUrl=", Separators.AND, str2), "utf-8"), n.h("call_back_url=\"", Separators.DOUBLE_QUOTE, str2));
            if (!TextUtils.isEmpty(h2)) {
                return h2;
            }
        }
        if (remove != null) {
            String a2 = equals ? remove.a() : remove.e();
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        return remove != null ? glide.c_.b.c.a.l().i() : "";
    }

    public String getVersion() {
        return "15.6.5";
    }

    public synchronized glide.c_.b.j.a h5Pay(String str, boolean z) {
        glide.c_.b.j.a aVar;
        aVar = new glide.c_.b.j.a();
        try {
            String[] split = pay(str, z).split(";");
            HashMap hashMap = new HashMap();
            for (String str2 : split) {
                int indexOf = str2.indexOf("={");
                if (indexOf >= 0) {
                    String substring = str2.substring(0, indexOf);
                    hashMap.put(substring, e(str2, substring));
                }
            }
            if (hashMap.containsKey("resultStatus")) {
                aVar.b(hashMap.get("resultStatus"));
            }
            aVar.c(g(str, hashMap));
            if (TextUtils.isEmpty(aVar.a())) {
                glide.c_.b.a.k.a.c("biz", "H5CbUrlEmpty", "");
            }
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("biz", "H5CbEx", th);
            d.b(th);
        }
        return aVar;
    }

    public final void i(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString("client_key");
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
                return;
            }
            glide.c_.b.i.b.a(b.a().c()).c(optString, optString2);
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("biz", "ParserTidClientKeyEx", th);
        }
    }

    public final boolean j(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i2];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (!z) {
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append(Separators.DOUBLE_QUOTE);
            return true;
        }
        sb.append(Separators.AND);
        sb.append(str);
        sb.append("=\"");
        sb.append(str2);
        sb.append(Separators.DOUBLE_QUOTE);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String k(java.lang.String r8) {
        /*
            r7 = this;
            r7.showLoading()
            r0 = 0
            glide.c_.b.f.f_.d r1 = new glide.c_.b.f.f_.d     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            r1.<init>()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            android.app.Activity r2 = r7.f9278a     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            glide.c_.b.f.b r8 = r1.b(r2, r8)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            org.json.JSONObject r8 = r8.c()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            java.lang.String r1 = "end_code"
            java.lang.String r1 = r8.optString(r1, r0)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            java.lang.String r2 = "form"
            org.json.JSONObject r2 = r8.optJSONObject(r2)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            java.lang.String r3 = "onload"
            org.json.JSONObject r2 = r2.optJSONObject(r3)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            java.util.List r2 = glide.c_.b.g.a.a(r2)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            r3 = 0
            r4 = 0
        L2f:
            int r5 = r2.size()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            if (r4 >= r5) goto L4f
            java.lang.Object r5 = r2.get(r4)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            glide.c_.b.g.a r5 = (glide.c_.b.g.a) r5     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            com.alipay.sdk.protocol.a r5 = r5.d()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            com.alipay.sdk.protocol.a r6 = com.alipay.sdk.protocol.a.Update     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            if (r5 != r6) goto L4c
            java.lang.Object r5 = r2.get(r4)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            glide.c_.b.g.a r5 = (glide.c_.b.g.a) r5     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            glide.c_.b.g.a.b(r5)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
        L4c:
            int r4 = r4 + 1
            goto L2f
        L4f:
            r7.i(r8)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            r7.dismissLoading()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
        L55:
            int r8 = r2.size()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            if (r3 >= r8) goto La0
            java.lang.Object r8 = r2.get(r3)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            glide.c_.b.g.a r8 = (glide.c_.b.g.a) r8     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            com.alipay.sdk.protocol.a r4 = r8.d()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            com.alipay.sdk.protocol.a r5 = com.alipay.sdk.protocol.a.WapPay     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            if (r4 != r5) goto L71
            java.lang.String r8 = r7.b(r8)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            r7.dismissLoading()
            return r8
        L71:
            com.alipay.sdk.protocol.a r4 = r8.d()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            com.alipay.sdk.protocol.a r5 = com.alipay.sdk.protocol.a.OpenWeb     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            if (r4 != r5) goto L81
            java.lang.String r8 = r7.c(r8, r1)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L90
            r7.dismissLoading()
            return r8
        L81:
            int r3 = r3 + 1
            goto L55
        L84:
            r8 = move-exception
            glide.c_.b.j.d.b(r8)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = "biz"
            java.lang.String r2 = "H5PayDataAnalysisError"
            glide.c_.b.a.k.a.d(r1, r2, r8)     // Catch: java.lang.Throwable -> Lbe
            goto La0
        L90:
            r8 = move-exception
            com.alipay.sdk.app.k r0 = com.alipay.sdk.app.k.NETWORK_ERROR     // Catch: java.lang.Throwable -> Lbe
            int r0 = r0.a()     // Catch: java.lang.Throwable -> Lbe
            com.alipay.sdk.app.k r0 = com.alipay.sdk.app.k.b(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = "net"
            glide.c_.b.a.k.a.f(r1, r8)     // Catch: java.lang.Throwable -> Lbe
        La0:
            r7.dismissLoading()
            if (r0 != 0) goto Laf
            com.alipay.sdk.app.k r8 = com.alipay.sdk.app.k.FAILED
            int r8 = r8.a()
            com.alipay.sdk.app.k r0 = com.alipay.sdk.app.k.b(r8)
        Laf:
            int r8 = r0.a()
            java.lang.String r0 = r0.b()
            java.lang.String r1 = ""
            java.lang.String r8 = glide.c_.b.a.j.b(r8, r0, r1)
            return r8
        Lbe:
            r8 = move-exception
            r7.dismissLoading()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.k(java.lang.String):java.lang.String");
    }

    public synchronized String pay(String str, boolean z) {
        String str2;
        if (l()) {
            return j.g();
        }
        if (z) {
            showLoading();
        }
        if (str.contains("payment_inst=")) {
            String substring = str.substring(str.indexOf("payment_inst=") + 13);
            int indexOf = substring.indexOf(38);
            if (indexOf > 0) {
                substring = substring.substring(0, indexOf);
            }
            i.b(substring.replaceAll(Separators.DOUBLE_QUOTE, "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            i.b("");
        }
        if (str.contains("service=alipay.acquire.mr.ord.createandpay")) {
            glide.c_.b.b.a_.f77138c = true;
        }
        if (glide.c_.b.b.a_.f77138c) {
            if (str.startsWith("https://wappaygw.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://wappaygw.alipay.com/home/exterfaceAssign.htm?") + 53);
            } else if (str.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://mclient.alipay.com/home/exterfaceAssign.htm?") + 52);
            }
        }
        try {
            str2 = d(str);
            glide.c_.b.j.i.c(this.f9278a.getApplicationContext(), str2);
        } catch (Throwable th) {
            try {
                String f2 = j.f();
                d.b(th);
                glide.c_.b.c.a.l().b(this.f9278a.getApplicationContext());
                dismissLoading();
                glide.c_.b.a.k.a.g(this.f9278a.getApplicationContext(), str);
                str2 = f2;
            } finally {
                glide.c_.b.c.a.l().b(this.f9278a.getApplicationContext());
                dismissLoading();
                glide.c_.b.a.k.a.g(this.f9278a.getApplicationContext(), str);
            }
        }
        return str2;
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            new Thread(new g(this, fetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        return l.c(pay(str, z));
    }

    public void showLoading() {
        glide.c_.b.k.a aVar = this.f9279b;
        if (aVar != null) {
            aVar.e();
        }
    }
}
