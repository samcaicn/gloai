package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.OplusTelephonyConstant;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import f.c.b.a.i;
import f.c.b.a.j;
import f.c.b.c.a;
import f.c.b.c.c;
import f.c.b.h.b;
import f.c.b.j.d;
import f.c.b.j.e;
import f.c.b.j.l;
import f.c.b.j.n;
import f.c.b.k.a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class AuthTask {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f9260c = e.class;

    /* renamed from: a, reason: collision with root package name */
    public Activity f9261a;

    /* renamed from: b, reason: collision with root package name */
    public a f9262b;

    public AuthTask(Activity activity) {
        this.f9261a = activity;
        b.a().b(this.f9261a, c.f());
        f.c.b.a.k.a.a(activity);
        this.f9262b = new a(activity, "去支付宝授权");
    }

    public final e.a a() {
        return new f.c.b.a.a(this);
    }

    public synchronized String auth(String str, boolean z) {
        String f2;
        Activity activity;
        if (z) {
            f();
        }
        b.a().b(this.f9261a, c.f());
        f2 = j.f();
        i.b("");
        try {
            try {
                f2 = b(this.f9261a, str);
                f.c.b.c.a.l().b(this.f9261a);
                g();
                activity = this.f9261a;
            } catch (Exception e2) {
                d.b(e2);
                f.c.b.c.a.l().b(this.f9261a);
                g();
                activity = this.f9261a;
            }
            f.c.b.a.k.a.g(activity, str);
        } finally {
        }
        return f2;
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        return l.c(auth(str, z));
    }

    public final String b(Activity activity, String str) {
        String a2 = new f.c.b.h.a(this.f9261a).a(str);
        List<a.C0858a> k2 = f.c.b.c.a.l().k();
        if (!f.c.b.c.a.l().f77145f || k2 == null) {
            k2 = i.f77120d;
        }
        if (!n.r(this.f9261a, k2)) {
            f.c.b.a.k.a.c("biz", "LogCalledH5", "");
            return e(activity, a2);
        }
        String d2 = new e(activity, a()).d(a2);
        if (!TextUtils.equals(d2, "failed") && !TextUtils.equals(d2, "scheme_failed")) {
            return TextUtils.isEmpty(d2) ? j.f() : d2;
        }
        f.c.b.a.k.a.c("biz", "LogBindCalledH5", "");
        return e(activity, a2);
    }

    public final String c(f.c.b.g.a aVar) {
        String[] f2 = aVar.f();
        Bundle bundle = new Bundle();
        bundle.putString("url", f2[0]);
        Intent intent = new Intent(this.f9261a, (Class<?>) H5AuthActivity.class);
        intent.putExtras(bundle);
        this.f9261a.startActivity(intent);
        Object obj = f9260c;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
                return j.f();
            }
        }
        String a2 = j.a();
        return TextUtils.isEmpty(a2) ? j.f() : a2;
    }

    public final String e(Activity activity, String str) {
        k kVar;
        f();
        try {
            try {
                try {
                    List<f.c.b.g.a> a2 = f.c.b.g.a.a(new f.c.b.f.f.a().b(activity, str).c().optJSONObject(HotsoonAd.AdType.TYPE_FORM).optJSONObject("onload"));
                    g();
                    for (int i2 = 0; i2 < a2.size(); i2++) {
                        if (a2.get(i2).d() == com.alipay.sdk.protocol.a.WapPay) {
                            String c2 = c(a2.get(i2));
                            g();
                            return c2;
                        }
                    }
                } catch (IOException e2) {
                    k b2 = k.b(k.NETWORK_ERROR.a());
                    f.c.b.a.k.a.f(OplusTelephonyConstant.APN_TYPE_NET, e2);
                    g();
                    kVar = b2;
                }
            } catch (Throwable th) {
                f.c.b.a.k.a.d("biz", "H5AuthDataAnalysisError", th);
            }
            g();
            kVar = null;
            if (kVar == null) {
                kVar = k.b(k.FAILED.a());
            }
            return j.b(kVar.a(), kVar.b(), "");
        } catch (Throwable th2) {
            g();
            throw th2;
        }
    }

    public final void f() {
        f.c.b.k.a aVar = this.f9262b;
        if (aVar != null) {
            aVar.e();
        }
    }

    public final void g() {
        f.c.b.k.a aVar = this.f9262b;
        if (aVar != null) {
            aVar.g();
        }
    }
}
