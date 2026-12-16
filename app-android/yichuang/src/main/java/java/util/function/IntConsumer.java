package java.util.function;

import java.util.Objects;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface IntConsumer {
    void accept(int i);

    default IntConsumer andThen(final IntConsumer after) {
        Objects.requireNonNull(after);
        return new IntConsumer() { // from class: java.util.function.IntConsumer$$ExternalSyntheticLambda0
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                IntConsumer.this.lambda$andThen$0(after, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$0(IntConsumer after, int t) {
        accept(t);
        after.accept(t);
    }
}
