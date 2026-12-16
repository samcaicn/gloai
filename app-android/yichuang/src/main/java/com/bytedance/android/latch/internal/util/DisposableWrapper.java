package com.bytedance.android.latch.internal.util;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* compiled from: DisposableWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H$J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/latch/internal/util/DisposableWrapper;", "Lio/reactivex/disposables/Disposable;", "()V", "disposed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "dispose", "", "disposeActual", "isDisposed", "", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class DisposableWrapper implements Disposable {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f2065a = new AtomicBoolean(false);

    public abstract void b();

    public final void dispose() {
        if (this.f2065a.getAndSet(true)) {
            return;
        }
        b();
    }

    public final boolean isDisposed() {
        return this.f2065a.get();
    }
}
