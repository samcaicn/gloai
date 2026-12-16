package f.a.c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class o6 {
    public static o6 b;
    public List<n6> a = new ArrayList();

    public static o6 b() {
        if (b == null) {
            b = new o6();
        }
        return b;
    }

    public final n6 a(int i, int i2) {
        n6 n6Var = null;
        if (this.a.size() > 0) {
            Iterator<n6> it = this.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n6 next = it.next();
                if (i == next.f504c && next.f505d == i2 && !next.f506e) {
                    n6Var = next;
                    break;
                }
            }
            if (n6Var != null) {
                this.a.remove(n6Var);
            }
        }
        for (int size = this.a.size() - 1; size >= 0; size--) {
            n6 n6Var2 = this.a.get(size);
            if (n6Var2.f506e) {
                this.a.remove(n6Var2);
            }
        }
        return n6Var == null ? new n6(i, i2) : n6Var;
    }

    public final void c(n6 n6Var) {
        if (n6Var == null || this.a.contains(n6Var)) {
            return;
        }
        this.a.add(n6Var);
    }

    public final void d() {
        Iterator<n6> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.a.clear();
    }

    public final void e(int i, int i2) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            n6 n6Var = this.a.get(size);
            if (i == n6Var.f504c && n6Var.f505d == i2) {
                n6Var.b();
                this.a.remove(n6Var);
            }
        }
    }
}
