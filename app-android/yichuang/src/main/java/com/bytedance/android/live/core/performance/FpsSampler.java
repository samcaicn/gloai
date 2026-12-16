package com.bytedance.android.live.core.performance;

import android.os.Build;
import android.view.Choreographer;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FpsSampler extends BaseSampler<Double> implements Choreographer.FrameCallback {
    private Choreographer f;
    private long g;
    private long h;
    private int i;
    private boolean j;

    @Override // java.lang.Runnable
    public void run() {
    }

    public FpsSampler(Choreographer choreographer, int i, int i2) {
        super(i, i2);
        this.g = -1L;
        this.h = -1L;
        this.i = -1;
        this.j = false;
        this.f = choreographer;
    }

    public void b() {
        this.j = false;
        this.f.postFrameCallback(this);
    }

    @Override // com.bytedance.android.live.core.performance.BaseSampler
    public void a(HashMap<String, String> hashMap) {
        double f = f();
        if (f != 0.0d) {
            a((FpsSampler) Double.valueOf(f));
        }
        super.a(hashMap);
        this.j = true;
        this.f.removeFrameCallback(this);
        c();
    }

    public void c() {
        this.g = -1L;
        this.h = -1L;
        this.i = 0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.j) {
            return;
        }
        if (this.g == -1) {
            this.g = j;
        } else {
            this.i++;
        }
        this.h = j;
        this.f.postFrameCallback(this);
    }

    private int e() {
        return this.i;
    }

    private double f() {
        if (this.h == this.g) {
            return 0.0d;
        }
        return (e() * 1.0E9d) / (this.h - this.g);
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 16;
    }
}
