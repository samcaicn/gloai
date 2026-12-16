package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;

/* compiled from: AutoDisposeSingle.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class m<T> extends Single<T> {

    /* renamed from: a, reason: collision with root package name */
    private final SingleSource<T> f3448a;

    /* renamed from: b, reason: collision with root package name */
    private final CompletableSource f3449b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(SingleSource<T> singleSource, CompletableSource completableSource) {
        SingleSource<T> singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        this.f3448a = singleSource2;
        this.f3449b = completableSource2;
    }

    public void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.f3448a.subscribe(new q(this.f3449b, (SingleObserver) ZeusTransformUtils.wrapperContextForParams(singleObserver, SingleObserver.class, "com.byted.broadcast.lite")));
    }
}
