package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface Function<T, R> {
    R apply(T t);

    default <V> Function<V, R> compose(final Function<? super V, ? extends T> before) {
        Objects.requireNonNull(before);
        return new Function() { // from class: java.util.function.Function$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Object lambda$compose$0;
                lambda$compose$0 = Function.this.lambda$compose$0(before, obj);
                return lambda$compose$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default Object lambda$compose$0(Function before, Object v) {
        return apply(before.apply(v));
    }

    default <V> Function<T, V> andThen(final Function<? super R, ? extends V> after) {
        Objects.requireNonNull(after);
        return new Function() { // from class: java.util.function.Function$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Object lambda$andThen$1;
                lambda$andThen$1 = Function.this.lambda$andThen$1(after, obj);
                return lambda$andThen$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default Object lambda$andThen$1(Function after, Object obj) {
        return after.apply(apply(obj));
    }

    static <T> Function<T, T> identity() {
        return new Function() { // from class: java.util.function.Function$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Function.lambda$identity$2(obj);
            }
        };
    }

    static /* synthetic */ Object lambda$identity$2(Object t) {
        return t;
    }
}
