package com.apm.insight.j;

import android.os.Handler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Handler f654a;

    /* renamed from: b, reason: collision with root package name */
    private final long f655b;

    /* renamed from: c, reason: collision with root package name */
    private final long f656c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Handler handler, long j, long j2) {
        this.f654a = handler;
        this.f655b = j;
        this.f656c = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        long b2 = b();
        Handler handler = this.f654a;
        if (b2 > 0) {
            handler.postDelayed(this, b());
        } else {
            handler.post(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        if (j > 0) {
            this.f654a.postDelayed(this, j);
        } else {
            this.f654a.post(this);
        }
    }

    long b() {
        return this.f655b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long c() {
        return this.f656c;
    }
}
