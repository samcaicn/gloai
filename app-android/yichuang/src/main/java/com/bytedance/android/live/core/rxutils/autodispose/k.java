package com.bytedance.android.live.core.rxutils.autodispose;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.parallel.ParallelFlowable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoDisposeParallelFlowable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class k<T> extends ParallelFlowable<T> {

    /* renamed from: a, reason: collision with root package name */
    private final ParallelFlowable<T> f3444a;

    /* renamed from: b, reason: collision with root package name */
    private final CompletableSource f3445b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(ParallelFlowable<T> parallelFlowable, CompletableSource completableSource) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        this.f3444a = parallelFlowable;
        this.f3445b = completableSource2;
    }

    public void subscribe(org.a.c<? super T>[] cVarArr) {
        if (validate(cVarArr)) {
            org.a.c[] cVarArr2 = new org.a.c[cVarArr.length];
            for (int i = 0; i < cVarArr.length; i++) {
                cVarArr2[i] = new r(this.f3445b, cVarArr[i]);
            }
            this.f3444a.subscribe(cVarArr2);
        }
    }

    public int parallelism() {
        return this.f3444a.parallelism();
    }
}
