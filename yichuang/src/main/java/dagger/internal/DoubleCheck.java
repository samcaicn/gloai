package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DoubleCheck<T> implements dagger.a<T>, javax.inject.a<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance;
    private volatile javax.inject.a<T> provider;

    private DoubleCheck(javax.inject.a<T> aVar) {
        javax.inject.a<T> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
        this.instance = UNINITIALIZED;
        this.provider = aVar2;
    }

    @Override // javax.inject.a
    public T get() {
        T t = (T) this.instance;
        Object obj = UNINITIALIZED;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.instance;
                if (t == obj) {
                    t = this.provider.get();
                    this.instance = reentrantCheck(this.instance, t);
                    this.provider = null;
                }
            }
        }
        return t;
    }

    public static Object reentrantCheck(Object obj, Object obj2) {
        if (!((obj == UNINITIALIZED || ZeusTransformUtils.instanceOf(obj, c.class)) ? false : true) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public static <P extends javax.inject.a<T>, T> javax.inject.a<T> provider(P p) {
        javax.inject.a<T> aVar = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(p, javax.inject.a.class, "com.byted.broadcast.lite");
        d.a(aVar);
        return ZeusTransformUtils.instanceOf(aVar, DoubleCheck.class) ? aVar : new DoubleCheck(aVar);
    }

    public static <P extends javax.inject.a<T>, T> dagger.a<T> lazy(P p) {
        javax.inject.a aVar = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(p, javax.inject.a.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(aVar, dagger.a.class)) {
            return (dagger.a) ZeusTransformUtils.preCheckCast(aVar, dagger.a.class, "com.byted.broadcast.lite");
        }
        return new DoubleCheck((javax.inject.a) ZeusTransformUtils.preCheckCast(d.a(aVar), javax.inject.a.class, "com.byted.broadcast.lite"));
    }
}
