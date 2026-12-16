package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* compiled from: ObservableRetryFunction.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h implements Function<Observable<Throwable>, ObservableSource<?>> {

    /* renamed from: a, reason: collision with root package name */
    private final int f3486a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3487b;

    /* renamed from: c, reason: collision with root package name */
    private int f3488c;
    private final a d;

    public /* synthetic */ Object apply(Object obj) throws Exception {
        return a((Observable<Throwable>) ZeusTransformUtils.preCheckCast(obj, Observable.class, "com.byted.broadcast.lite"));
    }

    public h(int i, long j, a aVar) {
        this.f3488c = 0;
        this.f3486a = i <= 0 ? 1 : i;
        this.f3487b = j <= 0 ? 500L : j;
        this.d = aVar;
    }

    public h(int i, long j) {
        this(i, j, new a());
    }

    public ObservableSource<?> a(Observable<Throwable> observable) {
        return observable.flatMap(new Function() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$h$tFcel_WQTlFdkRn1Iroj4yXA7po
            public final Object apply(Object obj) {
                ObservableSource a2;
                a2 = h.this.a((Throwable) obj);
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ObservableSource a(Throwable th) throws Exception {
        a aVar;
        int i = this.f3488c + 1;
        this.f3488c = i;
        if (i <= this.f3486a && ((aVar = this.d) == null || !aVar.a(th, i))) {
            return Observable.timer(this.f3487b, TimeUnit.MILLISECONDS);
        }
        return Observable.error(th);
    }

    /* compiled from: ObservableRetryFunction.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {
        public boolean a(Throwable th, int i) {
            com.bytedance.android.live.core.b.a.d("ObservableRetryFunction", "exception=" + th.getMessage() + " retryCount=" + i);
            if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.model.e.a.class)) {
                return false;
            }
            com.bytedance.android.live.base.model.e.a aVar = (com.bytedance.android.live.base.model.e.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.model.e.a.class, "com.byted.broadcast.lite");
            return aVar.a() >= 500 && aVar.a() <= 599;
        }
    }
}
