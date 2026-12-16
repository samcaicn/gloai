package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ReferenceReleasingProvider<T> implements javax.inject.a<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object NULL = new Object();
    private final javax.inject.a<T> provider;
    private volatile Object strongReference;
    private volatile WeakReference<T> weakReference;

    private ReferenceReleasingProvider(javax.inject.a<T> aVar) {
        this.provider = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
    }

    public void releaseStrongReference() {
        Object obj = this.strongReference;
        if (obj == null || obj == NULL) {
            return;
        }
        synchronized (this) {
            this.weakReference = new WeakReference<>(obj);
            this.strongReference = null;
        }
    }

    public void restoreStrongReference() {
        T t;
        Object obj = this.strongReference;
        if (this.weakReference == null || obj != null) {
            return;
        }
        synchronized (this) {
            Object obj2 = this.strongReference;
            if (this.weakReference != null && obj2 == null && (t = this.weakReference.get()) != null) {
                this.strongReference = t;
                this.weakReference = null;
            }
        }
    }

    @Override // javax.inject.a
    public T get() {
        T t = (T) currentValue();
        if (t == null) {
            synchronized (this) {
                t = currentValue();
                if (t == null) {
                    t = this.provider.get();
                    if (t == null) {
                        t = (T) NULL;
                    }
                    this.strongReference = t;
                }
            }
        }
        if (t == NULL) {
            return null;
        }
        return (T) t;
    }

    private Object currentValue() {
        Object obj = this.strongReference;
        if (obj != null) {
            return obj;
        }
        if (this.weakReference != null) {
            return this.weakReference.get();
        }
        return null;
    }

    public static <T> ReferenceReleasingProvider<T> create(javax.inject.a<T> aVar, e eVar) {
        ReferenceReleasingProvider<T> referenceReleasingProvider = new ReferenceReleasingProvider<>((javax.inject.a) ZeusTransformUtils.preCheckCast(d.a((javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite")), javax.inject.a.class, "com.byted.broadcast.lite"));
        eVar.a(referenceReleasingProvider);
        return referenceReleasingProvider;
    }
}
