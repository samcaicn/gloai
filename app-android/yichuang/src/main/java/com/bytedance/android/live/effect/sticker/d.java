package com.bytedance.android.live.effect.sticker;

import android.os.SystemClock;

/* compiled from: LiveStickerMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends com.bytedance.android.live.core.monitor.a {

    /* renamed from: a, reason: collision with root package name */
    private long f4104a = 0;

    /* renamed from: b, reason: collision with root package name */
    private long f4105b = 0;

    public void a() {
    }

    public void a(int i, String str) {
    }

    public void b() {
    }

    public void b(int i, String str) {
    }

    public void c() {
        this.f4104a = SystemClock.uptimeMillis();
    }

    public long d() {
        long uptimeMillis = this.f4104a > 0 ? SystemClock.uptimeMillis() - this.f4104a : 0L;
        this.f4104a = 0L;
        return uptimeMillis;
    }

    public void e() {
        this.f4105b = SystemClock.uptimeMillis();
    }

    public long f() {
        long uptimeMillis = this.f4105b > 0 ? SystemClock.uptimeMillis() - this.f4105b : 0L;
        this.f4105b = 0L;
        return uptimeMillis;
    }
}
