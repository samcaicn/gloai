package dagger.internal;

import java.lang.ref.WeakReference;
import java.util.Queue;

/* compiled from: ReferenceReleasingProviderManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class e {
    private final Queue<WeakReference<ReferenceReleasingProvider<?>>> a;

    public void a(ReferenceReleasingProvider<?> referenceReleasingProvider) {
        this.a.add(new WeakReference<>(referenceReleasingProvider));
    }
}
