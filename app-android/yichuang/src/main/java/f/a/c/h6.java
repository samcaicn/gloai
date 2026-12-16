package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h6 extends Thread {
    public /* synthetic */ g6 a;

    public h6(g6 g6Var) {
        this.a = g6Var;
    }

    public /* synthetic */ h6(g6 g6Var, byte b) {
        this(g6Var);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (this.a.f448c.get()) {
            if (!this.a.f449d.isEmpty()) {
                s6 poll = this.a.f449d.poll();
                g6 g6Var = this.a;
                if (g6Var.h != null) {
                    byte[] bArr = poll.a;
                    System.arraycopy(bArr, 0, g6Var.i, 0, bArr.length);
                    g6Var.j.d(g6Var.i, bArr.length);
                    for (boolean c2 = g6Var.j.c(g6Var.k); c2 && g6Var.h.d(g6Var.k); c2 = g6Var.j.c(g6Var.k)) {
                    }
                }
            }
        }
    }
}
