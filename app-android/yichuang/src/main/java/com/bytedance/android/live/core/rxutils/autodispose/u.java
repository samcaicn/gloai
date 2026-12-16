package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ExceptionHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class u {

    /* renamed from: a, reason: collision with root package name */
    private static final Throwable f3468a = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(AtomicReference<Throwable> atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = (Throwable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Throwable.class, "com.byted.broadcast.lite");
            if (th2 == f3468a) {
                return false;
            }
        } while (!atomicReference.compareAndSet(th2, th2 == null ? th : new CompositeException(new Throwable[]{th2, th})));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Throwable a(AtomicReference<Throwable> atomicReference) {
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Throwable.class, "com.byted.broadcast.lite");
        Throwable th2 = f3468a;
        return th != th2 ? (Throwable) ZeusTransformUtils.preCheckCast(atomicReference.getAndSet(th2), Throwable.class, "com.byted.broadcast.lite") : th;
    }

    /* compiled from: ExceptionHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends Throwable {
        a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }
}
