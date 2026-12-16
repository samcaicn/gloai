package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;

/* compiled from: AutoDisposeMaybe.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class i<T> extends Maybe<T> {

    /* renamed from: a, reason: collision with root package name */
    private final MaybeSource<T> f3440a;

    /* renamed from: b, reason: collision with root package name */
    private final CompletableSource f3441b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(MaybeSource<T> maybeSource, CompletableSource completableSource) {
        MaybeSource<T> maybeSource2 = (MaybeSource) ZeusTransformUtils.wrapperContextForParams(maybeSource, MaybeSource.class, "com.byted.broadcast.lite");
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        this.f3440a = maybeSource2;
        this.f3441b = completableSource2;
    }

    public void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.f3440a.subscribe(new o(this.f3441b, (MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite")));
    }
}
