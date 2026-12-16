package io.reactivex.internal.subscriptions;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<d> implements Disposable {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeSubscription(int i) {
        super(i);
    }

    public boolean setResource(int i, d dVar) {
        d dVar2;
        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        do {
            dVar2 = (d) ZeusTransformUtils.preCheckCast(get(i), d.class, "com.byted.broadcast.lite");
            if (dVar2 == SubscriptionHelper.CANCELLED) {
                if (dVar3 == null) {
                    return false;
                }
                dVar3.cancel();
                return false;
            }
        } while (!compareAndSet(i, dVar2, dVar3));
        if (dVar2 == null) {
            return true;
        }
        dVar2.cancel();
        return true;
    }

    public d replaceResource(int i, d dVar) {
        d dVar2;
        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        do {
            dVar2 = (d) ZeusTransformUtils.preCheckCast(get(i), d.class, "com.byted.broadcast.lite");
            if (dVar2 == SubscriptionHelper.CANCELLED) {
                if (dVar3 == null) {
                    return null;
                }
                dVar3.cancel();
                return null;
            }
        } while (!compareAndSet(i, dVar2, dVar3));
        return dVar2;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        d dVar;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                if (((d) ZeusTransformUtils.preCheckCast(get(i), d.class, "com.byted.broadcast.lite")) != SubscriptionHelper.CANCELLED && (dVar = (d) ZeusTransformUtils.preCheckCast(getAndSet(i, SubscriptionHelper.CANCELLED), d.class, "com.byted.broadcast.lite")) != SubscriptionHelper.CANCELLED && dVar != null) {
                    dVar.cancel();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }
}
