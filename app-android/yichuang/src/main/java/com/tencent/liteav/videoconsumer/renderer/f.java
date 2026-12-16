package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class f {
    public long a = 0;
    public long b = 0;
    public long c = 0;
    public long d = 0;
    public long e = 0;
    public final long f = Math.max(200L, 200L);
    private a g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a {
        void a(long j);
    }

    public f(a aVar) {
        this.g = aVar;
    }

    public final void a(long j) {
        if (j == 0) {
            this.e = 0L;
            return;
        }
        long j2 = this.e;
        if (j2 != 0) {
            long j3 = j - j2;
            if (j3 > this.f) {
                this.b++;
                a aVar = this.g;
                if (aVar != null) {
                    aVar.a(j3);
                }
                long j4 = this.c + j3;
                this.c = j4;
                if (this.a < j3) {
                    this.a = j3;
                }
                long j5 = this.b;
                if (j5 != 0) {
                    this.d = j4 / j5;
                }
            }
        }
        this.e = j;
    }
}
