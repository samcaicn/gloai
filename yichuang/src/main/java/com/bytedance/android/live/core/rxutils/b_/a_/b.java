package com.bytedance.android.live.core.rxutils.b_.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;

/* compiled from: UntilEventObservableTransformer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b<T, R> implements ObservableTransformer<T, T> {

    /* renamed from: a, reason: collision with root package name */
    private final Observable<R> f3470a;

    /* renamed from: b, reason: collision with root package name */
    private final R f3471b;

    public b(Observable<R> observable, R r) {
        this.f3470a = observable;
        this.f3471b = r;
    }

    public ObservableSource<T> apply(Observable<T> observable) {
        return observable.takeUntil(a.a(this.f3470a, this.f3471b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
        if (this.f3470a.equals(bVar.f3470a)) {
            return this.f3471b.equals(bVar.f3471b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f3470a.hashCode() * 31) + this.f3471b.hashCode();
    }

    public String toString() {
        return "UntilEventObservableTransformer{lifecycle=" + this.f3470a + ", event=" + this.f3471b + '}';
    }
}
