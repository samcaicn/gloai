package l.p;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TypeCastException;

/* compiled from: Strings.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c implements l.o.a<l.n.c> {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final l.m.a.b<CharSequence, Integer, Pair<Integer, Integer>> d;

    /* compiled from: Strings.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a implements Iterator<l.n.c> {
        public int a = -1;
        public int b;
        public int c;
        public l.n.c d;
        public int e;

        public a() {
            int c = l.n.e.c(c.this.b, 0, c.this.a.length());
            this.b = c;
            this.c = c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        
            if (r0 < r6.f114f.c) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a() {
            /*
                r6 = this;
                int r0 = r6.c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.a = r1
                r0 = 0
                r6.d = r0
                goto L9e
            Lc:
                l.p.c r0 = l.p.c.this
                int r0 = l.p.c.c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.e
                int r0 = r0 + r3
                r6.e = r0
                l.p.c r4 = l.p.c.this
                int r4 = l.p.c.c(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.c
                l.p.c r4 = l.p.c.this
                java.lang.CharSequence r4 = l.p.c.b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                int r0 = r6.b
                l.n.c r1 = new l.n.c
                l.p.c r4 = l.p.c.this
                java.lang.CharSequence r4 = l.p.c.b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.n(r4)
                r1.<init>(r0, r4)
                r6.d = r1
                r6.c = r2
                goto L9c
            L47:
                l.p.c r0 = l.p.c.this
                l.m.a.b r0 = l.p.c.a(r0)
                l.p.c r4 = l.p.c.this
                java.lang.CharSequence r4 = l.p.c.b(r4)
                int r5 = r6.c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L77
                int r0 = r6.b
                l.n.c r1 = new l.n.c
                l.p.c r4 = l.p.c.this
                java.lang.CharSequence r4 = l.p.c.b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.n(r4)
                r1.<init>(r0, r4)
                r6.d = r1
                r6.c = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.b
                l.n.c r4 = l.n.e.e(r4, r2)
                r6.d = r4
                int r2 = r2 + r0
                r6.b = r2
                if (r0 != 0) goto L99
                r1 = 1
            L99:
                int r2 = r2 + r1
                r6.c = r2
            L9c:
                r6.a = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l.p.c.a.a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public l.n.c next() {
            if (this.a == -1) {
                a();
            }
            if (this.a != 0) {
                l.n.c cVar = this.d;
                if (cVar != null) {
                    this.d = null;
                    this.a = -1;
                    return cVar;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(CharSequence charSequence, int i2, int i3, l.m.a.b<? super CharSequence, ? super Integer, Pair<Integer, Integer>> bVar) {
        l.m.b.f.f(charSequence, "input");
        l.m.b.f.f(bVar, "getNextMatch");
        this.a = charSequence;
        this.b = i2;
        this.c = i3;
        this.d = bVar;
    }

    @Override // l.o.a
    public Iterator<l.n.c> iterator() {
        return new a();
    }
}
