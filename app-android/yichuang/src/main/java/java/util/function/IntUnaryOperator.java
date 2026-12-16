package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface IntUnaryOperator {
    int applyAsInt(int i);

    default IntUnaryOperator compose(final IntUnaryOperator before) {
        Objects.requireNonNull(before);
        return new IntUnaryOperator() { // from class: java.util.function.IntUnaryOperator$$ExternalSyntheticLambda1
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                int lambda$compose$0;
                lambda$compose$0 = IntUnaryOperator.this.lambda$compose$0(before, i);
                return lambda$compose$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default int lambda$compose$0(IntUnaryOperator before, int v) {
        return applyAsInt(before.applyAsInt(v));
    }

    default IntUnaryOperator andThen(final IntUnaryOperator after) {
        Objects.requireNonNull(after);
        return new IntUnaryOperator() { // from class: java.util.function.IntUnaryOperator$$ExternalSyntheticLambda0
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                int lambda$andThen$1;
                lambda$andThen$1 = IntUnaryOperator.this.lambda$andThen$1(after, i);
                return lambda$andThen$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default int lambda$andThen$1(IntUnaryOperator after, int t) {
        return after.applyAsInt(applyAsInt(t));
    }

    static IntUnaryOperator identity() {
        return new IntUnaryOperator() { // from class: java.util.function.IntUnaryOperator$$ExternalSyntheticLambda2
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                return IntUnaryOperator.lambda$identity$2(i);
            }
        };
    }

    static /* synthetic */ int lambda$identity$2(int t) {
        return t;
    }
}
