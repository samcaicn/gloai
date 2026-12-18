package com.luxin.yichuang.view.jgg;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LockPatternView extends View {
    public Paint a;
    public Paint b;
    public float c;
    public PointView[][] d;
    public List<PointView> e;

    /* renamed from: f, reason: collision with root package name */
    public List<PointView> f235f;
    public int g;
    public boolean h;
    public boolean i;
    public float j;
    public float k;
    public a l;
    public boolean m;
    public List<Integer> n;
    public int o;
    public PointView p;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(boolean z);

        void b(String str);

        void c(int i);

        void d(List<PointView> list);
    }

    public LockPatternView(Context context) {
        this(context, null);
    }

    public LockPatternView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = (PointView[][]) Array.newInstance((Class<?>) PointView.class, 3, 3);
        this.f235f = new ArrayList();
        this.g = 1;
        this.h = false;
        this.n = new ArrayList();
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setDither(true);
        this.a.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        this.b.setDither(true);
        this.b.setStrokeWidth(c.i(4.0f));
        this.b.setColor(c.p(R.color.color_349EFD));
        this.b.setStyle(Paint.Style.STROKE);
        this.c = c.i(25.0f);
        this.e = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.luxin.yichuang.view.jgg.PointView a() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
        L2:
            com.luxin.yichuang.view.jgg.PointView[][] r2 = r10.d
            int r2 = r2.length
            if (r1 >= r2) goto L29
            r2 = 0
        L8:
            com.luxin.yichuang.view.jgg.PointView[][] r3 = r10.d
            int r4 = r3.length
            if (r2 >= r4) goto L26
            r3 = r3[r1]
            r3 = r3[r2]
            float r5 = r10.j
            float r6 = r10.k
            int r7 = r3.x
            int r8 = r3.y
            float r9 = r10.c
            r4 = r10
            boolean r4 = r4.e(r5, r6, r7, r8, r9)
            if (r4 == 0) goto L23
            return r3
        L23:
            int r2 = r2 + 1
            goto L8
        L26:
            int r1 = r1 + 1
            goto L2
        L29:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.jgg.LockPatternView.a():com.luxin.yichuang.view.jgg.PointView");
    }

    public final void b(Canvas canvas) {
        this.f235f.clear();
        for (int i = 0; i < this.d.length; i++) {
            for (int i2 = 0; i2 < this.d.length; i2++) {
                int i3 = c.i(27.0f);
                int i4 = c.i(27.0f);
                if (i2 > 0) {
                    i3 += c.i(82.0f) * i2;
                }
                if (i > 0) {
                    i4 += c.i(74.0f) * i;
                }
                PointView pointView = new PointView(i3, i4);
                pointView.b(this.g);
                this.f235f.add(pointView);
                this.d[i][i2] = pointView;
                this.a.setColor(c.p(2131099974));
                this.a.setStyle(Paint.Style.FILL);
                float f2 = i3;
                float f3 = i4;
                canvas.drawCircle(f2, f3, c.i(14.0f), this.a);
                this.a.setColor(-1);
                this.a.setStyle(Paint.Style.STROKE);
                canvas.drawCircle(f2, f3, c.i(25.0f), this.a);
                this.a.setTextSize(48.0f);
                this.a.setTypeface(Typeface.DEFAULT_BOLD);
                this.a.setColor(c.p(2131099969));
                this.a.setStyle(Paint.Style.FILL);
                String valueOf = String.valueOf(this.g);
                float measureText = this.a.measureText(valueOf);
                Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
                float f4 = fontMetrics.ascent;
                canvas.drawText(valueOf, f2 - (measureText / 2.0f), f3 + fontMetrics.descent, this.a);
                this.g++;
            }
        }
        this.g = 1;
    }

    public final void c(Canvas canvas, Point point, Point point2) {
        canvas.drawLine(point.x, point.y, point2.x, point2.y, this.b);
    }

    public void d() {
        this.p = null;
        a aVar = this.l;
        if (aVar != null) {
            aVar.c(-1);
        }
    }

    public final boolean e(float f2, float f3, int i, int i2, float f4) {
        return Math.sqrt(Math.pow((double) (((float) i) - f2), 2.0d) + Math.pow((double) (((float) i2) - f3), 2.0d)) < ((double) f4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.e.size() > 0) {
            int i = 0;
            PointView pointView = this.e.get(0);
            while (i < this.e.size()) {
                PointView pointView2 = this.e.get(i);
                c(canvas, pointView, pointView2);
                i++;
                pointView = pointView2;
            }
            if (this.h & (!this.i)) {
                c(canvas, pointView, new PointView((int) this.j, (int) this.k));
            }
        }
        b(canvas);
        for (PointView pointView3 : this.e) {
            if (this.p != null && pointView3.a() == this.p.a()) {
                this.a.setColor(Color.parseColor("#6618D184"));
                this.a.setStyle(Paint.Style.FILL);
                canvas.drawCircle(((Point) pointView3).x, ((Point) pointView3).y, c.i(25.0f), this.a);
            }
            if (this.p == null || pointView3.a() != this.p.a()) {
                this.a.setColor(c.p(R.color.color_349EFD));
                this.a.setStyle(Paint.Style.FILL);
                canvas.drawCircle(((Point) pointView3).x, ((Point) pointView3).y, c.i(14.0f), this.a);
            } else {
                this.a.setColor(Color.parseColor("#18D184"));
                this.a.setStyle(Paint.Style.FILL);
                canvas.drawCircle(((Point) pointView3).x, ((Point) pointView3).y, c.i(14.0f), this.a);
            }
            if (this.p != null && pointView3.a() == this.p.a()) {
                this.a.setColor(Color.parseColor("#18D184"));
                this.a.setStyle(Paint.Style.STROKE);
                canvas.drawCircle(((Point) pointView3).x, ((Point) pointView3).y, c.i(25.0f), this.a);
            }
        }
        for (PointView pointView4 : this.e) {
            this.a.setTextSize(48.0f);
            this.a.setTypeface(Typeface.DEFAULT_BOLD);
            this.a.setColor(c.p(2131099969));
            this.a.setStyle(Paint.Style.FILL);
            String valueOf = String.valueOf(pointView4.a);
            float measureText = this.a.measureText(valueOf);
            Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
            float f2 = fontMetrics.ascent;
            canvas.drawText(valueOf, ((Point) pointView4).x - (measureText / 2.0f), ((Point) pointView4).y + fontMetrics.descent, this.a);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        this.j = motionEvent.getX();
        this.k = motionEvent.getY();
        this.p = null;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.o = this.e.size();
            this.i = false;
            r0 = a();
            if (r0 != null) {
                this.m = true;
            } else {
                this.m = false;
            }
        } else if (action == 1) {
            if (!this.m && (aVar = this.l) != null) {
                aVar.a(true);
            }
            this.i = true;
            this.m = false;
            if (this.o != this.e.size() || this.e.size() < 1) {
                a aVar2 = this.l;
                if (aVar2 != null) {
                    aVar2.c(-1);
                }
            } else {
                PointView a2 = a();
                this.p = a2;
                if (a2 != null) {
                    a aVar3 = this.l;
                    if (aVar3 != null) {
                        aVar3.c(a2.a());
                    }
                } else {
                    a aVar4 = this.l;
                    if (aVar4 != null) {
                        aVar4.c(-1);
                    }
                }
            }
            if (this.e.size() > 0) {
                a aVar5 = this.l;
                if (aVar5 != null) {
                    aVar5.d(this.e);
                }
                Iterator<PointView> it = this.e.iterator();
                String str = "";
                while (it.hasNext()) {
                    str = str + it.next().a();
                }
                glide.w_.a.m.a.b("aaat", "patternPassword:" + str);
                if (this.l != null && !TextUtils.isEmpty(str)) {
                    this.l.b(str);
                }
            }
        } else if (action == 2) {
            r0 = this.m ? a() : null;
            if (r0 == null) {
                this.h = true;
            }
        }
        if (!this.i && this.m && r0 != null && !this.e.contains(r0)) {
            this.e.add(r0);
        }
        invalidate();
        return true;
    }

    public void setOnPatternChangeListener(a aVar) {
        if (aVar != null) {
            this.l = aVar;
        }
    }

    public void setPoint(int i) {
        int i2 = i - 1;
        if (this.f235f.size() > i2) {
            this.p = this.f235f.get(i2);
            invalidate();
        }
    }

    public void setSelList(List<Integer> list) {
        a aVar;
        this.n.clear();
        this.n.addAll(list);
        this.e.clear();
        Iterator<Integer> it = this.n.iterator();
        while (it.hasNext()) {
            this.e.add(this.f235f.get(it.next().intValue() - 1));
        }
        if (this.e.size() > 0 && (aVar = this.l) != null) {
            aVar.d(this.e);
        }
        invalidate();
    }
}
