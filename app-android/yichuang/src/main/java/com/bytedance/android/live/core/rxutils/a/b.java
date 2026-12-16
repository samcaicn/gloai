package com.bytedance.android.live.core.rxutils.a;

import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* compiled from: ViewClickObservable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class b extends Observable<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final View f3403a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(View view) {
        this.f3403a = view;
    }

    public void subscribeActual(Observer<? super Object> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.core.rxutils.a.a.a((Observer<?>) observer2)) {
            a aVar = new a(this.f3403a, observer2);
            observer2.onSubscribe(aVar);
            this.f3403a.setOnClickListener(aVar);
        }
    }

    /* compiled from: ViewClickObservable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends MainThreadDisposable implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final View f3404a;

        /* renamed from: b, reason: collision with root package name */
        private final Observer<? super Object> f3405b;

        a(View view, Observer<? super Object> observer) {
            Observer<? super Object> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
            this.f3404a = view;
            this.f3405b = observer2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (isDisposed()) {
                return;
            }
            this.f3405b.onNext(com.bytedance.android.live.core.rxutils.a.a.f3402a);
        }

        public void onDispose() {
            this.f3404a.setOnClickListener(null);
        }
    }
}
