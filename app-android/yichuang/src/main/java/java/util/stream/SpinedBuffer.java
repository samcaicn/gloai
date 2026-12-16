package java.util.stream;

import android.R;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SpinedBuffer<E> extends AbstractSpinedBuffer implements Consumer<E>, Iterable<E> {
    private static final int SPLITERATOR_CHARACTERISTICS = 16464;
    protected E[] curChunk;
    protected E[][] spine;

    @Override // java.util.stream.AbstractSpinedBuffer
    public /* bridge */ /* synthetic */ long count() {
        return super.count();
    }

    @Override // java.util.stream.AbstractSpinedBuffer
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public SpinedBuffer(int i) {
        super(i);
        this.curChunk = (E[]) new Object[1 << this.initialChunkPower];
    }

    public SpinedBuffer() {
        this.curChunk = (E[]) new Object[1 << this.initialChunkPower];
    }

    protected long capacity() {
        if (this.spineIndex == 0) {
            return this.curChunk.length;
        }
        return this.priorElementCount[this.spineIndex] + this.spine[this.spineIndex].length;
    }

    private void inflateSpine() {
        if (this.spine == null) {
            this.spine = (E[][]) new Object[8];
            this.priorElementCount = new long[8];
            this.spine[0] = this.curChunk;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void ensureCapacity(long j) {
        long capacity = capacity();
        if (j > capacity) {
            inflateSpine();
            int i = this.spineIndex;
            while (true) {
                i++;
                if (j > capacity) {
                    if (i >= this.spine.length) {
                        int length = this.spine.length * 2;
                        this.spine = (E[][]) ((Object[][]) Arrays.copyOf(this.spine, length));
                        this.priorElementCount = Arrays.copyOf(this.priorElementCount, length);
                    }
                    int chunkSize = chunkSize(i);
                    ((E[][]) this.spine)[i] = new Object[chunkSize];
                    this.priorElementCount[i] = this.priorElementCount[i - 1] + this.spine[i - 1].length;
                    capacity += chunkSize;
                } else {
                    return;
                }
            }
        }
    }

    protected void increaseCapacity() {
        ensureCapacity(capacity() + 1);
    }

    public E get(long index) {
        if (this.spineIndex == 0) {
            if (index < this.elementIndex) {
                return this.curChunk[(int) index];
            }
            throw new IndexOutOfBoundsException(Long.toString(index));
        }
        if (index >= count()) {
            throw new IndexOutOfBoundsException(Long.toString(index));
        }
        for (int j = 0; j <= this.spineIndex; j++) {
            if (index < this.priorElementCount[j] + this.spine[j].length) {
                return this.spine[j][(int) (index - this.priorElementCount[j])];
            }
        }
        throw new IndexOutOfBoundsException(Long.toString(index));
    }

    public void copyInto(E[] array, int offset) {
        long finalOffset = offset + count();
        if (finalOffset > array.length || finalOffset < offset) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.spineIndex == 0) {
            System.arraycopy(this.curChunk, 0, array, offset, this.elementIndex);
            return;
        }
        for (int i = 0; i < this.spineIndex; i++) {
            System.arraycopy(this.spine[i], 0, array, offset, this.spine[i].length);
            offset += this.spine[i].length;
        }
        int i2 = this.elementIndex;
        if (i2 > 0) {
            System.arraycopy(this.curChunk, 0, array, offset, this.elementIndex);
        }
    }

    public E[] asArray(IntFunction<E[]> arrayFactory) {
        long size = count();
        if (size >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        E[] result = arrayFactory.apply((int) size);
        copyInto(result, 0);
        return result;
    }

    @Override // java.util.stream.AbstractSpinedBuffer
    public void clear() {
        if (this.spine != null) {
            this.curChunk = this.spine[0];
            for (int i = 0; i < this.curChunk.length; i++) {
                this.curChunk[i] = null;
            }
            this.spine = null;
            this.priorElementCount = null;
        } else {
            for (int i2 = 0; i2 < this.elementIndex; i2++) {
                this.curChunk[i2] = null;
            }
        }
        this.elementIndex = 0;
        this.spineIndex = 0;
    }

    @Override // java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return Spliterators.iterator(spliterator());
    }

    public void forEach(Consumer<? super E> consumer) {
        for (int i = 0; i < this.spineIndex; i++) {
            for (R.color colorVar : this.spine[i]) {
                consumer.accept(colorVar);
            }
        }
        for (int i2 = 0; i2 < this.elementIndex; i2++) {
            consumer.accept(this.curChunk[i2]);
        }
    }

    public void accept(E e) {
        if (this.elementIndex == this.curChunk.length) {
            inflateSpine();
            if (this.spineIndex + 1 >= this.spine.length || this.spine[this.spineIndex + 1] == null) {
                increaseCapacity();
            }
            this.elementIndex = 0;
            this.spineIndex++;
            this.curChunk = this.spine[this.spineIndex];
        }
        E[] eArr = this.curChunk;
        int i = this.elementIndex;
        this.elementIndex = i + 1;
        eArr[i] = e;
    }

    public String toString() {
        final List<E> list = new ArrayList<>();
        Objects.requireNonNull(list);
        forEach(new Consumer() { // from class: java.util.stream.SpinedBuffer$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                List.this.add(obj);
            }
        });
        return "SpinedBuffer:" + list.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: java.util.stream.SpinedBuffer$1Splitr, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class C1Splitr implements Spliterator<E> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        final int lastSpineElementFence;
        final int lastSpineIndex;
        E[] splChunk;
        int splElementIndex;
        int splSpineIndex;

        C1Splitr(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
            this.splSpineIndex = firstSpineIndex;
            this.lastSpineIndex = lastSpineIndex;
            this.splElementIndex = firstSpineElementIndex;
            this.lastSpineElementFence = lastSpineElementFence;
            this.splChunk = SpinedBuffer.this.spine == null ? SpinedBuffer.this.curChunk : SpinedBuffer.this.spine[firstSpineIndex];
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            if (this.splSpineIndex == this.lastSpineIndex) {
                return this.lastSpineElementFence - this.splElementIndex;
            }
            return ((SpinedBuffer.this.priorElementCount[this.lastSpineIndex] + this.lastSpineElementFence) - SpinedBuffer.this.priorElementCount[this.splSpineIndex]) - this.splElementIndex;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return SpinedBuffer.SPLITERATOR_CHARACTERISTICS;
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            if (this.splSpineIndex >= this.lastSpineIndex && (this.splSpineIndex != this.lastSpineIndex || this.splElementIndex >= this.lastSpineElementFence)) {
                return false;
            }
            E[] eArr = this.splChunk;
            int i = this.splElementIndex;
            this.splElementIndex = i + 1;
            consumer.accept(eArr[i]);
            if (this.splElementIndex == this.splChunk.length) {
                this.splElementIndex = 0;
                this.splSpineIndex++;
                if (SpinedBuffer.this.spine != null && this.splSpineIndex <= this.lastSpineIndex) {
                    this.splChunk = SpinedBuffer.this.spine[this.splSpineIndex];
                }
            }
            return true;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            if (this.splSpineIndex < this.lastSpineIndex || (this.splSpineIndex == this.lastSpineIndex && this.splElementIndex < this.lastSpineElementFence)) {
                int i = this.splElementIndex;
                for (int i2 = this.splSpineIndex; i2 < this.lastSpineIndex; i2++) {
                    R.color[] colorVarArr = SpinedBuffer.this.spine[i2];
                    while (i < colorVarArr.length) {
                        consumer.accept(colorVarArr[i]);
                        i++;
                    }
                    i = 0;
                }
                E[] eArr = this.splSpineIndex == this.lastSpineIndex ? this.splChunk : (E[]) SpinedBuffer.this.spine[this.lastSpineIndex];
                int i3 = this.lastSpineElementFence;
                while (i < i3) {
                    consumer.accept(eArr[i]);
                    i++;
                }
                this.splSpineIndex = this.lastSpineIndex;
                this.splElementIndex = this.lastSpineElementFence;
            }
        }

        @Override // java.util.Spliterator
        public Spliterator<E> trySplit() {
            int t;
            if (this.splSpineIndex < this.lastSpineIndex) {
                Spliterator<E> ret = new C1Splitr(this.splSpineIndex, this.lastSpineIndex - 1, this.splElementIndex, SpinedBuffer.this.spine[this.lastSpineIndex - 1].length);
                this.splSpineIndex = this.lastSpineIndex;
                this.splElementIndex = 0;
                this.splChunk = SpinedBuffer.this.spine[this.splSpineIndex];
                return ret;
            }
            if (this.splSpineIndex != this.lastSpineIndex || (t = (this.lastSpineElementFence - this.splElementIndex) / 2) == 0) {
                return null;
            }
            Spliterator<E> ret2 = Arrays.spliterator(this.splChunk, this.splElementIndex, this.splElementIndex + t);
            this.splElementIndex += t;
            return ret2;
        }
    }

    public Spliterator<E> spliterator() {
        return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class OfPrimitive<E, T_ARR, T_CONS> extends AbstractSpinedBuffer implements Iterable<E> {
        T_ARR curChunk;
        T_ARR[] spine;

        protected abstract void arrayForEach(T_ARR t_arr, int i, int i2, T_CONS t_cons);

        protected abstract int arrayLength(T_ARR t_arr);

        public abstract void forEach(Consumer<? super E> consumer);

        public abstract Iterator<E> iterator();

        public abstract T_ARR newArray(int i);

        protected abstract T_ARR[] newArrayArray(int i);

        OfPrimitive(int initialCapacity) {
            super(initialCapacity);
            this.curChunk = newArray(1 << this.initialChunkPower);
        }

        OfPrimitive() {
            this.curChunk = newArray(1 << this.initialChunkPower);
        }

        protected long capacity() {
            if (this.spineIndex == 0) {
                return arrayLength(this.curChunk);
            }
            return this.priorElementCount[this.spineIndex] + arrayLength(this.spine[this.spineIndex]);
        }

        private void inflateSpine() {
            if (this.spine == null) {
                this.spine = newArrayArray(8);
                this.priorElementCount = new long[8];
                this.spine[0] = this.curChunk;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void ensureCapacity(long j) {
            long capacity = capacity();
            if (j > capacity) {
                inflateSpine();
                int i = this.spineIndex;
                while (true) {
                    i++;
                    if (j > capacity) {
                        if (i >= this.spine.length) {
                            int length = this.spine.length * 2;
                            this.spine = (T_ARR[]) Arrays.copyOf(this.spine, length);
                            this.priorElementCount = Arrays.copyOf(this.priorElementCount, length);
                        }
                        int chunkSize = chunkSize(i);
                        this.spine[i] = newArray(chunkSize);
                        this.priorElementCount[i] = this.priorElementCount[i - 1] + arrayLength(this.spine[i - 1]);
                        capacity += chunkSize;
                    } else {
                        return;
                    }
                }
            }
        }

        protected void increaseCapacity() {
            ensureCapacity(capacity() + 1);
        }

        protected int chunkFor(long index) {
            if (this.spineIndex == 0) {
                if (index < this.elementIndex) {
                    return 0;
                }
                throw new IndexOutOfBoundsException(Long.toString(index));
            }
            if (index >= count()) {
                throw new IndexOutOfBoundsException(Long.toString(index));
            }
            for (int j = 0; j <= this.spineIndex; j++) {
                if (index < this.priorElementCount[j] + arrayLength(this.spine[j])) {
                    return j;
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(index));
        }

        public void copyInto(T_ARR array, int offset) {
            long finalOffset = offset + count();
            if (finalOffset > arrayLength(array) || finalOffset < offset) {
                throw new IndexOutOfBoundsException("does not fit");
            }
            if (this.spineIndex == 0) {
                System.arraycopy(this.curChunk, 0, array, offset, this.elementIndex);
                return;
            }
            for (int i = 0; i < this.spineIndex; i++) {
                System.arraycopy(this.spine[i], 0, array, offset, arrayLength(this.spine[i]));
                offset += arrayLength(this.spine[i]);
            }
            int i2 = this.elementIndex;
            if (i2 > 0) {
                System.arraycopy(this.curChunk, 0, array, offset, this.elementIndex);
            }
        }

        public T_ARR asPrimitiveArray() {
            long size = count();
            if (size >= 2147483639) {
                throw new IllegalArgumentException("Stream size exceeds max array size");
            }
            T_ARR result = newArray((int) size);
            copyInto(result, 0);
            return result;
        }

        protected void preAccept() {
            if (this.elementIndex == arrayLength(this.curChunk)) {
                inflateSpine();
                if (this.spineIndex + 1 >= this.spine.length || this.spine[this.spineIndex + 1] == null) {
                    increaseCapacity();
                }
                this.elementIndex = 0;
                this.spineIndex++;
                this.curChunk = this.spine[this.spineIndex];
            }
        }

        @Override // java.util.stream.AbstractSpinedBuffer
        public void clear() {
            if (this.spine != null) {
                this.curChunk = this.spine[0];
                this.spine = null;
                this.priorElementCount = null;
            }
            this.elementIndex = 0;
            this.spineIndex = 0;
        }

        public void forEach(T_CONS consumer) {
            for (int j = 0; j < this.spineIndex; j++) {
                arrayForEach(this.spine[j], 0, arrayLength(this.spine[j]), consumer);
            }
            arrayForEach(this.curChunk, 0, this.elementIndex, consumer);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        abstract class BaseSpliterator<T_SPLITR extends Spliterator.OfPrimitive<E, T_CONS, T_SPLITR>> implements Spliterator.OfPrimitive<E, T_CONS, T_SPLITR> {
            static final /* synthetic */ boolean $assertionsDisabled = false;
            final int lastSpineElementFence;
            final int lastSpineIndex;
            T_ARR splChunk;
            int splElementIndex;
            int splSpineIndex;

            abstract void arrayForOne(T_ARR t_arr, int i, T_CONS t_cons);

            abstract T_SPLITR arraySpliterator(T_ARR t_arr, int i, int i2);

            abstract T_SPLITR newSpliterator(int i, int i2, int i3, int i4);

            BaseSpliterator(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
                this.splSpineIndex = firstSpineIndex;
                this.lastSpineIndex = lastSpineIndex;
                this.splElementIndex = firstSpineElementIndex;
                this.lastSpineElementFence = lastSpineElementFence;
                this.splChunk = OfPrimitive.this.spine == null ? OfPrimitive.this.curChunk : OfPrimitive.this.spine[firstSpineIndex];
            }

            @Override // java.util.Spliterator
            public long estimateSize() {
                if (this.splSpineIndex == this.lastSpineIndex) {
                    return this.lastSpineElementFence - this.splElementIndex;
                }
                return ((OfPrimitive.this.priorElementCount[this.lastSpineIndex] + this.lastSpineElementFence) - OfPrimitive.this.priorElementCount[this.splSpineIndex]) - this.splElementIndex;
            }

            @Override // java.util.Spliterator
            public int characteristics() {
                return SpinedBuffer.SPLITERATOR_CHARACTERISTICS;
            }

            @Override // java.util.Spliterator.OfPrimitive
            public boolean tryAdvance(T_CONS consumer) {
                Objects.requireNonNull(consumer);
                if (this.splSpineIndex >= this.lastSpineIndex && (this.splSpineIndex != this.lastSpineIndex || this.splElementIndex >= this.lastSpineElementFence)) {
                    return false;
                }
                T_ARR t_arr = this.splChunk;
                int i = this.splElementIndex;
                this.splElementIndex = i + 1;
                arrayForOne(t_arr, i, consumer);
                if (this.splElementIndex == OfPrimitive.this.arrayLength(this.splChunk)) {
                    this.splElementIndex = 0;
                    this.splSpineIndex++;
                    if (OfPrimitive.this.spine != null && this.splSpineIndex <= this.lastSpineIndex) {
                        this.splChunk = OfPrimitive.this.spine[this.splSpineIndex];
                    }
                }
                return true;
            }

            @Override // java.util.Spliterator.OfPrimitive
            public void forEachRemaining(T_CONS consumer) {
                Objects.requireNonNull(consumer);
                if (this.splSpineIndex < this.lastSpineIndex || (this.splSpineIndex == this.lastSpineIndex && this.splElementIndex < this.lastSpineElementFence)) {
                    int i = this.splElementIndex;
                    for (int sp = this.splSpineIndex; sp < this.lastSpineIndex; sp++) {
                        T_ARR chunk = OfPrimitive.this.spine[sp];
                        OfPrimitive.this.arrayForEach(chunk, i, OfPrimitive.this.arrayLength(chunk), consumer);
                        i = 0;
                    }
                    int sp2 = this.splSpineIndex;
                    OfPrimitive.this.arrayForEach(sp2 == this.lastSpineIndex ? this.splChunk : OfPrimitive.this.spine[this.lastSpineIndex], i, this.lastSpineElementFence, consumer);
                    this.splSpineIndex = this.lastSpineIndex;
                    this.splElementIndex = this.lastSpineElementFence;
                }
            }

            @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
            public T_SPLITR trySplit() {
                int t;
                if (this.splSpineIndex < this.lastSpineIndex) {
                    T_SPLITR ret = newSpliterator(this.splSpineIndex, this.lastSpineIndex - 1, this.splElementIndex, OfPrimitive.this.arrayLength(OfPrimitive.this.spine[this.lastSpineIndex - 1]));
                    this.splSpineIndex = this.lastSpineIndex;
                    this.splElementIndex = 0;
                    this.splChunk = OfPrimitive.this.spine[this.splSpineIndex];
                    return ret;
                }
                if (this.splSpineIndex != this.lastSpineIndex || (t = (this.lastSpineElementFence - this.splElementIndex) / 2) == 0) {
                    return null;
                }
                T_SPLITR ret2 = arraySpliterator(this.splChunk, this.splElementIndex, t);
                this.splElementIndex += t;
                return ret2;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class OfInt extends OfPrimitive<Integer, int[], IntConsumer> implements IntConsumer {
        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ Object asPrimitiveArray() {
            return super.asPrimitiveArray();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ void copyInto(Object obj, int i) {
            super.copyInto(obj, i);
        }

        @Override // java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ long count() {
            return super.count();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ void forEach(Object obj) {
            super.forEach((OfInt) obj);
        }

        @Override // java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ boolean isEmpty() {
            return super.isEmpty();
        }

        public OfInt() {
        }

        public OfInt(int initialCapacity) {
            super(initialCapacity);
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable
        public void forEach(Consumer<? super Integer> consumer) {
            if (consumer instanceof IntConsumer) {
                forEach((IntConsumer) consumer);
                return;
            }
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling SpinedBuffer.OfInt.forEach(Consumer)");
            }
            spliterator().forEachRemaining(consumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public int[][] newArrayArray(int size) {
            return new int[size];
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public int[] newArray(int size) {
            return new int[size];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public int arrayLength(int[] array) {
            return array.length;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public void arrayForEach(int[] array, int from, int to, IntConsumer consumer) {
            for (int i = from; i < to; i++) {
                consumer.accept(array[i]);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(int i) {
            preAccept();
            int[] iArr = (int[]) this.curChunk;
            int i2 = this.elementIndex;
            this.elementIndex = i2 + 1;
            iArr[i2] = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int get(long index) {
            int ch = chunkFor(index);
            if (this.spineIndex == 0 && ch == 0) {
                return ((int[]) this.curChunk)[(int) index];
            }
            return ((int[][]) this.spine)[ch][(int) (index - this.priorElementCount[ch])];
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable, java.util.Set
        public PrimitiveIterator.OfInt iterator() {
            return Spliterators.iterator(spliterator());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: java.util.stream.SpinedBuffer$OfInt$1Splitr, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public class C1Splitr extends OfPrimitive<Integer, int[], IntConsumer>.BaseSpliterator<Spliterator.OfInt> implements Spliterator.OfInt {
            @Override // java.util.Spliterator.OfInt
            public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
                super.forEachRemaining((C1Splitr) intConsumer);
            }

            @Override // java.util.Spliterator.OfInt
            public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
                return super.tryAdvance((C1Splitr) intConsumer);
            }

            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator, java.util.Spliterator.OfPrimitive, java.util.Spliterator
            public /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
                return (Spliterator.OfInt) super.trySplit();
            }

            C1Splitr(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
                super(firstSpineIndex, lastSpineIndex, firstSpineElementIndex, lastSpineElementFence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfInt newSpliterator(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
                return new C1Splitr(firstSpineIndex, lastSpineIndex, firstSpineElementIndex, lastSpineElementFence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public void arrayForOne(int[] array, int index, IntConsumer consumer) {
                consumer.accept(array[index]);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfInt arraySpliterator(int[] array, int offset, int len) {
                return Arrays.spliterator(array, offset, offset + len);
            }
        }

        @Override // java.lang.Iterable
        public Spliterator.OfInt spliterator() {
            return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
        }

        public String toString() {
            int[] array = (int[]) asPrimitiveArray();
            if (array.length < 200) {
                return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(array.length), Integer.valueOf(this.spineIndex), Arrays.toString(array));
            }
            int[] array2 = Arrays.copyOf(array, HttpURLConnection.HTTP_OK);
            return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(array.length), Integer.valueOf(this.spineIndex), Arrays.toString(array2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class OfLong extends OfPrimitive<Long, long[], LongConsumer> implements LongConsumer {
        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ Object asPrimitiveArray() {
            return super.asPrimitiveArray();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ void copyInto(Object obj, int i) {
            super.copyInto(obj, i);
        }

        @Override // java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ long count() {
            return super.count();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ void forEach(Object obj) {
            super.forEach((OfLong) obj);
        }

        @Override // java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ boolean isEmpty() {
            return super.isEmpty();
        }

        public OfLong() {
        }

        public OfLong(int initialCapacity) {
            super(initialCapacity);
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable
        public void forEach(Consumer<? super Long> consumer) {
            if (consumer instanceof LongConsumer) {
                forEach((LongConsumer) consumer);
                return;
            }
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
            }
            spliterator().forEachRemaining(consumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public long[][] newArrayArray(int size) {
            return new long[size];
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public long[] newArray(int size) {
            return new long[size];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public int arrayLength(long[] array) {
            return array.length;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public void arrayForEach(long[] array, int from, int to, LongConsumer consumer) {
            for (int i = from; i < to; i++) {
                consumer.accept(array[i]);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(long i) {
            preAccept();
            long[] jArr = (long[]) this.curChunk;
            int i2 = this.elementIndex;
            this.elementIndex = i2 + 1;
            jArr[i2] = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public long get(long index) {
            int ch = chunkFor(index);
            if (this.spineIndex == 0 && ch == 0) {
                return ((long[]) this.curChunk)[(int) index];
            }
            return ((long[][]) this.spine)[ch][(int) (index - this.priorElementCount[ch])];
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable, java.util.Set
        public PrimitiveIterator.OfLong iterator() {
            return Spliterators.iterator(spliterator());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: java.util.stream.SpinedBuffer$OfLong$1Splitr, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public class C1Splitr extends OfPrimitive<Long, long[], LongConsumer>.BaseSpliterator<Spliterator.OfLong> implements Spliterator.OfLong {
            @Override // java.util.Spliterator.OfLong
            public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
                super.forEachRemaining((C1Splitr) longConsumer);
            }

            @Override // java.util.Spliterator.OfLong
            public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
                return super.tryAdvance((C1Splitr) longConsumer);
            }

            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator, java.util.Spliterator.OfPrimitive, java.util.Spliterator
            public /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
                return (Spliterator.OfLong) super.trySplit();
            }

            C1Splitr(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
                super(firstSpineIndex, lastSpineIndex, firstSpineElementIndex, lastSpineElementFence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfLong newSpliterator(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
                return new C1Splitr(firstSpineIndex, lastSpineIndex, firstSpineElementIndex, lastSpineElementFence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public void arrayForOne(long[] array, int index, LongConsumer consumer) {
                consumer.accept(array[index]);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfLong arraySpliterator(long[] array, int offset, int len) {
                return Arrays.spliterator(array, offset, offset + len);
            }
        }

        @Override // java.lang.Iterable
        public Spliterator.OfLong spliterator() {
            return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
        }

        public String toString() {
            long[] array = (long[]) asPrimitiveArray();
            if (array.length < 200) {
                return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(array.length), Integer.valueOf(this.spineIndex), Arrays.toString(array));
            }
            long[] array2 = Arrays.copyOf(array, HttpURLConnection.HTTP_OK);
            return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(array.length), Integer.valueOf(this.spineIndex), Arrays.toString(array2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class OfDouble extends OfPrimitive<Double, double[], DoubleConsumer> implements DoubleConsumer {
        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ Object asPrimitiveArray() {
            return super.asPrimitiveArray();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ void clear() {
            super.clear();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ void copyInto(Object obj, int i) {
            super.copyInto(obj, i);
        }

        @Override // java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ long count() {
            return super.count();
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.util.stream.Node.OfPrimitive
        public /* bridge */ /* synthetic */ void forEach(Object obj) {
            super.forEach((OfDouble) obj);
        }

        @Override // java.util.stream.AbstractSpinedBuffer
        public /* bridge */ /* synthetic */ boolean isEmpty() {
            return super.isEmpty();
        }

        public OfDouble() {
        }

        public OfDouble(int initialCapacity) {
            super(initialCapacity);
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable
        public void forEach(Consumer<? super Double> consumer) {
            if (consumer instanceof DoubleConsumer) {
                forEach((DoubleConsumer) consumer);
                return;
            }
            if (Tripwire.ENABLED) {
                Tripwire.trip(getClass(), "{0} calling SpinedBuffer.OfDouble.forEach(Consumer)");
            }
            spliterator().forEachRemaining(consumer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public double[][] newArrayArray(int size) {
            return new double[size];
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public double[] newArray(int size) {
            return new double[size];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public int arrayLength(double[] array) {
            return array.length;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.util.stream.SpinedBuffer.OfPrimitive
        public void arrayForEach(double[] array, int from, int to, DoubleConsumer consumer) {
            for (int i = from; i < to; i++) {
                consumer.accept(array[i]);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(double i) {
            preAccept();
            double[] dArr = (double[]) this.curChunk;
            int i2 = this.elementIndex;
            this.elementIndex = i2 + 1;
            dArr[i2] = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public double get(long index) {
            int ch = chunkFor(index);
            if (this.spineIndex == 0 && ch == 0) {
                return ((double[]) this.curChunk)[(int) index];
            }
            return ((double[][]) this.spine)[ch][(int) (index - this.priorElementCount[ch])];
        }

        @Override // java.util.stream.SpinedBuffer.OfPrimitive, java.lang.Iterable, java.util.Set
        public PrimitiveIterator.OfDouble iterator() {
            return Spliterators.iterator(spliterator());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: java.util.stream.SpinedBuffer$OfDouble$1Splitr, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public class C1Splitr extends OfPrimitive<Double, double[], DoubleConsumer>.BaseSpliterator<Spliterator.OfDouble> implements Spliterator.OfDouble {
            @Override // java.util.Spliterator.OfDouble
            public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
                super.forEachRemaining((C1Splitr) doubleConsumer);
            }

            @Override // java.util.Spliterator.OfDouble
            public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
                return super.tryAdvance((C1Splitr) doubleConsumer);
            }

            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator, java.util.Spliterator.OfPrimitive, java.util.Spliterator
            public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
                return (Spliterator.OfDouble) super.trySplit();
            }

            C1Splitr(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
                super(firstSpineIndex, lastSpineIndex, firstSpineElementIndex, lastSpineElementFence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfDouble newSpliterator(int firstSpineIndex, int lastSpineIndex, int firstSpineElementIndex, int lastSpineElementFence) {
                return new C1Splitr(firstSpineIndex, lastSpineIndex, firstSpineElementIndex, lastSpineElementFence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public void arrayForOne(double[] array, int index, DoubleConsumer consumer) {
                consumer.accept(array[index]);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // java.util.stream.SpinedBuffer.OfPrimitive.BaseSpliterator
            public Spliterator.OfDouble arraySpliterator(double[] array, int offset, int len) {
                return Arrays.spliterator(array, offset, offset + len);
            }
        }

        @Override // java.lang.Iterable
        public Spliterator.OfDouble spliterator() {
            return new C1Splitr(0, this.spineIndex, 0, this.elementIndex);
        }

        public String toString() {
            double[] array = (double[]) asPrimitiveArray();
            if (array.length < 200) {
                return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(array.length), Integer.valueOf(this.spineIndex), Arrays.toString(array));
            }
            double[] array2 = Arrays.copyOf(array, HttpURLConnection.HTTP_OK);
            return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(array.length), Integer.valueOf(this.spineIndex), Arrays.toString(array2));
        }
    }
}
