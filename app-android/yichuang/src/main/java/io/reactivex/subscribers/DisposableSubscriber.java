package io.reactivex.subscribers;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class DisposableSubscriber<T> implements FlowableSubscriber<T>, Disposable {
    final AtomicReference<d> upstream = new AtomicReference<>();

    @Override // io.reactivex.FlowableSubscriber, org.a.c
    public final void onSubscribe(d dVar) {
        if (EndConsumerHelper.setOnce(this.upstream, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), getClass())) {
            onStart();
        }
    }

    public void onStart() {
        ((d) ZeusTransformUtils.preCheckCast(this.upstream.get(), d.class, "com.byted.broadcast.lite")).request(Long.MAX_VALUE);
    }

    public final void request(long j) {
        ((d) ZeusTransformUtils.preCheckCast(this.upstream.get(), d.class, "com.byted.broadcast.lite")).request(j);
    }

    public final void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        SubscriptionHelper.cancel(this.upstream);
    }
}
