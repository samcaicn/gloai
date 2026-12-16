package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.CompletableTransformer;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.MaybeTransformer;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* compiled from: CommonLifecycleTransformer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a<T> implements CompletableTransformer, MaybeTransformer<T, T>, ObservableTransformer<T, T>, SingleTransformer<T, T> {

    /* renamed from: a, reason: collision with root package name */
    private CompositeDisposable f3401a;

    public a(CompositeDisposable compositeDisposable) {
        this.f3401a = compositeDisposable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Disposable disposable) throws Exception {
        this.f3401a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    public ObservableSource<T> apply(Observable<T> observable) {
        return observable.doOnSubscribe(new Consumer() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$a$VSKyEFrYfZnsSD2XPkjUD1Nb708
            public final void accept(Object obj) {
                a.this.d((Disposable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Disposable disposable) throws Exception {
        this.f3401a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    public SingleSource<T> apply(Single<T> single) {
        return single.doOnSubscribe(new Consumer() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$a$WGsI1HHNaANsYMjplPZbmSxVMZk
            public final void accept(Object obj) {
                a.this.c((Disposable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Disposable disposable) throws Exception {
        this.f3401a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    public CompletableSource apply(Completable completable) {
        return completable.doOnSubscribe(new Consumer() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$a$U-WkKyOPaT9cZvpiZXWv27mUn04
            public final void accept(Object obj) {
                a.this.b((Disposable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Disposable disposable) throws Exception {
        this.f3401a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    public MaybeSource<T> apply(Maybe<T> maybe) {
        return maybe.doOnSubscribe(new Consumer() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$a$mvpoUyORNLuA2J2miwUEXZ4dEqY
            public final void accept(Object obj) {
                a.this.a((Disposable) obj);
            }
        });
    }
}
