package com.bytedance.ies.xelement.bytedlottie;

import kotlin.Metadata;
import kotlin.collections.j;

/* compiled from: FpsMeter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/bytedance/ies/xelement/bytedlottie/FpsMeter;", "", "()V", "count", "", "getCount", "()I", "setCount", "(I)V", "currentMean", "", "getCurrentMean", "()D", "setCurrentMean", "(D)V", "framePeriods", "", "getFramePeriods", "()[J", "index", "getIndex", "setIndex", "lastMilliTime", "", "getLastMilliTime", "()J", "setLastMilliTime", "(J)V", "avg", "", "beat", "", "flush", "x-element-bdlottie_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.bytedlottie.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class FpsMeter {
    private long a;
    private final long[] b = new long[100];
    private int c;
    private int d;
    private double e;

    public final void a() {
        this.a = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0.0d;
    }

    public final void b() {
        long nanoTime = System.nanoTime();
        long j = this.a;
        if (j != 0) {
            long[] jArr = this.b;
            int i = this.c;
            jArr[i] = nanoTime - j;
            this.c = i + 1;
            this.d++;
        }
        this.a = nanoTime;
        int i2 = this.c;
        long[] jArr2 = this.b;
        if (i2 == jArr2.length) {
            if (!(jArr2.length == 0)) {
                double d = 0.0d;
                int length = jArr2.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    d += jArr2[i3];
                    this.b[i4] = 0;
                    i3++;
                    i4++;
                }
                double d2 = this.e;
                this.e = ((d2 * (r3 - this.c)) + d) / this.d;
                this.c = 0;
            }
        }
    }

    public final float c() {
        double d = this.e;
        if (this.c > 0) {
            double a = j.a(this.b);
            double d2 = this.e;
            d = (a + (d2 * (r4 - this.c))) / this.d;
        }
        a();
        float f = (float) d;
        if (f == 0.0f) {
            return 0.0f;
        }
        return 1000000000 / f;
    }
}
