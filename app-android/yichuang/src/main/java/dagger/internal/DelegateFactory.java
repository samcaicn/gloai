package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DelegateFactory<T> implements Factory<T> {
    private javax.inject.a<T> delegate;

    @Override // javax.inject.a
    public T get() {
        javax.inject.a<T> aVar = this.delegate;
        if (aVar == null) {
            throw new IllegalStateException();
        }
        return aVar.get();
    }

    public void setDelegatedProvider(javax.inject.a<T> aVar) {
        javax.inject.a<T> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            throw new IllegalArgumentException();
        }
        if (this.delegate != null) {
            throw new IllegalStateException();
        }
        this.delegate = aVar2;
    }
}
