package com.luxin.yichuang.view.jgg;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LockPatternViewShrink2 extends View {
    public Paint a;
    public Paint b;
    public PointView[][] c;
    public List<PointView> d;
    public List<PointView> e;

    /* renamed from: f, reason: collision with root package name */
    public List<Integer> f237f;
    public int g;

    public LockPatternViewShrink2(Context context) {
        this(context, null);
    }

    public LockPatternViewShrink2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = (PointView[][]) Array.newInstance((Class<?>) PointView.class, 3, 3);
        this.f237f = new ArrayList();
        this.g = 1;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setDither(true);
        this.a.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        this.b.setDither(true);
        this.b.setStrokeWidth(c.i(2.0f));
        this.b.setColor(c.p(R.color.color_349EFD));
        this.b.setStyle(Paint.Style.STROKE);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final void a() {
        if (this.e.size() > 0) {
            this.d.clear();
            Iterator<Integer> it = this.f237f.iterator();
            while (it.hasNext()) {
                this.d.add(this.e.get(it.next().intValue() - 1));
            }
            return;
        }
        for (int i = 0; i < this.c.length; i++) {
            for (int i2 = 0; i2 < this.c.length; i2++) {
                int i3 = c.i(8.0f);
                int i4 = c.i(8.0f);
                if (i2 > 0) {
                    i3 += c.i(27.0f) * i2;
                }
                if (i > 0) {
                    i4 += c.i(27.0f) * i;
                }
                PointView pointView = new PointView(i3, i4);
                pointView.b(this.g);
                this.c[i][i2] = pointView;
                this.e.add(pointView);
                this.g++;
            }
        }
        this.d.clear();
        Iterator<Integer> it2 = this.f237f.iterator();
        while (it2.hasNext()) {
            this.d.add(this.e.get(it2.next().intValue() - 1));
        }
        this.g = 1;
    }

    public final void b(Canvas canvas, Point point, Point point2) {
        canvas.drawLine(point.x, point.y, point2.x, point2.y, this.b);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        a();
        if (this.d.size() > 0) {
            int i = 0;
            PointView pointView = this.d.get(0);
            while (i < this.d.size()) {
                PointView pointView2 = this.d.get(i);
                b(canvas, pointView, pointView2);
                i++;
                pointView = pointView2;
            }
        }
        for (PointView pointView3 : this.e) {
            this.a.setColor(c.p(2131099969));
            this.a.setStyle(Paint.Style.FILL);
            canvas.drawCircle(((Point) pointView3).x, ((Point) pointView3).y, c.i(6.0f), this.a);
        }
        for (PointView pointView4 : this.d) {
            this.a.setColor(c.p(R.color.color_349EFD));
            this.a.setStyle(Paint.Style.FILL);
            canvas.drawCircle(((Point) pointView4).x, ((Point) pointView4).y, c.i(6.0f), this.a);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setSelList(List<Integer> list) {
        this.f237f.clear();
        this.f237f.addAll(list);
        invalidate();
    }
}
