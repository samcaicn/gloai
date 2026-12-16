package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DoublePredicate {
    boolean test(double d);

    default DoublePredicate and(final DoublePredicate other) {
        Objects.requireNonNull(other);
        return new DoublePredicate() { // from class: java.util.function.DoublePredicate$$ExternalSyntheticLambda2
            @Override // java.util.function.DoublePredicate
            public final boolean test(double d) {
                boolean lambda$and$0;
                lambda$and$0 = DoublePredicate.this.lambda$and$0(other, d);
                return lambda$and$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$and$0(DoublePredicate other, double value) {
        return test(value) && other.test(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$negate$1(double value) {
        return !test(value);
    }

    default DoublePredicate negate() {
        return new DoublePredicate() { // from class: java.util.function.DoublePredicate$$ExternalSyntheticLambda0
            @Override // java.util.function.DoublePredicate
            public final boolean test(double d) {
                boolean lambda$negate$1;
                lambda$negate$1 = DoublePredicate.this.lambda$negate$1(d);
                return lambda$negate$1;
            }
        };
    }

    default DoublePredicate or(final DoublePredicate other) {
        Objects.requireNonNull(other);
        return new DoublePredicate() { // from class: java.util.function.DoublePredicate$$ExternalSyntheticLambda1
            @Override // java.util.function.DoublePredicate
            public final boolean test(double d) {
                boolean lambda$or$2;
                lambda$or$2 = DoublePredicate.this.lambda$or$2(other, d);
                return lambda$or$2;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$or$2(DoublePredicate other, double value) {
        return test(value) || other.test(value);
    }
}
