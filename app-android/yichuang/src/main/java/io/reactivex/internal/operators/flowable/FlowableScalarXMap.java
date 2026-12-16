package io.reactivex.internal.operators.flowable;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.a.b;
import org.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FlowableScalarXMap {
    private FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, R> boolean tryScalarXMapSubscribe(b<T> bVar, c<? super R> cVar, Function<? super T, ? extends b<? extends R>> function) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        c<? super T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(bVar2, Callable.class)) {
            return false;
        }
        try {
            Object call = ((Callable) ZeusTransformUtils.preCheckCast(bVar2, Callable.class, "com.byted.broadcast.lite")).call();
            if (call == null) {
                EmptySubscription.complete(cVar2);
                return true;
            }
            try {
                b bVar3 = (b) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(function2.apply(call), "The mapper returned a null Publisher"), b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar3, Callable.class)) {
                    try {
                        Object call2 = ((Callable) ZeusTransformUtils.preCheckCast(bVar3, Callable.class, "com.byted.broadcast.lite")).call();
                        if (call2 == null) {
                            EmptySubscription.complete(cVar2);
                            return true;
                        }
                        cVar2.onSubscribe(new ScalarSubscription(cVar2, call2));
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        EmptySubscription.error(th, cVar2);
                        return true;
                    }
                } else {
                    bVar3.subscribe(cVar2);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                EmptySubscription.error(th2, cVar2);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.throwIfFatal(th3);
            EmptySubscription.error(th3, cVar2);
            return true;
        }
    }

    public static <T, U> Flowable<U> scalarXMap(T t, Function<? super T, ? extends b<? extends U>> function) {
        return RxJavaPlugins.onAssembly(new ScalarXMapFlowable(t, (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class ScalarXMapFlowable<T, R> extends Flowable<R> {
        final Function<? super T, ? extends b<? extends R>> mapper;
        final T value;

        ScalarXMapFlowable(T t, Function<? super T, ? extends b<? extends R>> function) {
            Function<? super T, ? extends b<? extends R>> function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
            this.value = t;
            this.mapper = function2;
        }

        @Override // io.reactivex.Flowable
        public void subscribeActual(c<? super R> cVar) {
            c<? super T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            try {
                b bVar = (b) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.mapper.apply(this.value), "The mapper returned a null Publisher"), b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar, Callable.class)) {
                    try {
                        Object call = ((Callable) ZeusTransformUtils.preCheckCast(bVar, Callable.class, "com.byted.broadcast.lite")).call();
                        if (call == null) {
                            EmptySubscription.complete(cVar2);
                            return;
                        } else {
                            cVar2.onSubscribe(new ScalarSubscription(cVar2, call));
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        EmptySubscription.error(th, cVar2);
                        return;
                    }
                }
                bVar.subscribe(cVar2);
            } catch (Throwable th2) {
                EmptySubscription.error(th2, cVar2);
            }
        }
    }
}
