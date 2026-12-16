package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface IntPredicate {
    boolean test(int i);

    default IntPredicate and(final IntPredicate other) {
        Objects.requireNonNull(other);
        return new IntPredicate() { // from class: java.util.function.IntPredicate$$ExternalSyntheticLambda2
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                boolean lambda$and$0;
                lambda$and$0 = IntPredicate.this.lambda$and$0(other, i);
                return lambda$and$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$and$0(IntPredicate other, int value) {
        return test(value) && other.test(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$negate$1(int value) {
        return !test(value);
    }

    default IntPredicate negate() {
        return new IntPredicate() { // from class: java.util.function.IntPredicate$$ExternalSyntheticLambda1
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                boolean lambda$negate$1;
                lambda$negate$1 = IntPredicate.this.lambda$negate$1(i);
                return lambda$negate$1;
            }
        };
    }

    default IntPredicate or(final IntPredicate other) {
        Objects.requireNonNull(other);
        return new IntPredicate() { // from class: java.util.function.IntPredicate$$ExternalSyntheticLambda0
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                boolean lambda$or$2;
                lambda$or$2 = IntPredicate.this.lambda$or$2(other, i);
                return lambda$or$2;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$or$2(IntPredicate other, int value) {
        return test(value) || other.test(value);
    }
}
