package com.bytedance.android.live.core.rxutils.autodispose;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AtomicThrowable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class b extends AtomicReference<Throwable> {
    public boolean a(Throwable th) {
        return u.a(this, th);
    }

    public Throwable a() {
        return u.a(this);
    }
}
