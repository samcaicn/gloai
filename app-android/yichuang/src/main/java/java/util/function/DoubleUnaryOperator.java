package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DoubleUnaryOperator {
    double applyAsDouble(double d);

    default DoubleUnaryOperator compose(final DoubleUnaryOperator before) {
        Objects.requireNonNull(before);
        return new DoubleUnaryOperator() { // from class: java.util.function.DoubleUnaryOperator$$ExternalSyntheticLambda0
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d) {
                double lambda$compose$0;
                lambda$compose$0 = DoubleUnaryOperator.this.lambda$compose$0(before, d);
                return lambda$compose$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default double lambda$compose$0(DoubleUnaryOperator before, double v) {
        return applyAsDouble(before.applyAsDouble(v));
    }

    default DoubleUnaryOperator andThen(final DoubleUnaryOperator after) {
        Objects.requireNonNull(after);
        return new DoubleUnaryOperator() { // from class: java.util.function.DoubleUnaryOperator$$ExternalSyntheticLambda2
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d) {
                double lambda$andThen$1;
                lambda$andThen$1 = DoubleUnaryOperator.this.lambda$andThen$1(after, d);
                return lambda$andThen$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default double lambda$andThen$1(DoubleUnaryOperator after, double t) {
        return after.applyAsDouble(applyAsDouble(t));
    }

    static DoubleUnaryOperator identity() {
        return new DoubleUnaryOperator() { // from class: java.util.function.DoubleUnaryOperator$$ExternalSyntheticLambda1
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d) {
                return DoubleUnaryOperator.lambda$identity$2(d);
            }
        };
    }

    static /* synthetic */ double lambda$identity$2(double t) {
        return t;
    }
}
