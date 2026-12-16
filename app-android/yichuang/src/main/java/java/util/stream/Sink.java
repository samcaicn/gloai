package java.util.stream;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface Sink<T> extends Consumer<T> {
    default void begin(long size) {
    }

    default void end() {
    }

    default boolean cancellationRequested() {
        return false;
    }

    default void accept(int value) {
        throw new IllegalStateException("called wrong accept method");
    }

    default void accept(long value) {
        throw new IllegalStateException("called wrong accept method");
    }

    default void accept(double value) {
        throw new IllegalStateException("called wrong accept method");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface OfInt extends Sink<Integer>, IntConsumer {
        @Override // java.util.function.IntConsumer
        void accept(int i);

        @Override // java.util.function.Consumer
        default void accept(Integer i) {
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling Sink.OfInt.accept(Integer)");
            }
            accept(i.intValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface OfLong extends Sink<Long>, LongConsumer {
        @Override // java.util.function.LongConsumer
        void accept(long j);

        @Override // java.util.function.Consumer
        default void accept(Long i) {
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling Sink.OfLong.accept(Long)");
            }
            accept(i.longValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface OfDouble extends Sink<Double>, DoubleConsumer {
        @Override // java.util.stream.Sink, java.util.function.DoubleConsumer
        void accept(double d);

        @Override // java.util.function.Consumer
        default void accept(Double i) {
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling Sink.OfDouble.accept(Double)");
            }
            accept(i.doubleValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class ChainedReference<T, E_OUT> implements Sink<T> {
        protected final Sink<? super E_OUT> downstream;

        public ChainedReference(Sink<? super E_OUT> downstream) {
            this.downstream = (Sink) Objects.requireNonNull(downstream);
        }

        @Override // java.util.stream.Sink
        public void begin(long size) {
            this.downstream.begin(size);
        }

        @Override // java.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class ChainedInt<E_OUT> implements OfInt {
        protected final Sink<? super E_OUT> downstream;

        public ChainedInt(Sink<? super E_OUT> downstream) {
            this.downstream = (Sink) Objects.requireNonNull(downstream);
        }

        @Override // java.util.stream.Sink
        public void begin(long size) {
            this.downstream.begin(size);
        }

        @Override // java.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class ChainedLong<E_OUT> implements OfLong {
        protected final Sink<? super E_OUT> downstream;

        public ChainedLong(Sink<? super E_OUT> downstream) {
            this.downstream = (Sink) Objects.requireNonNull(downstream);
        }

        @Override // java.util.stream.Sink
        public void begin(long size) {
            this.downstream.begin(size);
        }

        @Override // java.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class ChainedDouble<E_OUT> implements OfDouble {
        protected final Sink<? super E_OUT> downstream;

        public ChainedDouble(Sink<? super E_OUT> downstream) {
            this.downstream = (Sink) Objects.requireNonNull(downstream);
        }

        @Override // java.util.stream.Sink
        public void begin(long size) {
            this.downstream.begin(size);
        }

        @Override // java.util.stream.Sink
        public void end() {
            this.downstream.end();
        }

        @Override // java.util.stream.Sink
        public boolean cancellationRequested() {
            return this.downstream.cancellationRequested();
        }
    }
}
