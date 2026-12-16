package io.reactivex.internal.operators.flowable;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.a.c;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FlowableSkipWhile<T> extends AbstractFlowableWithUpstream<T, T> {
    final Predicate<? super T> predicate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowableSkipWhile(Flowable<T> flowable, Predicate<? super T> predicate) {
        super(flowable);
        Predicate<? super T> predicate2 = (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite");
        this.predicate = predicate2;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(c<? super T> cVar) {
        this.source.subscribe((FlowableSubscriber) new SkipWhileSubscriber((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite"), this.predicate));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class SkipWhileSubscriber<T> implements FlowableSubscriber<T>, d {
        final c<? super T> downstream;
        boolean notSkipping;
        final Predicate<? super T> predicate;
        d upstream;

        SkipWhileSubscriber(c<? super T> cVar, Predicate<? super T> predicate) {
            c<? super T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            Predicate<? super T> predicate2 = (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite");
            this.downstream = cVar2;
            this.predicate = predicate2;
        }

        @Override // io.reactivex.FlowableSubscriber, org.a.c
        public void onSubscribe(d dVar) {
            d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
            if (SubscriptionHelper.validate(this.upstream, dVar2)) {
                this.upstream = dVar2;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.a.c
        public void onNext(T t) {
            if (this.notSkipping) {
                this.downstream.onNext(t);
                return;
            }
            try {
                if (this.predicate.test(t)) {
                    this.upstream.request(1L);
                } else {
                    this.notSkipping = true;
                    this.downstream.onNext(t);
                }
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                this.upstream.cancel();
                this.downstream.onError(th);
            }
        }

        @Override // org.a.c
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // org.a.c
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // org.a.d
        public void request(long j) {
            this.upstream.request(j);
        }

        @Override // org.a.d
        public void cancel() {
            this.upstream.cancel();
        }
    }
}
