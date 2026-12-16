package com.bytedance.android.livesdk.feed.l;

import android.os.Build;
import android.view.Choreographer;
import com.bytedance.common.utility.Logger;

/* compiled from: FPSMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    static final boolean a = Logger.debug();
    long b;
    long c;
    long d;
    boolean e;
    private int f;
    private Choreographer.FrameCallback g;

    /* compiled from: FPSMonitor.java */
    /* renamed from: com.bytedance.android.livesdk.feed.l.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class C0102a {
        private static final a a = new a();
    }

    public static a a() {
        return C0102a.a;
    }

    private a() {
        this.f = 0;
        this.g = new Choreographer.FrameCallback() { // from class: com.bytedance.android.livesdk.feed.l.a.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                if (a.this.e) {
                    if (a.this.c <= 0) {
                        a.this.c = j;
                    } else {
                        a.this.d++;
                    }
                    a.this.b = j;
                    try {
                        Choreographer.getInstance().postFrameCallback(this);
                        if (a.a) {
                            a.this.a(true);
                        }
                    } catch (Throwable unused) {
                        a.this.e = false;
                    }
                }
            }
        };
    }

    public void b() {
        if (!this.e && Build.VERSION.SDK_INT >= 16) {
            try {
                c();
                this.e = true;
                Choreographer.getInstance().postFrameCallback(this.g);
            } catch (Throwable unused) {
                this.e = false;
            }
        }
    }

    public void c() {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                Choreographer.getInstance().removeFrameCallback(this.g);
                if (this.e) {
                    a(false);
                }
            } catch (Throwable unused) {
            }
        }
        this.e = false;
        this.c = 0L;
        this.b = 0L;
        this.d = 0L;
    }

    public void a(int i) {
        if (i == 0) {
            c();
            return;
        }
        if (!this.e && this.f > 10) {
            if (a) {
                Logger.d("FPSMonitor", "stop because over max count, cur count = " + this.f);
                return;
            }
            return;
        }
        b();
    }

    void a(boolean z) {
        int i = z ? 1 : 30;
        long j = this.d;
        if (j >= i) {
            long j2 = this.b;
            long j3 = this.c;
            if (j2 > j3) {
                float f = (((float) j) * 1.0E9f) / ((float) (j2 - j3));
                if (!z) {
                    c.a(f);
                    this.f++;
                }
                if (a) {
                    Logger.d("FPSMonitor", "report: realTime = " + z + ", frameCount = " + this.d + ", fps = " + f);
                }
            }
        }
    }
}
