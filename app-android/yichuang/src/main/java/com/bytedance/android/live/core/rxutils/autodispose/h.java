package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;

/* compiled from: AutoDisposeFlowable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class h<T> extends Flowable<T> {

    /* renamed from: a, reason: collision with root package name */
    private final org.a.b<T> f3438a;

    /* renamed from: b, reason: collision with root package name */
    private final CompletableSource f3439b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(org.a.b<T> bVar, CompletableSource completableSource) {
        org.a.b<T> bVar2 = (org.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, org.a.b.class, "com.byted.broadcast.lite");
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        this.f3438a = bVar2;
        this.f3439b = completableSource2;
    }

    public void subscribeActual(org.a.c<? super T> cVar) {
        this.f3438a.subscribe(new r(this.f3439b, (org.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, org.a.c.class, "com.byted.broadcast.lite")));
    }
}
