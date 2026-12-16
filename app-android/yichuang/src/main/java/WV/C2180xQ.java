package WV;

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2180xQ {
    public int a;
    public int b;
    public final AbstractComponentCallbacksC1117gp c;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final ArrayList j;
    public final ArrayList k;
    public final C0482Sp l;
    public final ArrayList d = new ArrayList();
    public boolean i = true;

    public C2180xQ(int i, int i2, C0482Sp c0482Sp) {
        this.a = i;
        this.b = i2;
        this.c = c0482Sp.c;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        this.l = c0482Sp;
    }

    public final void a(ViewGroup viewGroup) {
        this.h = false;
        if (!this.e) {
            this.e = true;
            if (this.j.isEmpty()) {
                b();
                return;
            }
            for (AbstractC2116wQ abstractC2116wQ : AbstractC0784bf.b(this.k)) {
                if (!abstractC2116wQ.b) {
                    abstractC2116wQ.a(viewGroup);
                }
                abstractC2116wQ.b = true;
            }
        }
    }

    public final void b() {
        this.h = false;
        if (!this.f) {
            this.f = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
        this.c.m = false;
        this.l.k();
    }

    public final void c(AbstractC2116wQ abstractC2116wQ) {
        ArrayList arrayList = this.j;
        if (arrayList.remove(abstractC2116wQ) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(int i, int i2) {
        int c = AbstractC2244yQ.c(i2);
        if (c != 0) {
            if (c != 1) {
                if (c == 2) {
                    this.a = 1;
                    this.b = 3;
                    this.i = true;
                    return;
                }
                return;
            }
            if (this.a == 1) {
                this.a = 2;
                this.b = 2;
                this.i = true;
                return;
            }
            return;
        }
        if (this.a != 1) {
            this.a = i;
        }
    }

    public final String toString() {
        String str;
        String str2;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        StringBuilder sb = new StringBuilder("Operation {");
        sb.append(hexString);
        sb.append("} {finalState = ");
        int i = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "null";
                    } else {
                        str = "INVISIBLE";
                    }
                } else {
                    str = "GONE";
                }
            } else {
                str = "VISIBLE";
            }
        } else {
            str = "REMOVED";
        }
        sb.append(str);
        sb.append(" lifecycleImpact = ");
        int i2 = this.b;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    str2 = "null";
                } else {
                    str2 = "REMOVING";
                }
            } else {
                str2 = "ADDING";
            }
        } else {
            str2 = "NONE";
        }
        sb.append(str2);
        sb.append(" fragment = ");
        sb.append(this.c);
        sb.append('}');
        return sb.toString();
    }
}
