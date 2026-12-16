package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;

/* compiled from: AutoDisposeObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class j<T> extends Observable<T> {

    /* renamed from: a, reason: collision with root package name */
    private final ObservableSource<T> f3442a;

    /* renamed from: b, reason: collision with root package name */
    private final CompletableSource f3443b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(ObservableSource<T> observableSource, CompletableSource completableSource) {
        ObservableSource<T> observableSource2 = (ObservableSource) ZeusTransformUtils.wrapperContextForParams(observableSource, ObservableSource.class, "com.byted.broadcast.lite");
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        this.f3442a = observableSource2;
        this.f3443b = completableSource2;
    }

    public void subscribeActual(Observer<? super T> observer) {
        this.f3442a.subscribe(new p(this.f3443b, (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite")));
    }
}
