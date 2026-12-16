package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface LongUnaryOperator {
    long applyAsLong(long j);

    default LongUnaryOperator compose(final LongUnaryOperator before) {
        Objects.requireNonNull(before);
        return new LongUnaryOperator() { // from class: java.util.function.LongUnaryOperator$$ExternalSyntheticLambda2
            @Override // java.util.function.LongUnaryOperator
            public final long applyAsLong(long j) {
                long lambda$compose$0;
                lambda$compose$0 = LongUnaryOperator.this.lambda$compose$0(before, j);
                return lambda$compose$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default long lambda$compose$0(LongUnaryOperator before, long v) {
        return applyAsLong(before.applyAsLong(v));
    }

    default LongUnaryOperator andThen(final LongUnaryOperator after) {
        Objects.requireNonNull(after);
        return new LongUnaryOperator() { // from class: java.util.function.LongUnaryOperator$$ExternalSyntheticLambda1
            @Override // java.util.function.LongUnaryOperator
            public final long applyAsLong(long j) {
                long lambda$andThen$1;
                lambda$andThen$1 = LongUnaryOperator.this.lambda$andThen$1(after, j);
                return lambda$andThen$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default long lambda$andThen$1(LongUnaryOperator after, long t) {
        return after.applyAsLong(applyAsLong(t));
    }

    static LongUnaryOperator identity() {
        return new LongUnaryOperator() { // from class: java.util.function.LongUnaryOperator$$ExternalSyntheticLambda0
            @Override // java.util.function.LongUnaryOperator
            public final long applyAsLong(long j) {
                return LongUnaryOperator.lambda$identity$2(j);
            }
        };
    }

    static /* synthetic */ long lambda$identity$2(long t) {
        return t;
    }
}
