package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface LongPredicate {
    boolean test(long j);

    default LongPredicate and(final LongPredicate other) {
        Objects.requireNonNull(other);
        return new LongPredicate() { // from class: java.util.function.LongPredicate$$ExternalSyntheticLambda1
            @Override // java.util.function.LongPredicate
            public final boolean test(long j) {
                boolean lambda$and$0;
                lambda$and$0 = LongPredicate.this.lambda$and$0(other, j);
                return lambda$and$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$and$0(LongPredicate other, long value) {
        return test(value) && other.test(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$negate$1(long value) {
        return !test(value);
    }

    default LongPredicate negate() {
        return new LongPredicate() { // from class: java.util.function.LongPredicate$$ExternalSyntheticLambda2
            @Override // java.util.function.LongPredicate
            public final boolean test(long j) {
                boolean lambda$negate$1;
                lambda$negate$1 = LongPredicate.this.lambda$negate$1(j);
                return lambda$negate$1;
            }
        };
    }

    default LongPredicate or(final LongPredicate other) {
        Objects.requireNonNull(other);
        return new LongPredicate() { // from class: java.util.function.LongPredicate$$ExternalSyntheticLambda0
            @Override // java.util.function.LongPredicate
            public final boolean test(long j) {
                boolean lambda$or$2;
                lambda$or$2 = LongPredicate.this.lambda$or$2(other, j);
                return lambda$or$2;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$or$2(LongPredicate other, long value) {
        return test(value) || other.test(value);
    }
}
