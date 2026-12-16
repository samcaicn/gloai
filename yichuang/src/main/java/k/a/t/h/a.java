package k.a.t.h;

import k.a.s.f;

/* compiled from: AppendOnlyLinkedArrayList.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a<T> {
    public final int a;
    public final Object[] b;
    public Object[] c;
    public int d;

    /* compiled from: AppendOnlyLinkedArrayList.java */
    /* renamed from: k.a.t.h.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface InterfaceC0026a<T> extends f<T> {
        @Override // k.a.s.f
        boolean test(T t2);
    }

    public a(int i2) {
        this.a = i2;
        Object[] objArr = new Object[i2 + 1];
        this.b = objArr;
        this.c = objArr;
    }

    public void a(T t2) {
        int i2 = this.a;
        int i3 = this.d;
        if (i3 == i2) {
            Object[] objArr = new Object[i2 + 1];
            this.c[i2] = objArr;
            this.c = objArr;
            i3 = 0;
        }
        this.c[i3] = t2;
        this.d = i3 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(k.a.t.h.a.InterfaceC0026a<? super T> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.b
            int r1 = r4.a
        L4:
            if (r0 == 0) goto L1d
            r2 = 0
        L7:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L18
        Le:
            boolean r3 = r5.test(r3)
            if (r3 == 0) goto L15
            return
        L15:
            int r2 = r2 + 1
            goto L7
        L18:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k.a.t.h.a.b(k.a.t.h.a$a):void");
    }

    public void c(T t2) {
        this.b[0] = t2;
    }
}
