package java.lang;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.IntConsumer;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface CharSequence {
    char charAt(int i);

    int length();

    CharSequence subSequence(int i, int i2);

    String toString();

    default boolean isEmpty() {
        return length() == 0;
    }

    default IntStream chars() {
        return StreamSupport.intStream(new Supplier() { // from class: java.lang.CharSequence$$ExternalSyntheticLambda1
            @Override // java.util.function.Supplier
            public final Object get() {
                Spliterator.OfInt lambda$chars$0;
                lambda$chars$0 = CharSequence.this.lambda$chars$0();
                return lambda$chars$0;
            }
        }, 16464, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default Spliterator.OfInt lambda$chars$0() {
        return Spliterators.spliterator(new PrimitiveIterator.OfInt() { // from class: java.lang.CharSequence.1CharIterator
            int cur = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.cur < CharSequence.this.length();
            }

            @Override // java.util.PrimitiveIterator.OfInt
            public int nextInt() {
                if (hasNext()) {
                    CharSequence charSequence = CharSequence.this;
                    int i = this.cur;
                    this.cur = i + 1;
                    return charSequence.charAt(i);
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.PrimitiveIterator.OfInt, java.util.PrimitiveIterator
            public void forEachRemaining(IntConsumer block) {
                while (this.cur < CharSequence.this.length()) {
                    block.accept(CharSequence.this.charAt(this.cur));
                    this.cur++;
                }
            }
        }, length(), 16);
    }

    default IntStream codePoints() {
        return StreamSupport.intStream(new Supplier() { // from class: java.lang.CharSequence$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                Spliterator.OfInt lambda$codePoints$1;
                lambda$codePoints$1 = CharSequence.this.lambda$codePoints$1();
                return lambda$codePoints$1;
            }
        }, 16, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default Spliterator.OfInt lambda$codePoints$1() {
        return Spliterators.spliteratorUnknownSize(new PrimitiveIterator.OfInt() { // from class: java.lang.CharSequence.1CodePointIterator
            int cur = 0;

            @Override // java.util.PrimitiveIterator.OfInt, java.util.PrimitiveIterator
            public void forEachRemaining(IntConsumer block) {
                int i;
                Throwable th;
                int length = CharSequence.this.length();
                int i2 = this.cur;
                while (i2 < length) {
                    try {
                        i = i2 + 1;
                        try {
                            char c1 = CharSequence.this.charAt(i2);
                            if (Character.isHighSurrogate(c1) && i < length) {
                                char c2 = CharSequence.this.charAt(i);
                                if (Character.isLowSurrogate(c2)) {
                                    block.accept(Character.toCodePoint(c1, c2));
                                    i2 = i + 1;
                                } else {
                                    block.accept(c1);
                                    i2 = i;
                                }
                            }
                            block.accept(c1);
                            i2 = i;
                        } catch (Throwable th2) {
                            th = th2;
                            this.cur = i;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        i = i2;
                        th = th3;
                    }
                }
                this.cur = i2;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.cur < CharSequence.this.length();
            }

            @Override // java.util.PrimitiveIterator.OfInt
            public int nextInt() {
                int length = CharSequence.this.length();
                if (this.cur >= length) {
                    throw new NoSuchElementException();
                }
                CharSequence charSequence = CharSequence.this;
                int i = this.cur;
                this.cur = i + 1;
                char c1 = charSequence.charAt(i);
                if (Character.isHighSurrogate(c1) && this.cur < length) {
                    char c2 = CharSequence.this.charAt(this.cur);
                    if (Character.isLowSurrogate(c2)) {
                        this.cur++;
                        return Character.toCodePoint(c1, c2);
                    }
                }
                return c1;
            }
        }, 16);
    }

    static int compare(CharSequence cs1, CharSequence cs2) {
        if (Objects.requireNonNull(cs1) == Objects.requireNonNull(cs2)) {
            return 0;
        }
        if (cs1.getClass() == cs2.getClass() && (cs1 instanceof Comparable)) {
            return ((Comparable) cs1).compareTo(cs2);
        }
        int len = Math.min(cs1.length(), cs2.length());
        for (int i = 0; i < len; i++) {
            char a = cs1.charAt(i);
            char b = cs2.charAt(i);
            if (a != b) {
                return a - b;
            }
        }
        int i2 = cs1.length();
        return i2 - cs2.length();
    }
}
