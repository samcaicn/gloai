package com.bytedance.android.live.core.performance;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CpuSampler extends BaseSampler<Double> {
    public CpuSampler(int i, int i2) {
        super(i, i2);
    }

    @Override // java.lang.Runnable
    public void run() {
        a.d();
        a((CpuSampler) Double.valueOf(a.a()));
        if (this.f3376c != null) {
            this.f3376c.postDelayed(this, this.f3374a);
        }
    }
}
