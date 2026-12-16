package io.reactivex.internal.operators.maybe;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeOperator;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class MaybeLift<T, R> extends AbstractMaybeWithUpstream<T, R> {
    final MaybeOperator<? extends R, ? super T> operator;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaybeLift(io.reactivex.MaybeSource<T> r3, io.reactivex.MaybeOperator<? extends R, ? super T> r4) {
        /*
            r2 = this;
            java.lang.Class<io.reactivex.MaybeSource> r0 = io.reactivex.MaybeSource.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            io.reactivex.MaybeSource r3 = (io.reactivex.MaybeSource) r3
            java.lang.Class<io.reactivex.MaybeOperator> r0 = io.reactivex.MaybeOperator.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            io.reactivex.MaybeOperator r4 = (io.reactivex.MaybeOperator) r4
            r2.<init>(r3)
            r2.operator = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.maybe.MaybeLift.<init>(io.reactivex.MaybeSource, io.reactivex.MaybeOperator):void");
    }

    @Override // io.reactivex.Maybe
    public void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        MaybeObserver<? super Object> maybeObserver2 = (MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite");
        try {
            this.source.subscribe((MaybeObserver) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.operator.apply(maybeObserver2), "The operator returned a null MaybeObserver"), MaybeObserver.class, "com.byted.broadcast.lite"));
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptyDisposable.error(th, maybeObserver2);
        }
    }
}
