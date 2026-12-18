package glide.h_.b.a.b.h;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.framwork.core.apm.SDKMonitorUtils;
import glide.h_.b.a.c.a;
import java.net.URL;
import java.util.List;
import org.json.JSONObject;

/* compiled from: DefaultLogSendImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements glide.h_.b.a.b.h.b {
    public glide.h_.b.a.c.a a;
    public volatile long b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1321c;

    /* renamed from: d, reason: collision with root package name */
    public int f1322d;

    /* renamed from: e, reason: collision with root package name */
    public String f1323e;

    /* renamed from: f, reason: collision with root package name */
    public int f1324f;
    public volatile long g;
    public volatile long h;
    public String i;
    public boolean j = true;

    /* compiled from: DefaultLogSendImpl.java */
    /* renamed from: glide.h_.b.a.b.h.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0072a extends a.AbstractC0075a {
        public final /* synthetic */ String a;

        public C0072a(String str) {
            this.a = str;
        }

        @Override // glide.h_.b.a.c.a.b
        public String a() {
            return this.a + "sdk_monitor";
        }

        @Override // glide.h_.b.a.c.a.b
        public List<String> b() {
            return glide.h_.b.a.b.f.c_.b(this.a, "sdk_monitor");
        }

        @Override // glide.h_.b.a.c.a.b
        public int c() {
            return glide.h_.b.a.b.f.c_.f(this.a);
        }

        @Override // glide.h_.b.a.c.a.b
        public long d() {
            return glide.h_.b.a.b.f.c_.g(this.a);
        }

        @Override // glide.h_.b.a.c.a.b
        public String e() {
            List<String> b;
            if (TextUtils.isEmpty(a.this.i) || (b = b()) == null || b.size() <= 0) {
                return null;
            }
            try {
                return "https://" + a.this.i + new URL(b.get(0)).getPath();
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* compiled from: DefaultLogSendImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements a.c {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // glide.h_.b.a.c.a.c
        public boolean a() {
            return glide.h_.b.a.b.f.c_.h(this.a);
        }

        @Override // glide.h_.b.a.c.a.c
        public long b() {
            return a.this.r();
        }

        @Override // glide.h_.b.a.c.a.c
        public boolean c() {
            return a.this.f1321c;
        }
    }

    /* compiled from: DefaultLogSendImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c extends glide.h_.b.a.c.a {
        public final /* synthetic */ String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, a.b bVar, a.c cVar, String str) {
            super(context, bVar, cVar);
            this.g = str;
        }

        @Override // glide.h_.b.a.c.a
        public boolean e(String str, byte[] bArr) {
            int i;
            JSONObject jSONObject;
            if (d.a(this.g) != null) {
                e sendLog = d.a(this.g).sendLog(str, bArr);
                a.this.k(null);
                if (sendLog == null || (i = sendLog.a) <= 0) {
                    a.this.f();
                    a.this.f1321c = true;
                } else {
                    a aVar = a.this;
                    aVar.f1321c = false;
                    if (i == 200 && (jSONObject = sendLog.b) != null) {
                        if ("success".equals(jSONObject.opt("message"))) {
                            a.this.i();
                            String optString = sendLog.b.optString("redirect");
                            long optLong = sendLog.b.optLong("delay");
                            if (!TextUtils.isEmpty(optString)) {
                                a.this.k(optString);
                            }
                            if (optLong > 0) {
                                a.this.c(optLong);
                            }
                            return true;
                        }
                        boolean equals = "drop data".equals(sendLog.b.opt("message"));
                        boolean equals2 = "drop all data".equals(sendLog.b.opt("message"));
                        String optString2 = sendLog.b.optString("redirect");
                        long optLong2 = sendLog.b.optLong("delay");
                        if (!TextUtils.isEmpty(optString2)) {
                            a.this.k(optString2);
                        }
                        if (optLong2 > 0) {
                            a.this.c(optLong2);
                        }
                        if (equals) {
                            a.this.l();
                        } else {
                            a.this.n();
                        }
                        if (equals2) {
                            a.this.p();
                        }
                        return false;
                    }
                    if (500 <= i && i <= 600) {
                        aVar.b();
                        return false;
                    }
                }
            }
            return false;
        }
    }

    public a(Context context, String str) {
        this.f1323e = str;
        this.a = new c(context.getApplicationContext(), new C0072a(str), new b(str), str);
    }

    public final void b() {
        if (this.j) {
            int i = this.f1322d;
            if (i == 0) {
                this.b = 300000L;
                this.f1322d++;
            } else if (i == 1) {
                this.b = 900000L;
                this.f1322d++;
            } else if (i == 2) {
                this.b = 1800000L;
                this.f1322d++;
            } else {
                this.b = 1800000L;
                this.f1322d++;
            }
            SDKMonitorUtils.getInstance(this.f1323e).setCollectDelay(this.b);
        }
    }

    public final void c(long j) {
        if (this.j) {
            this.h = j * 1000;
            SDKMonitorUtils.getInstance(this.f1323e).setCollectDelay(this.h);
        }
    }

    public final void f() {
        if (this.j) {
            int i = this.f1324f;
            if (i == 0) {
                this.g = 30000L;
                this.f1324f++;
            } else if (i == 1) {
                this.g = 60000L;
                this.f1324f++;
            } else if (i == 2) {
                this.g = 120000L;
                this.f1324f++;
            } else if (i == 3) {
                this.g = 240000L;
                this.f1324f++;
            } else {
                this.g = 300000L;
                this.f1324f++;
            }
            SDKMonitorUtils.getInstance(this.f1323e).setCollectDelay(this.g);
        }
    }

    public void h(String str) {
        this.a.h(str);
    }

    public final void i() {
        if (this.j) {
            SDKMonitorUtils.getInstance(this.f1323e).restoreCollectDelay();
            SDKMonitorUtils.getInstance(this.f1323e).setStopCollect(false);
            this.f1322d = 0;
            this.b = 0L;
            this.f1324f = 0;
            this.g = 0L;
            this.h = 0L;
        }
    }

    public final void k(String str) {
        if (this.j) {
            this.i = str;
        }
    }

    public final void l() {
        if (this.j) {
            b();
            SDKMonitorUtils.getInstance(this.f1323e).setStopCollect(true);
        }
    }

    public final void n() {
        if (this.j) {
            SDKMonitorUtils.getInstance(this.f1323e).setStopCollect(false);
        }
    }

    public final void p() {
        if (this.j) {
            b();
            SDKMonitorUtils.getInstance(this.f1323e).setStopCollect(true);
            SDKMonitorUtils.getInstance(this.f1323e).deleteAllLogs();
            SDKMonitorUtils.getInstance(this.f1323e).dropAllData();
        }
    }

    public final long r() {
        if (!this.j) {
            return 0L;
        }
        long j = this.b > this.g ? this.b : this.g;
        return j > this.h ? j : this.h;
    }

    @Override // glide.h_.b.a.b.h.b
    public boolean a(String str) {
        return this.a.d(str);
    }
}
