package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface LongConsumer {
    void accept(long j);

    default LongConsumer andThen(final LongConsumer after) {
        Objects.requireNonNull(after);
        return new LongConsumer() { // from class: java.util.function.LongConsumer$$ExternalSyntheticLambda0
            @Override // java.util.function.LongConsumer
            public final void accept(long j) {
                LongConsumer.this.lambda$andThen$0(after, j);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$0(LongConsumer after, long t) {
        accept(t);
        after.accept(t);
    }
}
