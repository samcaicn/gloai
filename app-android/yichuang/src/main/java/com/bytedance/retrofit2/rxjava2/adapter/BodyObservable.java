package com.bytedance.retrofit2.rxjava2.adapter;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.SsResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class BodyObservable<T> extends Observable<T> {
    private final Observable<SsResponse<T>> upstream;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BodyObservable(Observable<SsResponse<T>> observable) {
        this.upstream = observable;
    }

    public void subscribeActual(Observer<? super T> observer) {
        this.upstream.subscribe(new BodyObserver((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class BodyObserver<R> implements Observer<SsResponse<R>> {
        private final Observer<? super R> observer;
        private boolean terminated;

        public /* synthetic */ void onNext(Object obj) {
            onNext((SsResponse) ZeusTransformUtils.preCheckCast(obj, SsResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        BodyObserver(Observer<? super R> observer) {
            this.observer = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public void onSubscribe(Disposable disposable) {
            this.observer.onSubscribe((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void onNext(SsResponse<R> ssResponse) {
            if (ssResponse.isSuccessful()) {
                this.observer.onNext(ssResponse.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(ssResponse);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                RxJavaPlugins.onError(new CompositeException(new Throwable[]{httpException, th}));
            }
        }

        public void onComplete() {
            if (this.terminated) {
                return;
            }
            this.observer.onComplete();
        }

        public void onError(Throwable th) {
            if (!this.terminated) {
                this.observer.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.onError(assertionError);
        }
    }
}
