package l.o;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: Sequences.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g<T, R> implements l.o.a<R> {
    public final l.o.a<T> a;
    public final Function1<T, R> b;

    /* compiled from: Sequences.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a implements Iterator<R> {
        public final Iterator<T> a;

        public a() {
            this.a = g.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) g.this.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(l.o.a<? extends T> aVar, Function1<? super T, ? extends R> function1) {
        l.m.b.f.f(aVar, "sequence");
        l.m.b.f.f(function1, "transformer");
        this.a = aVar;
        this.b = function1;
    }

    @Override // l.o.a
    public Iterator<R> iterator() {
        return new a();
    }
}
