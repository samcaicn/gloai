package f.n.a;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* compiled from: ImmersionDelegate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i implements Runnable {
    public g a;
    public c b;
    public m c;
    public int d;

    public i(Object obj) {
        if (obj instanceof Activity) {
            if (this.a == null) {
                this.a = new g((Activity) obj);
                return;
            }
            return;
        }
        if (obj instanceof Fragment) {
            if (this.a == null) {
                if (obj instanceof DialogFragment) {
                    this.a = new g((DialogFragment) obj);
                    return;
                } else {
                    this.a = new g((Fragment) obj);
                    return;
                }
            }
            return;
        }
        if ((obj instanceof android.app.Fragment) && this.a == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.a = new g((android.app.DialogFragment) obj);
            } else {
                this.a = new g((android.app.Fragment) obj);
            }
        }
    }

    public final void a(Configuration configuration) {
        g gVar = this.a;
        if (gVar == null || !gVar.F() || Build.VERSION.SDK_INT < 19) {
            return;
        }
        m mVar = this.a.q().K;
        this.c = mVar;
        if (mVar != null) {
            Activity o = this.a.o();
            if (this.b == null) {
                this.b = new c();
            }
            this.b.i(configuration.orientation == 1);
            int rotation = o.getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == 1) {
                this.b.b(true);
                this.b.c(false);
            } else if (rotation == 3) {
                this.b.b(false);
                this.b.c(true);
            } else {
                this.b.b(false);
                this.b.c(false);
            }
            o.getWindow().getDecorView().post(this);
        }
    }

    public g b() {
        return this.a;
    }

    public void c(Configuration configuration) {
        a(configuration);
    }

    public void d(Configuration configuration) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.M(configuration);
            a(configuration);
        }
    }

    public void e() {
        this.b = null;
        g gVar = this.a;
        if (gVar != null) {
            gVar.N();
            this.a = null;
        }
    }

    public void f() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.O();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.a;
        if (gVar == null || gVar.o() == null) {
            return;
        }
        Activity o = this.a.o();
        a aVar = new a(o);
        this.b.j(aVar.i());
        this.b.d(aVar.k());
        this.b.e(aVar.d());
        this.b.f(aVar.f());
        this.b.a(aVar.a());
        boolean k = k.k(o);
        this.b.h(k);
        if (k && this.d == 0) {
            int d = k.d(o);
            this.d = d;
            this.b.g(d);
        }
        this.c.a(this.b);
    }
}
