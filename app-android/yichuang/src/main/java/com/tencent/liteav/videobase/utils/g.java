package com.tencent.liteav.videobase.utils;

import android.os.SystemClock;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class g {
    private final String a;
    private final int b;
    private long d;
    private long e;
    private long f;
    private final a g;
    private final com.tencent.liteav.base.b.a c = new com.tencent.liteav.base.b.a(3000);
    private double h = 0.0d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a {
        void a(double d);
    }

    public g(String str, int i, a aVar) {
        this.a = str + "(" + hashCode() + ")";
        this.b = (int) Math.max((long) i, TimeUnit.SECONDS.toMillis(1L));
        b();
        this.g = aVar;
    }

    public final void a() {
        this.d++;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f;
        if (j == 0) {
            this.f = SystemClock.elapsedRealtime();
            return;
        }
        if (elapsedRealtime - j >= this.b) {
            this.h = (((float) (this.d - this.e)) * 1000.0f) / ((float) (elapsedRealtime - j));
            if (this.c.a()) {
                LiteavLog.i("FpsCalculate", "meter name:" + this.a + " fps:" + this.h);
            }
            this.f = elapsedRealtime;
            this.e = this.d;
            a aVar = this.g;
            if (aVar != null) {
                aVar.a(this.h);
            }
        }
    }

    public final void b() {
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
    }
}
