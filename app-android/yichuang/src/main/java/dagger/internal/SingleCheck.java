package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SingleCheck<T> implements javax.inject.a<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance;
    private volatile javax.inject.a<T> provider;

    private SingleCheck(javax.inject.a<T> aVar) {
        javax.inject.a<T> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
        this.instance = UNINITIALIZED;
        this.provider = aVar2;
    }

    @Override // javax.inject.a
    public T get() {
        T t = (T) this.instance;
        if (t != UNINITIALIZED) {
            return t;
        }
        javax.inject.a<T> aVar = this.provider;
        if (aVar == null) {
            return (T) this.instance;
        }
        T t2 = aVar.get();
        this.instance = t2;
        this.provider = null;
        return t2;
    }

    public static <P extends javax.inject.a<T>, T> javax.inject.a<T> provider(P p) {
        javax.inject.a<T> aVar = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(p, javax.inject.a.class, "com.byted.broadcast.lite");
        return (ZeusTransformUtils.instanceOf(aVar, SingleCheck.class) || ZeusTransformUtils.instanceOf(aVar, DoubleCheck.class)) ? aVar : new SingleCheck((javax.inject.a) ZeusTransformUtils.preCheckCast(d.a(aVar), javax.inject.a.class, "com.byted.broadcast.lite"));
    }
}
