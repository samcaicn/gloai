package java.nio;

import java.util.Spliterator;
import java.util.function.IntConsumer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CharBufferSpliterator implements Spliterator.OfInt {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final CharBuffer buffer;
    private int index;
    private final int limit;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharBufferSpliterator(CharBuffer buffer) {
        this(buffer, buffer.position(), buffer.limit());
    }

    CharBufferSpliterator(CharBuffer buffer, int origin, int limit) {
        this.buffer = buffer;
        this.index = origin <= limit ? origin : limit;
        this.limit = limit;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public Spliterator.OfInt trySplit() {
        int lo = this.index;
        int mid = (this.limit + lo) >>> 1;
        if (lo >= mid) {
            return null;
        }
        CharBuffer charBuffer = this.buffer;
        this.index = mid;
        return new CharBufferSpliterator(charBuffer, lo, mid);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
    public void forEachRemaining(IntConsumer action) {
        if (action == null) {
            throw new NullPointerException();
        }
        CharBuffer cb = this.buffer;
        int hi = this.limit;
        this.index = hi;
        for (int i = this.index; i < hi; i++) {
            action.accept(cb.getUnchecked(i));
        }
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
    public boolean tryAdvance(IntConsumer action) {
        if (action == null) {
            throw new NullPointerException();
        }
        if (this.index >= 0 && this.index < this.limit) {
            CharBuffer charBuffer = this.buffer;
            int i = this.index;
            this.index = i + 1;
            action.accept(charBuffer.getUnchecked(i));
            return true;
        }
        return false;
    }

    @Override // java.util.Spliterator
    public long estimateSize() {
        return this.limit - this.index;
    }

    @Override // java.util.Spliterator
    public int characteristics() {
        return 16464;
    }
}
