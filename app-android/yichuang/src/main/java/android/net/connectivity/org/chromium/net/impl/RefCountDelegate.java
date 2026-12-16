package android.net.connectivity.org.chromium.net.impl;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class RefCountDelegate {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final AtomicInteger mCount = new AtomicInteger(1);
    private final Runnable mDelegate;

    public RefCountDelegate(Runnable delegate) {
        this.mDelegate = delegate;
    }

    public void increment() {
        this.mCount.incrementAndGet();
    }

    public void decrement() {
        int updated_count = this.mCount.decrementAndGet();
        if (updated_count == 0) {
            this.mDelegate.run();
        }
    }
}
