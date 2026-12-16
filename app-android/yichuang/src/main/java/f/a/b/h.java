package f.a.b;

import f.a.c.i1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h implements Runnable {
    public /* synthetic */ int a;
    public /* synthetic */ float b;

    public h(c cVar, int i, float f2) {
        this.a = i;
        this.b = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i1.o(this.a, this.b);
    }
}
