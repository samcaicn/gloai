package java.util.stream;

import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.FindOps;
import java.util.stream.Sink;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
final class FindOps {
    private FindOps() {
    }

    public static <T> TerminalOp<T, Optional<T>> makeRef(boolean z) {
        return z ? (TerminalOp<T, Optional<T>>) FindSink.OfRef.OP_FIND_FIRST : (TerminalOp<T, Optional<T>>) FindSink.OfRef.OP_FIND_ANY;
    }

    public static TerminalOp<Integer, OptionalInt> makeInt(boolean mustFindFirst) {
        return mustFindFirst ? FindSink.OfInt.OP_FIND_FIRST : FindSink.OfInt.OP_FIND_ANY;
    }

    public static TerminalOp<Long, OptionalLong> makeLong(boolean mustFindFirst) {
        return mustFindFirst ? FindSink.OfLong.OP_FIND_FIRST : FindSink.OfLong.OP_FIND_ANY;
    }

    public static TerminalOp<Double, OptionalDouble> makeDouble(boolean mustFindFirst) {
        return mustFindFirst ? FindSink.OfDouble.OP_FIND_FIRST : FindSink.OfDouble.OP_FIND_ANY;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static final class FindOp<T, O> implements TerminalOp<T, O> {
        final O emptyValue;
        final int opFlags;
        final Predicate<O> presentPredicate;
        private final StreamShape shape;
        final Supplier<TerminalSink<T, O>> sinkSupplier;

        FindOp(boolean mustFindFirst, StreamShape shape, O emptyValue, Predicate<O> presentPredicate, Supplier<TerminalSink<T, O>> sinkSupplier) {
            this.opFlags = StreamOpFlag.IS_SHORT_CIRCUIT | (mustFindFirst ? 0 : StreamOpFlag.NOT_ORDERED);
            this.shape = shape;
            this.emptyValue = emptyValue;
            this.presentPredicate = presentPredicate;
            this.sinkSupplier = sinkSupplier;
        }

        @Override // java.util.stream.TerminalOp
        public int getOpFlags() {
            return this.opFlags;
        }

        @Override // java.util.stream.TerminalOp
        public StreamShape inputShape() {
            return this.shape;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.stream.TerminalOp
        public <S> O evaluateSequential(PipelineHelper<T> pipelineHelper, Spliterator<S> spliterator) {
            O o = (O) ((TerminalSink) pipelineHelper.wrapAndCopyInto(this.sinkSupplier.get(), spliterator)).get();
            return o != null ? o : this.emptyValue;
        }

        @Override // java.util.stream.TerminalOp
        public <P_IN> O evaluateParallel(PipelineHelper<T> helper, Spliterator<P_IN> spliterator) {
            boolean mustFindFirst = StreamOpFlag.ORDERED.isKnown(helper.getStreamAndOpFlags());
            return new FindTask(this, mustFindFirst, helper, spliterator).invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class FindSink<T, O> implements TerminalSink<T, O> {
        boolean hasValue;
        T value;

        FindSink() {
        }

        @Override // java.util.function.Consumer
        public void accept(T value) {
            if (!this.hasValue) {
                this.hasValue = true;
                this.value = value;
            }
        }

        @Override // java.util.stream.Sink
        public boolean cancellationRequested() {
            return this.hasValue;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static final class OfRef<T> extends FindSink<T, Optional<T>> {
            static final TerminalOp<?, ?> OP_FIND_FIRST = new FindOp(true, StreamShape.REFERENCE, Optional.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfRef$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((Optional) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfRef$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfRef();
                }
            });
            static final TerminalOp<?, ?> OP_FIND_ANY = new FindOp(false, StreamShape.REFERENCE, Optional.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfRef$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((Optional) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfRef$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfRef();
                }
            });

            @Override // java.util.function.Supplier
            public Optional<T> get() {
                if (this.hasValue) {
                    return Optional.of(this.value);
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static final class OfInt extends FindSink<Integer, OptionalInt> implements Sink.OfInt {
            static final TerminalOp<Integer, OptionalInt> OP_FIND_FIRST = new FindOp(true, StreamShape.INT_VALUE, OptionalInt.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfInt$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((OptionalInt) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfInt$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfInt();
                }
            });
            static final TerminalOp<Integer, OptionalInt> OP_FIND_ANY = new FindOp(false, StreamShape.INT_VALUE, OptionalInt.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfInt$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((OptionalInt) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfInt$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfInt();
                }
            });

            @Override // java.util.stream.Sink.OfInt
            public /* bridge */ /* synthetic */ void accept(Integer num) {
                super.accept((OfInt) num);
            }

            @Override // java.util.stream.Sink, java.util.stream.Sink.OfInt, java.util.function.IntConsumer
            public void accept(int value) {
                accept((OfInt) Integer.valueOf(value));
            }

            @Override // java.util.function.Supplier
            public OptionalInt get() {
                if (this.hasValue) {
                    return OptionalInt.of(((Integer) this.value).intValue());
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static final class OfLong extends FindSink<Long, OptionalLong> implements Sink.OfLong {
            static final TerminalOp<Long, OptionalLong> OP_FIND_FIRST = new FindOp(true, StreamShape.LONG_VALUE, OptionalLong.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfLong$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((OptionalLong) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfLong$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfLong();
                }
            });
            static final TerminalOp<Long, OptionalLong> OP_FIND_ANY = new FindOp(false, StreamShape.LONG_VALUE, OptionalLong.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfLong$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((OptionalLong) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfLong$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfLong();
                }
            });

            @Override // java.util.stream.Sink.OfLong
            public /* bridge */ /* synthetic */ void accept(Long l) {
                super.accept((OfLong) l);
            }

            @Override // java.util.stream.Sink, java.util.stream.Sink.OfLong, java.util.function.LongConsumer
            public void accept(long value) {
                accept((OfLong) Long.valueOf(value));
            }

            @Override // java.util.function.Supplier
            public OptionalLong get() {
                if (this.hasValue) {
                    return OptionalLong.of(((Long) this.value).longValue());
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static final class OfDouble extends FindSink<Double, OptionalDouble> implements Sink.OfDouble {
            static final TerminalOp<Double, OptionalDouble> OP_FIND_FIRST = new FindOp(true, StreamShape.DOUBLE_VALUE, OptionalDouble.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfDouble$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((OptionalDouble) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfDouble$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfDouble();
                }
            });
            static final TerminalOp<Double, OptionalDouble> OP_FIND_ANY = new FindOp(false, StreamShape.DOUBLE_VALUE, OptionalDouble.empty(), new Predicate() { // from class: java.util.stream.FindOps$FindSink$OfDouble$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((OptionalDouble) obj).isPresent();
                }
            }, new Supplier() { // from class: java.util.stream.FindOps$FindSink$OfDouble$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new FindOps.FindSink.OfDouble();
                }
            });

            @Override // java.util.stream.Sink.OfDouble
            public /* bridge */ /* synthetic */ void accept(Double d) {
                super.accept((OfDouble) d);
            }

            @Override // java.util.stream.Sink, java.util.function.DoubleConsumer
            public void accept(double value) {
                accept((OfDouble) Double.valueOf(value));
            }

            @Override // java.util.function.Supplier
            public OptionalDouble get() {
                if (this.hasValue) {
                    return OptionalDouble.of(((Double) this.value).doubleValue());
                }
                return null;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static final class FindTask<P_IN, P_OUT, O> extends AbstractShortCircuitTask<P_IN, P_OUT, O, FindTask<P_IN, P_OUT, O>> {
        private final boolean mustFindFirst;
        private final FindOp<P_OUT, O> op;

        FindTask(FindOp<P_OUT, O> op, boolean mustFindFirst, PipelineHelper<P_OUT> helper, Spliterator<P_IN> spliterator) {
            super(helper, spliterator);
            this.mustFindFirst = mustFindFirst;
            this.op = op;
        }

        FindTask(FindTask<P_IN, P_OUT, O> parent, Spliterator<P_IN> spliterator) {
            super(parent, spliterator);
            this.mustFindFirst = parent.mustFindFirst;
            this.op = parent.op;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.AbstractTask
        public FindTask<P_IN, P_OUT, O> makeChild(Spliterator<P_IN> spliterator) {
            return new FindTask<>(this, spliterator);
        }

        @Override // java.util.stream.AbstractShortCircuitTask
        protected O getEmptyResult() {
            return this.op.emptyValue;
        }

        private void foundResult(O answer) {
            if (isLeftmostNode()) {
                shortCircuit(answer);
            } else {
                cancelLaterNodes();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.AbstractTask
        public O doLeaf() {
            O o = (O) ((TerminalSink) this.helper.wrapAndCopyInto(this.op.sinkSupplier.get(), this.spliterator)).get();
            if (!this.mustFindFirst) {
                if (o != null) {
                    shortCircuit(o);
                }
                return null;
            }
            if (o == null) {
                return null;
            }
            foundResult(o);
            return o;
        }

        @Override // java.util.stream.AbstractTask, java.util.concurrent.CountedCompleter
        public void onCompletion(CountedCompleter<?> caller) {
            if (this.mustFindFirst) {
                FindTask<P_IN, P_OUT, O> child = (FindTask) this.leftChild;
                FindTask<P_IN, P_OUT, O> p = null;
                while (true) {
                    if (child != p) {
                        O result = child.getLocalResult();
                        if (result == null || !this.op.presentPredicate.test(result)) {
                            p = child;
                            child = (FindTask) this.rightChild;
                        } else {
                            setLocalResult(result);
                            foundResult(result);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            super.onCompletion(caller);
        }
    }
}
