package com.bytedance.android.live.core.rxutils.autodispose.a;

import android.os.Build;
import android.view.View;
import com.bytedance.android.live.core.rxutils.autodispose.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.android.MainThreadDisposable;

/* compiled from: DetachEventCompletable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class b implements CompletableSource {

    /* renamed from: a, reason: collision with root package name */
    private final View f3419a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(View view) {
        this.f3419a = view;
    }

    public void subscribe(CompletableObserver completableObserver) {
        CompletableObserver completableObserver2 = (CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite");
        a aVar = new a(this.f3419a, completableObserver2);
        completableObserver2.onSubscribe(aVar);
        if (!com.bytedance.android.live.core.rxutils.autodispose.a.a.a.a()) {
            completableObserver2.onError(new IllegalStateException("Views can only be bound to on the main thread!"));
            return;
        }
        if (!((Build.VERSION.SDK_INT >= 19 && this.f3419a.isAttachedToWindow()) || this.f3419a.getWindowToken() != null)) {
            completableObserver2.onError(new z("View is not attached!"));
            return;
        }
        this.f3419a.addOnAttachStateChangeListener(aVar);
        if (aVar.isDisposed()) {
            this.f3419a.removeOnAttachStateChangeListener(aVar);
        }
    }

    /* compiled from: DetachEventCompletable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends MainThreadDisposable implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        private final View f3420a;

        /* renamed from: b, reason: collision with root package name */
        private final CompletableObserver f3421b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        a(View view, CompletableObserver completableObserver) {
            CompletableObserver completableObserver2 = (CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite");
            this.f3420a = view;
            this.f3421b = completableObserver2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (isDisposed()) {
                return;
            }
            this.f3421b.onComplete();
        }

        public void onDispose() {
            this.f3420a.removeOnAttachStateChangeListener(this);
        }
    }
}
