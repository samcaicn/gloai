package io.reactivex.internal.operators.completable;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableOperator;
import io.reactivex.CompletableSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CompletableLift extends Completable {
    final CompletableOperator onLift;
    final CompletableSource source;

    public CompletableLift(CompletableSource completableSource, CompletableOperator completableOperator) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        CompletableOperator completableOperator2 = (CompletableOperator) ZeusTransformUtils.wrapperContextForParams(completableOperator, CompletableOperator.class, "com.byted.broadcast.lite");
        this.source = completableSource2;
        this.onLift = completableOperator2;
    }

    @Override // io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver) {
        try {
            this.source.subscribe(this.onLift.apply((CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite")));
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            RxJavaPlugins.onError(th);
        }
    }
}
