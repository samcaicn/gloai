package WV;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class HC {
    public final Context a;
    public final CC b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public KC h;
    public FC i;
    public GC j;
    public int f = 8388611;
    public final GC k = new GC(this);

    public HC(int i, CC cc, Context context, View view, boolean z) {
        this.a = context;
        this.b = cc;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final FC a() {
        FC viewOnKeyListenerC1093gR;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(UJ.a)) {
                viewOnKeyListenerC1093gR = new ViewOnKeyListenerC0339Nc(context, this.e, this.d, this.c);
            } else {
                View view = this.e;
                Context context2 = this.a;
                boolean z = this.c;
                viewOnKeyListenerC1093gR = new ViewOnKeyListenerC1093gR(this.d, this.b, context2, view, z);
            }
            viewOnKeyListenerC1093gR.l(this.b);
            viewOnKeyListenerC1093gR.r(this.k);
            viewOnKeyListenerC1093gR.n(this.e);
            viewOnKeyListenerC1093gR.k(this.h);
            viewOnKeyListenerC1093gR.o(this.g);
            viewOnKeyListenerC1093gR.p(this.f);
            this.i = viewOnKeyListenerC1093gR;
        }
        return this.i;
    }

    public final boolean b() {
        FC fc = this.i;
        if (fc != null && fc.f()) {
            return true;
        }
        return false;
    }

    public void c() {
        this.i = null;
        GC gc = this.j;
        if (gc != null) {
            gc.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        FC a = a();
        a.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.q(i);
            a.t(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        a.a();
    }
}
