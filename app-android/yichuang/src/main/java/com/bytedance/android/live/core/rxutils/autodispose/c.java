package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AutoDisposableHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
enum c implements Disposable {
    DISPOSED;

    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }

    public static c valueOf(String str) {
        return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(AtomicReference<Disposable> atomicReference) {
        Disposable disposable;
        Disposable disposable2 = (Disposable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Disposable.class, "com.byted.broadcast.lite");
        c cVar = DISPOSED;
        if (disposable2 == cVar || (disposable = (Disposable) ZeusTransformUtils.preCheckCast(atomicReference.getAndSet(cVar), Disposable.class, "com.byted.broadcast.lite")) == cVar) {
            return false;
        }
        if (disposable == null) {
            return true;
        }
        disposable.dispose();
        return true;
    }
}
