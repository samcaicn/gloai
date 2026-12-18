package glide.o_.b.e;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import glide.o_.b.d;

/* compiled from: BaseDraggable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class a implements View.OnTouchListener {
    public View a;
    public WindowManager b;
    public WindowManager.LayoutParams c;

    public int a() {
        Rect rect = new Rect();
        this.a.getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    public int b() {
        Rect rect = new Rect();
        this.a.getWindowVisibleDisplayFrame(rect);
        return rect.left;
    }

    public WindowManager c() {
        return this.b;
    }

    public boolean d(float f2, float f3, float f4, float f5) {
        return (((int) f2) == ((int) f3) && ((int) f4) == ((int) f5)) ? false : true;
    }

    public void e(d<?> dVar) {
        this.a = dVar.c();
        this.b = dVar.d();
        this.c = dVar.e();
        this.a.setOnTouchListener(this);
    }

    public void f(float f2, float f3) {
        g((int) f2, (int) f3);
    }

    public void g(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.c;
        if (layoutParams.gravity == 8388659 && layoutParams.x == i && layoutParams.y == i2) {
            return;
        }
        layoutParams.x = i;
        layoutParams.y = i2;
        layoutParams.gravity = 8388659;
        try {
            this.b.updateViewLayout(this.a, layoutParams);
        } catch (IllegalArgumentException unused) {
        }
    }
}
