package io.reactivex.internal.operators.single;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.a.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SingleInternalHelper {
    private SingleInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum NoSuchElementCallable implements Callable<NoSuchElementException> {
        INSTANCE;

        public static NoSuchElementCallable valueOf(String str) {
            return (NoSuchElementCallable) ZeusTransformUtils.preCheckCast(Enum.valueOf(NoSuchElementCallable.class, str), NoSuchElementCallable.class, "com.byted.broadcast.lite");
        }

        @Override // java.util.concurrent.Callable
        public NoSuchElementException call() throws Exception {
            return new NoSuchElementException();
        }
    }

    public static <T> Callable<NoSuchElementException> emptyThrower() {
        return NoSuchElementCallable.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum ToFlowable implements Function<SingleSource, b> {
        INSTANCE;

        public static ToFlowable valueOf(String str) {
            return (ToFlowable) ZeusTransformUtils.preCheckCast(Enum.valueOf(ToFlowable.class, str), ToFlowable.class, "com.byted.broadcast.lite");
        }

        @Override // io.reactivex.functions.Function
        public /* synthetic */ b apply(SingleSource singleSource) throws Exception {
            return apply2((SingleSource) ZeusTransformUtils.preCheckCast(singleSource, SingleSource.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: apply, reason: avoid collision after fix types in other method */
        public b apply2(SingleSource singleSource) {
            return new SingleToFlowable((SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite"));
        }
    }

    public static <T> Function<SingleSource<? extends T>, b<? extends T>> toFlowable() {
        return ToFlowable.INSTANCE;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class ToFlowableIterator<T> implements Iterator<Flowable<T>> {
        private final Iterator<? extends SingleSource<? extends T>> sit;

        ToFlowableIterator(Iterator<? extends SingleSource<? extends T>> it) {
            this.sit = (Iterator) ZeusTransformUtils.wrapperContextForParams(it, Iterator.class, "com.byted.broadcast.lite");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.sit.hasNext();
        }

        @Override // java.util.Iterator
        public Flowable<T> next() {
            return new SingleToFlowable((SingleSource) ZeusTransformUtils.preCheckCast(this.sit.next(), SingleSource.class, "com.byted.broadcast.lite"));
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class ToFlowableIterable<T> implements Iterable<Flowable<T>> {
        private final Iterable<? extends SingleSource<? extends T>> sources;

        ToFlowableIterable(Iterable<? extends SingleSource<? extends T>> iterable) {
            this.sources = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        }

        @Override // java.lang.Iterable
        public Iterator<Flowable<T>> iterator() {
            return new ToFlowableIterator(this.sources.iterator());
        }
    }

    public static <T> Iterable<? extends Flowable<T>> iterableToFlowable(Iterable<? extends SingleSource<? extends T>> iterable) {
        return new ToFlowableIterable((Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum ToObservable implements Function<SingleSource, Observable> {
        INSTANCE;

        public static ToObservable valueOf(String str) {
            return (ToObservable) ZeusTransformUtils.preCheckCast(Enum.valueOf(ToObservable.class, str), ToObservable.class, "com.byted.broadcast.lite");
        }

        @Override // io.reactivex.functions.Function
        public /* synthetic */ Observable apply(SingleSource singleSource) throws Exception {
            return apply2((SingleSource) ZeusTransformUtils.preCheckCast(singleSource, SingleSource.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: apply, reason: avoid collision after fix types in other method */
        public Observable apply2(SingleSource singleSource) {
            return new SingleToObservable((SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite"));
        }
    }

    public static <T> Function<SingleSource<? extends T>, Observable<? extends T>> toObservable() {
        return ToObservable.INSTANCE;
    }
}
