package f.a.c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p4 {
    public ArrayList<o> a = new ArrayList<>();

    public static boolean g(o oVar, float f2, float f3) {
        if (oVar != null) {
            v o = oVar.o();
            float f4 = o.a;
            if (f2 >= f4 && f2 <= f4 + o.f580c) {
                float f5 = o.b;
                if (f3 >= f5 && f3 <= f5 + o.f581d && oVar.F() && oVar.x()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final o a(float f2, float f3) {
        o oVar;
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            oVar = null;
            while (it.hasNext()) {
                o next = it.next();
                if (g(next, f2, f3)) {
                    oVar = next;
                }
            }
        }
        return oVar;
    }

    public final void b() {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().I();
            }
        }
    }

    public final void c(int i, int i2) {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().T(i, i2);
            }
        }
    }

    public final void d(long j) {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().f(j);
            }
        }
    }

    public final void e(o oVar) {
        if (!this.a.contains(oVar)) {
            this.a.add(oVar);
        }
        s();
    }

    public final void f(boolean z) {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                o next = it.next();
                if (z) {
                    next.H();
                } else {
                    next.k();
                }
            }
        }
    }

    public final void h() {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                o next = it.next();
                if (next != null && next.F()) {
                    try {
                        next.m();
                    } catch (Exception e2) {
                        s.e(next + " drawWithFbo fbo on gpu catch error:", e2);
                    }
                }
            }
        }
    }

    public final void i(long j) {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().n = j;
            }
        }
    }

    public final boolean j(o oVar) {
        boolean z;
        synchronized (this) {
            if (oVar != null) {
                try {
                    z = this.a.contains(oVar);
                } finally {
                }
            }
        }
        return z;
    }

    public final void k() {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().C();
            }
        }
    }

    public final boolean l(o oVar) {
        boolean z;
        synchronized (this) {
            if (oVar != null) {
                if (this.a.contains(oVar)) {
                    s.c("remove layer on gpu.layer :".concat(String.valueOf(oVar)));
                    this.a.remove(oVar);
                    try {
                        oVar.y();
                    } catch (Exception e2) {
                        s.e(oVar + " release layer on gpu ", e2);
                    }
                    z = true;
                    s();
                }
            }
            z = false;
            s();
        }
        return z;
    }

    public final List<o> m() {
        ArrayList<o> arrayList;
        synchronized (this) {
            arrayList = this.a;
        }
        return arrayList;
    }

    public final void n() {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                o next = it.next();
                if (next != null && next.F()) {
                    try {
                        next.z();
                    } catch (Exception e2) {
                        s.e(next + " drawWithFbo on gpu catch error:", e2);
                    }
                }
            }
        }
    }

    public final void o() {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                o next = it.next();
                if (next != null && next.F()) {
                    next.D();
                    next.z();
                    next.E();
                }
            }
        }
    }

    public final void p() {
        synchronized (this) {
            boolean z = false;
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                o next = it.next();
                if (next != null && next.F() && !next.B()) {
                    next.m();
                    next.D();
                    next.z();
                    next.E();
                    z = true;
                }
            }
            if (!z) {
                s.c("back ground layer drawOnGPU error. current no layer can drawing...maybe not display or has released...");
            }
        }
    }

    public final void q() {
        synchronized (this) {
            Iterator<o> it = this.a.iterator();
            while (it.hasNext()) {
                o next = it.next();
                try {
                    next.l();
                } catch (Exception e2) {
                    s.e(next + " updateTexImageOnGPU  catch error", e2);
                }
            }
        }
    }

    public final boolean r() {
        boolean z;
        synchronized (this) {
            z = this.a.size() > 0;
            if (this.a.size() > 0) {
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    o oVar = this.a.get(size);
                    if (this.a.contains(oVar)) {
                        this.a.remove(oVar);
                        oVar.y();
                        z = true;
                    }
                }
                this.a.clear();
            }
        }
        return z;
    }

    public final void s() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).y = i;
        }
    }
}
