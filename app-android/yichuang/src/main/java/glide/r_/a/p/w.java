package glide.r_.a.p;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.luxin.yichuang.R;

/* compiled from: MovingDraggable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class w extends glide.o_.b.e.a {
    public View d;
    public WindowManager e;

    /* renamed from: f, reason: collision with root package name */
    public WindowManager.LayoutParams f384f;
    public float g;
    public float h;
    public boolean i;

    public w(boolean z) {
        this.i = z;
    }

    @Override // glide.o_.b.e.a
    public int a() {
        Rect rect = new Rect();
        this.d.getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    @Override // glide.o_.b.e.a
    public int b() {
        Rect rect = new Rect();
        this.d.getWindowVisibleDisplayFrame(rect);
        return rect.left;
    }

    @Override // glide.o_.b.e.a
    public void e(glide.o_.b.d<?> dVar) {
        View c = dVar.c();
        this.d = c;
        if (this.i) {
            View c2 = dVar.c();
            this.d = c2;
            c2.findViewById(R.id.iv_move).setOnTouchListener(this);
        } else {
            c.setOnTouchListener(this);
        }
        this.e = dVar.d();
        this.f384f = dVar.e();
    }

    @Override // glide.o_.b.e.a
    public void f(float f2, float f3) {
        g((int) f2, (int) f3);
    }

    @Override // glide.o_.b.e.a
    public void g(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.f384f;
        if (layoutParams.gravity == 8388659 && layoutParams.x == i && layoutParams.y == i2) {
            return;
        }
        layoutParams.x = i;
        layoutParams.y = i2;
        layoutParams.gravity = 8388659;
        try {
            this.e.updateViewLayout(this.d, layoutParams);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
        } else {
            if (action == 1) {
                return d(this.g, motionEvent.getX(), this.h, motionEvent.getY());
            }
            if (action == 2) {
                f((motionEvent.getRawX() - b()) - this.g, (motionEvent.getRawY() - a()) - this.h);
            }
        }
        return this.i;
    }
}
