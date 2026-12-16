package io.reactivex.internal.operators.observable;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ObservableFilter<T> extends AbstractObservableWithUpstream<T, T> {
    final Predicate<? super T> predicate;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ObservableFilter(io.reactivex.ObservableSource<T> r3, io.reactivex.functions.Predicate<? super T> r4) {
        /*
            r2 = this;
            java.lang.Class<io.reactivex.ObservableSource> r0 = io.reactivex.ObservableSource.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            io.reactivex.ObservableSource r3 = (io.reactivex.ObservableSource) r3
            java.lang.Class<io.reactivex.functions.Predicate> r0 = io.reactivex.functions.Predicate.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            io.reactivex.functions.Predicate r4 = (io.reactivex.functions.Predicate) r4
            r2.<init>(r3)
            r2.predicate = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFilter.<init>(io.reactivex.ObservableSource, io.reactivex.functions.Predicate):void");
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super T> observer) {
        this.source.subscribe(new FilterObserver((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"), this.predicate));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class FilterObserver<T> extends BasicFuseableObserver<T, T> {
        final Predicate<? super T> filter;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        FilterObserver(io.reactivex.Observer<? super T> r3, io.reactivex.functions.Predicate<? super T> r4) {
            /*
                r2 = this;
                java.lang.Class<io.reactivex.Observer> r0 = io.reactivex.Observer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                io.reactivex.Observer r3 = (io.reactivex.Observer) r3
                java.lang.Class<io.reactivex.functions.Predicate> r0 = io.reactivex.functions.Predicate.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                io.reactivex.functions.Predicate r4 = (io.reactivex.functions.Predicate) r4
                r2.<init>(r3)
                r2.filter = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFilter.FilterObserver.<init>(io.reactivex.Observer, io.reactivex.functions.Predicate):void");
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (this.sourceMode == 0) {
                try {
                    if (this.filter.test(t)) {
                        this.downstream.onNext(t);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    fail(th);
                    return;
                }
            }
            this.downstream.onNext(null);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int i) {
            return transitiveBoundaryFusion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public T poll() throws Exception {
            T poll;
            do {
                poll = this.qd.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.filter.test(poll));
            return poll;
        }
    }
}
