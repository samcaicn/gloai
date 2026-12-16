package master.flame.danmaku.ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import m.a.a.a.a;
import m.a.a.a.b;
import m.a.a.a.c;
import m.a.a.b.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class DanmakuView extends View implements c {
    public a a;
    public c.a b;
    public m.a.a.c.a.a c;
    public boolean d;
    public Object e;
    public boolean f;
    public boolean g;
    public int h;

    public DanmakuView(Context context) {
        super(context);
        this.d = true;
        this.e = new Object();
        this.f = false;
        this.h = 0;
        a();
    }

    public final void a() {
        Thread.currentThread().getId();
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        b.c(true, false);
        this.c = m.a.a.c.a.a.e(this);
    }

    public final void b() {
        synchronized (this.e) {
            this.e.notifyAll();
        }
    }

    public m.a.a.b.a.e.a getConfig() {
        a aVar = this.a;
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    public long getCurrentTime() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0L;
    }

    public d getCurrentVisibleDanmakus() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public c.a getOnDanmakuClickListener() {
        return this.b;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public boolean isHardwareAccelerated() {
        if (Build.VERSION.SDK_INT >= 11) {
            return super.isHardwareAccelerated();
        }
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.d && super.isShown();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.d && !this.f) {
            super.onDraw(canvas);
            return;
        }
        if (this.g) {
            b.a(canvas);
            this.g = false;
        } else {
            a aVar = this.a;
            if (aVar != null) {
                aVar.a(canvas);
                throw null;
            }
        }
        this.f = false;
        b();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a aVar = this.a;
        if (aVar != null) {
            aVar.e(i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean f = this.c.f(motionEvent);
        return !f ? super.onTouchEvent(motionEvent) : f;
    }

    public void setCallback(a.a aVar) {
        a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.f(aVar);
        }
    }

    public void setDrawingThreadType(int i) {
    }

    public void setOnDanmakuClickListener(c.a aVar) {
        this.b = aVar;
    }

    public DanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
        this.e = new Object();
        this.f = false;
        this.h = 0;
        a();
    }

    public DanmakuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        this.e = new Object();
        this.f = false;
        this.h = 0;
        a();
    }
}
