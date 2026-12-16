package com.ss.avframework.livestreamv2.j;

import android.os.Handler;
import com.ss.avframework.livestreamv2.h;
import com.ss.avframework.livestreamv2.i;
import com.ss.avframework.livestreamv2.j;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: PerfAwareFpsStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private static final String a = "b";
    private final WeakReference<h> b;
    private final Handler c;

    /* renamed from: g, reason: collision with root package name */
    private Runnable f856g;
    private final com.ss.avframework.livestreamv2.sdkparams.h i;
    private int l;

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList<Double> f853d = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList<a> f854e = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    private final j f855f = new j();
    private final int h = 3;
    private final int k = 15;
    private final StringBuilder m = new StringBuilder();
    private final int j = b();

    public b(h hVar, Handler handler) {
        this.b = new WeakReference<>(hVar);
        this.i = hVar.p().A();
        this.c = handler;
        Runnable runnable = new Runnable() { // from class: com.ss.avframework.livestreamv2.j.-$$Lambda$b$zGnsGPoe3SR_lT0jqKv8TFE9SlY
            @Override // java.lang.Runnable
            public final void run() {
                b.this.h();
            }
        };
        this.f856g = runnable;
        handler.postDelayed(runnable, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        if (this.b.get() == null || !this.i.be || this.j <= 15) {
            return;
        }
        c();
        this.c.postDelayed(this.f856g, 3000L);
    }

    public void a() {
        this.c.removeCallbacks(this.f856g);
    }

    private int b() {
        return this.i.l;
    }

    private void c() {
        int b = b();
        if (b != this.l) {
            f();
            this.l = b;
        }
        h hVar = (h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite");
        if (hVar == null || !hVar.b(this.f855f)) {
            return;
        }
        a(this.f855f.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PerfAwareFpsStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        double a;
        int b;
        int c;

        private a() {
        }
    }

    private void a(double d2) {
        this.f853d.add(Double.valueOf(d2));
        if (((h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite")) == null || this.f853d.size() < 20) {
            return;
        }
        a aVar = new a();
        aVar.c = this.f853d.size();
        double d3 = 0.0d;
        this.m.setLength(0);
        this.m.append("fps of last 1 minute: ");
        Iterator<Double> it = this.f853d.iterator();
        while (it.hasNext()) {
            Double d4 = (Double) ZeusTransformUtils.preCheckCast(it.next(), Double.class, "com.byted.broadcast.lite");
            StringBuilder sb = this.m;
            sb.append((int) a(d4.doubleValue(), 0));
            sb.append(' ');
            d3 += d4.doubleValue();
            if (d4.doubleValue() < b() - 3) {
                aVar.b++;
            }
        }
        aVar.a = d3 / this.f853d.size();
        StringBuilder sb2 = this.m;
        sb2.append(". Summary: average ");
        sb2.append(a(aVar.a, 2));
        sb2.append(", low_fps/total ");
        sb2.append(aVar.b);
        sb2.append('/');
        sb2.append(aVar.c);
        AVLog.f(a, this.m.toString());
        this.f853d.clear();
        a(aVar);
    }

    private void a(a aVar) {
        boolean z;
        this.f854e.add(aVar);
        while (this.f854e.size() > 10) {
            this.f854e.remove(0);
        }
        h hVar = (h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite");
        int b = b();
        if (hVar != null && this.f854e.size() >= 3 && b > 15) {
            double[] dArr = {0.1d, 0.3d, 0.6d};
            double d2 = 0.0d;
            double d3 = 0.0d;
            double d4 = 0.0d;
            int i = 0;
            for (int i2 = 3; i < i2; i2 = 3) {
                d4 += ((a) ZeusTransformUtils.preCheckCast(this.f854e.get((r15.size() - 3) + i), a.class, "com.byted.broadcast.lite")).a * dArr[i];
                d2 += r6.b * dArr[i];
                d3 += r6.c * dArr[i];
                i++;
            }
            double d5 = d2 / d3;
            this.m.setLength(0);
            StringBuilder sb = this.m;
            sb.append("Summaries of last 3 minutes: weightedAvgPreviewFps ");
            sb.append(a(d4, 2));
            sb.append(", lowPreviewFpsRatio ");
            sb.append(a(d5, 2));
            AVLog.f(a, this.m.toString());
            if (d4 < b - 2 || d5 > 0.5d) {
                d();
                return;
            }
        }
        if (hVar == null || this.f854e.size() < 10 || b >= this.j) {
            return;
        }
        int size = this.f854e.size() - 1;
        while (size >= this.f854e.size() - 10 && size >= 0) {
            if (((a) ZeusTransformUtils.preCheckCast(this.f854e.get(size), a.class, "com.byted.broadcast.lite")).a + 0.2d < b) {
                z = false;
                break;
            }
            size--;
        }
        z = true;
        if (z) {
            e();
            return;
        }
        int size2 = (this.f854e.size() - size) - 1;
        while (this.f854e.size() >= 3 && this.f854e.size() >= size2) {
            this.f854e.remove(0);
        }
    }

    private void d() {
        int b = b();
        int i = ((b - 1) / 5) * 5;
        if (i >= b) {
            return;
        }
        int max = Math.max(i, 15);
        this.m.setLength(0);
        StringBuilder sb = this.m;
        sb.append("downgrade fps: ");
        sb.append(b);
        sb.append(" -> ");
        sb.append(max);
        AVLog.g(a, this.m.toString());
        a(b, max, "performance");
    }

    private void e() {
        int b = b();
        int i = ((b / 5) + 1) * 5;
        if (i <= b) {
            return;
        }
        int min = Math.min(i, this.j);
        this.m.setLength(0);
        StringBuilder sb = this.m;
        sb.append("upgrade fps: ");
        sb.append(min);
        sb.append(" -> ");
        sb.append(min);
        AVLog.g(a, this.m.toString());
        a(b, min, "performance");
    }

    private void a(int i, int i2, String str) {
        h hVar = (h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite");
        if (hVar != null) {
            TEBundle tEBundle = new TEBundle();
            tEBundle.a("fps", i2);
            if (hVar.p().aX()) {
                tEBundle.a("maxFps", i2);
            }
            hVar.a(tEBundle);
            hVar.b(i, i2, str);
            tEBundle.a();
            f();
            this.l = i2;
        }
    }

    private double a(double d2, int i) {
        int i2 = 1;
        while (true) {
            int i3 = i - 1;
            if (i <= 0) {
                return (Math.round(d2 * r0) * 1.0d) / i2;
            }
            i2 *= 10;
            i = i3;
        }
    }

    private void f() {
        this.f853d.clear();
        this.f854e.clear();
    }

    public int a(boolean z) {
        int i;
        int i2 = -1;
        if (((h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite")) != null && this.i.bf) {
            this.m.setLength(0);
            StringBuilder sb = this.m;
            sb.append("fallback: ");
            sb.append(z);
            sb.append(", fps: ");
            int b = b();
            if (z) {
                i = g();
                if (b > i) {
                    StringBuilder sb2 = this.m;
                    sb2.append(b);
                    sb2.append(" -> ");
                    sb2.append(i);
                    a(b, i, "interact");
                    i2 = i;
                }
                AVLog.g(a, this.m.toString());
            } else {
                if (b != this.j) {
                    StringBuilder sb3 = this.m;
                    sb3.append(b);
                    sb3.append(" -> ");
                    sb3.append(this.j);
                    a(b, this.j, "interact");
                    i = this.j;
                    i2 = i;
                }
                AVLog.g(a, this.m.toString());
            }
        }
        return i2;
    }

    private int g() {
        JSONObject jSONObject = this.i.bg;
        if (jSONObject == null) {
            return 15;
        }
        i p = this.b.get() != null ? ((h) ZeusTransformUtils.preCheckCast(this.b.get(), h.class, "com.byted.broadcast.lite")).p() : null;
        if (p == null) {
            return 15;
        }
        int V = p.V() * p.W();
        int[] iArr = {2073600, 921600, 518400, 414720};
        String[] strArr = {"1080P", "720P", "540P", "480P"};
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= 4 || i2 >= 4) {
                break;
            }
            if (V >= (iArr[i2] * 9) / 10) {
                i = jSONObject.optInt(strArr[i2]);
                break;
            }
            i2++;
        }
        if (i > 0) {
            return i;
        }
        return 15;
    }
}
