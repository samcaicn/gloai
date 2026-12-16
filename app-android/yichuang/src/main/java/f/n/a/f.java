package f.n.a;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.gyf.immersionbar.BarHide;

/* compiled from: FitsKeyboard.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f implements ViewTreeObserver.OnGlobalLayoutListener {
    public g a;
    public Window b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public int f340f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View] */
    public f(g gVar) {
        this.f340f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.a = gVar;
        Window z = gVar.z();
        this.b = z;
        View decorView = z.getDecorView();
        this.c = decorView;
        FrameLayout frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
        if (gVar.G()) {
            Fragment y = gVar.y();
            if (y != null) {
                this.e = y.getView();
            } else {
                android.app.Fragment r = gVar.r();
                if (r != null) {
                    this.e = r.getView();
                }
            }
        } else {
            DrawerLayout childAt = frameLayout.getChildAt(0);
            this.e = childAt;
            if (childAt != null && (childAt instanceof DrawerLayout)) {
                this.e = childAt.getChildAt(0);
            }
        }
        View view = this.e;
        if (view != null) {
            this.f340f = view.getPaddingLeft();
            this.g = this.e.getPaddingTop();
            this.h = this.e.getPaddingRight();
            this.i = this.e.getPaddingBottom();
        }
        ?? r4 = this.e;
        this.d = r4 != 0 ? r4 : frameLayout;
    }

    public void a() {
        if (Build.VERSION.SDK_INT < 19 || !this.k) {
            return;
        }
        this.c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.k = false;
    }

    public void b() {
        if (Build.VERSION.SDK_INT < 19 || !this.k) {
            return;
        }
        if (this.e != null) {
            this.d.setPadding(this.f340f, this.g, this.h, this.i);
        } else {
            this.d.setPadding(this.a.t(), this.a.v(), this.a.u(), this.a.s());
        }
    }

    public void c(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.b.setSoftInputMode(i);
            if (this.k) {
                return;
            }
            this.c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.k = true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i;
        g gVar = this.a;
        if (gVar == null || gVar.q() == null || !this.a.q().C) {
            return;
        }
        a p = this.a.p();
        int d = p.l() ? p.d() : p.f();
        Rect rect = new Rect();
        this.c.getWindowVisibleDisplayFrame(rect);
        int height = this.d.getHeight() - rect.bottom;
        if (height != this.j) {
            this.j = height;
            boolean z = true;
            if (g.d(this.b.getDecorView().findViewById(R.id.content))) {
                height -= d;
                if (height <= d) {
                    z = false;
                }
            } else if (this.e != null) {
                if (this.a.q().B) {
                    height += this.a.n() + p.i();
                }
                if (this.a.q().v) {
                    height += p.i();
                }
                if (height > d) {
                    i = this.i + height;
                } else {
                    i = 0;
                    z = false;
                }
                this.d.setPadding(this.f340f, this.g, this.h, i);
            } else {
                int s = this.a.s();
                height -= d;
                if (height > d) {
                    s = height + d;
                } else {
                    z = false;
                }
                this.d.setPadding(this.a.t(), this.a.v(), this.a.u(), s);
            }
            int i2 = height >= 0 ? height : 0;
            if (this.a.q().I != null) {
                this.a.q().I.a(z, i2);
            }
            if (z || this.a.q().j == BarHide.FLAG_SHOW_BAR) {
                return;
            }
            this.a.Q();
        }
    }
}
