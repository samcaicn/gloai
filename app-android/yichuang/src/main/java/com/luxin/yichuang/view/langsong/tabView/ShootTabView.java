package com.luxin.yichuang.view.langsong.tabView;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import glide.r_.a.q.v.a.a;
import glide.r_.a.q.v.a.b;
import glide.w_.a.m.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootTabView extends View {
    public b a;
    public final Paint b;
    public final List<String> c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public long f245f;
    public b.InterfaceC0208b g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public int m;
    public long n;
    public boolean o;

    public ShootTabView(Context context) {
        super(context);
        this.b = new Paint(1);
        this.c = new ArrayList();
        this.d = 20;
        this.e = 0;
        this.f245f = -1L;
        this.o = true;
    }

    public ShootTabView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Paint(1);
        this.c = new ArrayList();
        this.d = 20;
        this.e = 0;
        this.f245f = -1L;
        this.o = true;
    }

    public ShootTabView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Paint(1);
        this.c = new ArrayList();
        this.d = 20;
        this.e = 0;
        this.f245f = -1L;
        this.o = true;
    }

    public void a(String str) {
        this.c.add(str);
    }

    public void b() {
        this.c.clear();
        b bVar = this.a;
        if (bVar != null) {
            bVar.e();
        }
        invalidate();
    }

    public void c(int i) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.j(i);
        }
    }

    public final void d(String str) {
        if (this.a == null) {
            return;
        }
        this.b.setColor(-1);
        this.b.setTextSize(this.e);
        this.b.setStyle(Paint.Style.FILL);
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        RectF rectF = new RectF(0.0f, 0.0f, ((int) this.b.measureText(str)) + c.i(20.0f), ((int) (fontMetrics.bottom - fontMetrics.top)) + c.i(12.0f));
        a aVar = new a();
        aVar.a = rectF;
        aVar.b = str;
        aVar.c = fontMetrics.bottom;
        this.a.b(aVar);
    }

    public long getShineeTime() {
        return this.f245f;
    }

    public List<String> getTabText() {
        return this.c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.a == null) {
            b bVar = new b(getWidth() / 2.0f, (getHeight() / 2.0f) - this.d, this);
            this.a = bVar;
            bVar.k(this.g);
        }
        if (this.a.h().size() == 0) {
            for (int i = 0; i < this.c.size(); i++) {
                d(this.c.get(i));
            }
        }
        this.b.setColor(-1);
        this.b.setTextSize(this.e);
        this.b.setStyle(Paint.Style.FILL);
        this.a.m(canvas, this.b);
        this.b.setStrokeWidth(this.d);
        this.b.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.e = c.i(12.0f);
        this.d = c.i(4.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a == null) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.h = motionEvent.getX();
            this.i = motionEvent.getY();
            this.j = motionEvent.getX();
            float y = motionEvent.getY();
            this.k = y;
            int f2 = this.a.f(this.j, y);
            this.m = f2;
            if (f2 == -1) {
                this.o = false;
            }
            this.n = System.currentTimeMillis();
        } else if (action == 1) {
            if (this.n - System.currentTimeMillis() < 200 && this.o && this.m == this.a.f(motionEvent.getX(), motionEvent.getY())) {
                this.a.j(this.m);
            } else {
                this.a.c();
            }
            invalidate();
            this.m = -1;
            this.n = 0L;
            this.l = 0.0f;
            this.o = true;
        } else if (action == 2) {
            if ((this.o && Math.abs(this.h - motionEvent.getX()) > 20.0f) || Math.abs(this.i - motionEvent.getY()) > 20.0f) {
                this.o = false;
            }
            float x = motionEvent.getX() - this.j;
            this.l = x;
            this.a.i(x);
            invalidate();
            this.j = motionEvent.getX();
            this.k = motionEvent.getY();
        } else if (action == 3) {
            this.m = -1;
            this.n = 0L;
            this.l = 0.0f;
            this.o = true;
        }
        return true;
    }

    public void setHaveShineeTime(boolean z) {
    }

    public void setOnSelectChangeListener(b.InterfaceC0208b interfaceC0208b) {
        this.g = interfaceC0208b;
    }

    public void setShineeTime(long j) {
        this.f245f = j;
    }
}
